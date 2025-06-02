package be.kdg.evalebike.controllers.api;

import be.kdg.evalebike.controllers.api.dtos.*;
import be.kdg.evalebike.domain.Role;
import be.kdg.evalebike.domain.WorkShop;
import be.kdg.evalebike.domain.WorkShopOwner;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.WorkshopOwnerService;
import be.kdg.evalebike.services.WorkshopService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/workshops")
public class WorkshopsController {
    private final Logger logger= LoggerFactory.getLogger(WorkshopsController.class);
    private final WorkshopOwnerService workshopOwnerService;
    private final WorkshopService workshopService;
    private final WorkShopMapper workShopMapper;

    public WorkshopsController(WorkshopOwnerService workshopOwnerService, WorkshopService workshopService, WorkShopMapper workShopMapper) {
        this.workshopOwnerService = workshopOwnerService;
        this.workshopService = workshopService;
        this.workShopMapper = workShopMapper;
    }

    // For ADMIN: provides ownerId
    @PostMapping()
    public ResponseEntity<WorkshopResponseDto> addWorkshop(@RequestBody @Valid NewWorkshopDto newWorkshopDto, @AuthenticationPrincipal UserDetailsImpl user) {
        var owner = workshopOwnerService.getWorkshopOwnerWithWorkshops(newWorkshopDto.ownerId());
        if (!user.getRole().equals(Role.ADMIN)) {
            return ResponseEntity.badRequest().build();
        }
        if (owner.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        WorkShopOwner workShopOwner = owner.get();

        WorkShop workShop = new WorkShop(newWorkshopDto.name(), newWorkshopDto.location(), workShopOwner);
        workshopService.addWorkshop(workShop);

        WorkshopResponseDto responseDto = workShopMapper.toWorkshopDto(workShop);

        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }



    @PostMapping("/owner")
    public ResponseEntity<WorkShop> addWorkshopAsOwner(
            @AuthenticationPrincipal UserDetailsImpl user,
            @RequestBody @Valid NewWorkshopDto newWorkshopDto
    ) {
        var owner = workshopOwnerService.getWorkshopOwner(user.getUserId());
        if (owner.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        WorkShopOwner workShopOwner = owner.get();

        WorkShop workShop = new WorkShop(newWorkshopDto.name(), newWorkshopDto.location(), workShopOwner);
        workshopService.addWorkshop(workShop);

        return new ResponseEntity<>(workShop, HttpStatus.CREATED);
    }


    @GetMapping()
    public ResponseEntity<List<WorkshopSearchDto>> getWorkshopByName(@RequestParam String search) {
        return workshopService.getWorkshopsByName(search)
                .map(workshopList -> {
                    List<WorkshopSearchDto> workshopDtos = workshopList.stream()
                            .map(workshop -> new WorkshopSearchDto(
                                    workshop.getWorkshopId(),
                                    workshop.getName())).collect(Collectors.toList());
                    return ResponseEntity.ok(workshopDtos);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{workshopOwnerId}")
    public ResponseEntity<List<WorkshopSearchDto>> getWorkshopsByOwner(@PathVariable("workshopOwnerId") Long workshopOwnerId) {
        return workshopService.getWorkshopsByOwner(workshopOwnerId)
                .map(workshopList -> {
                    List<WorkshopSearchDto> workshopDtos = workshopList.stream()
                            .map(workshop -> new WorkshopSearchDto(
                                    workshop.getWorkshopId(),
                                    workshop.getName())).collect(Collectors.toList());
                    return ResponseEntity.ok(workshopDtos);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

}
