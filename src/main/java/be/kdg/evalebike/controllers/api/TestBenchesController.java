package be.kdg.evalebike.controllers.api;

import be.kdg.evalebike.controllers.api.dtos.*;
import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.domain.TestBench;
import be.kdg.evalebike.domain.WorkShop;
import be.kdg.evalebike.services.TestBenchService;
import be.kdg.evalebike.services.WorkshopService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/testbenches")
public class TestBenchesController {
    private final TestBenchService testBenchService;
    private final WorkshopService workshopService;
    private final TestBenchMapper testBenchMapper;

    @Autowired
    public TestBenchesController(TestBenchService testBenchService,  WorkshopService workshopService, TestBenchMapper testBenchMapper) {
        this.testBenchService = testBenchService;
        this.workshopService = workshopService;
        this.testBenchMapper = testBenchMapper;
    }

    @GetMapping("/search")
    public ResponseEntity<List<TestBenchDto>> getAllTestBenchesForWorkshop(@RequestParam long workshopId) {
        List<TestBench> testBenches = testBenchService.findAllByWorkshopStatusInactive(workshopId);
        if (testBenches.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        List<TestBenchDto> dtoList = testBenches.stream()
                .map(tb -> new TestBenchDto(
                        tb.getSerialNumber(),
                        tb.getWorkshop().getName()
                ))
                .toList();
        return new ResponseEntity<>(dtoList, HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<TestBenchResponseDto> createTestBench(@RequestBody @Valid NewTestBenchDto newTestBenchDto) {
        var workshopOptional = workshopService.findById(newTestBenchDto.workshopId());
        if (workshopOptional.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        WorkShop workshop = workshopOptional.get();
        TestBench testBench = new TestBench(workshop, BenchStatus.WAITING_APPROVAL, newTestBenchDto.creationDate());
        testBenchService.saveTestBench(testBench);
        TestBenchResponseDto responseDto = testBenchMapper.toDto(testBench);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);

    }

    @PatchMapping("/{serial}/accept")
    public ResponseEntity<Void> acceptBench(@PathVariable long serial) {
        testBenchService.acceptBench(serial);
        return ResponseEntity.noContent().build();
    }
}
