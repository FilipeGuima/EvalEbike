package be.kdg.evalebike.controllers.api;

import be.kdg.evalebike.controllers.api.dtos.NewWorkshopDto;
import be.kdg.evalebike.controllers.api.dtos.WorkshopDto;
import be.kdg.evalebike.domain.WorkShop;
import be.kdg.evalebike.domain.WorkShopOwner;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.WorkshopOwnerService;
import be.kdg.evalebike.services.WorkshopService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/workshops")
public class WorkshopsController {
    private final WorkshopOwnerService workshopOwnerService;
    private final WorkshopService workshopService;

    public WorkshopsController(WorkshopOwnerService workshopOwnerService, WorkshopService workshopService) {
        this.workshopOwnerService = workshopOwnerService;
        this.workshopService = workshopService;
    }

    // For ADMIN: provides ownerId
    @PostMapping()
    public ResponseEntity<WorkShop> addWorkshop(@RequestBody @Valid NewWorkshopDto newWorkshopDto) {
        if (newWorkshopDto.ownerId() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }

        var owner = workshopOwnerService.getWorkshopOwner(newWorkshopDto.ownerId());
        if (owner.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        WorkShopOwner workShopOwner = owner.get();
        WorkShop workShop = new WorkShop(newWorkshopDto.name(), newWorkshopDto.location(), workShopOwner);

        workshopService.addWorkshop(workShop);

        return new ResponseEntity<>(workShop, HttpStatus.CREATED);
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
}
