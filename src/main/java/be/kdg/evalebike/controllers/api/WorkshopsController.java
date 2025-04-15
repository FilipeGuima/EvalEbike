package be.kdg.evalebike.controllers.api;

import be.kdg.evalebike.controllers.api.dtos.*;
import be.kdg.evalebike.domain.WorkShop;
import be.kdg.evalebike.domain.WorkShopOwner;
import be.kdg.evalebike.services.AdminService;
import ch.qos.logback.core.model.Model;
import be.kdg.evalebike.services.WorkshopOwnerService;
import be.kdg.evalebike.services.WorkshopService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/workshops")
public class WorkshopsController {
    private final WorkshopOwnerService workshopOwnerService;
    private final WorkshopService workshopService;

    public WorkshopsController(WorkshopOwnerService workshopOwnerService, WorkshopService workshopService) {
        this.workshopOwnerService = workshopOwnerService;
        this.workshopService = workshopService;
    }

    @PostMapping()
    public ResponseEntity<WorkShop> addWorkshop(@RequestBody @Valid NewWorkshopDto newWorkshopDto) {
        var owner = workshopOwnerService.getWorkshopOwnerWithWorkshops(newWorkshopDto.ownerId());
        if (owner.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        WorkShopOwner workShopOwner = owner.get();

        WorkshopDto workshopDto = new WorkshopDto(newWorkshopDto.name(), newWorkshopDto.location(), workShopOwner);
        WorkShop workShop = new WorkShop(workshopDto.name(), workshopDto.location(), workShopOwner);
        workshopService.addWorkshop(new WorkShop(workshopDto.name(), workshopDto.location(), workShopOwner));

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
        return workshopService.getWorkshopsByWorkshopOwner(workshopOwnerId)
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
