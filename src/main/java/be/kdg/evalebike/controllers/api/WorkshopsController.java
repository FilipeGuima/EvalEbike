package be.kdg.evalebike.controllers.api;

import be.kdg.evalebike.controllers.api.dtos.NewWorkshopDto;
import be.kdg.evalebike.controllers.api.dtos.WorkshopDto;
import be.kdg.evalebike.domain.WorkShop;
import be.kdg.evalebike.domain.WorkShopOwner;
import be.kdg.evalebike.services.AdminService;
import ch.qos.logback.core.model.Model;
import be.kdg.evalebike.services.WorkshopOwnerService;
import be.kdg.evalebike.services.WorkshopService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
        var owner = workshopOwnerService.getWorkshopOwner(newWorkshopDto.ownerId());
        if (owner.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        WorkShopOwner workShopOwner = owner.get();

        WorkshopDto workshopDto = new WorkshopDto(newWorkshopDto.name(), newWorkshopDto.location(), workShopOwner);
        WorkShop workShop = new WorkShop(workshopDto.name(), workshopDto.location(), workShopOwner);
        workshopService.addWorkshop(new WorkShop(workshopDto.name(), workshopDto.location(), workShopOwner));

        return new ResponseEntity<>(workShop, HttpStatus.CREATED);
    }
}
