package be.kdg.evalebike.controllers.api;

import be.kdg.evalebike.controllers.api.dtos.TestReportDto;
import be.kdg.evalebike.domain.Ebike;
import be.kdg.evalebike.domain.TestStatus;
import be.kdg.evalebike.services.EBikeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ebikes")
public class EBikesController {
    private final EBikeService ebikeService;
    private static final Logger logger = LoggerFactory.getLogger(EBikesController.class);


    public EBikesController(EBikeService ebikeService) {
        this.ebikeService = ebikeService;
    }

    @GetMapping("/{id}/reports")
    public ResponseEntity<List<TestReportDto>> getTestReports(@PathVariable Long id) {
        try {
            Ebike eBike = ebikeService.getEbikeWithTests(id);

            List<TestReportDto> dtos = eBike.getTests().stream()
                    .filter(test -> test.getTestReport() != null && !test.getStatus().equals(TestStatus.FAILED))
                    .map(test -> new TestReportDto(
                            test.getTestReport().getReportId(),
                            test.getTestReport().getDate().toString(),
                            test.getStatus().toString(),
                            test.getTestReport().getType()
                    ))
                    .toList();

            return ResponseEntity.ok(dtos);

        } catch (Exception e) {
            logger.error("Error fetching test reports for bike id " + id, e);
            return ResponseEntity.internalServerError().build();
        }
    }
}
