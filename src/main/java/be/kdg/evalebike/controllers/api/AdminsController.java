package be.kdg.evalebike.controllers.api;

import be.kdg.evalebike.controllers.api.dtos.NewWorkshopDto;
import be.kdg.evalebike.controllers.api.dtos.WorkshopDto;
import be.kdg.evalebike.domain.Admin;
import be.kdg.evalebike.domain.WorkShop;
import be.kdg.evalebike.domain.WorkShopOwner;
import be.kdg.evalebike.services.AdminService;
import be.kdg.evalebike.services.WorkshopOwnerService;
import be.kdg.evalebike.services.WorkshopService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/admins")
public class AdminsController {
    private final AdminService adminService;
    private final WorkshopOwnerService workshopOwnerService;
    private final WorkshopService workshopService;

    public AdminsController(AdminService adminService, WorkshopService workshopService, WorkshopOwnerService workshopOwnerService) {
        this.adminService = adminService;
        this.workshopOwnerService = workshopOwnerService;
        this.workshopService = workshopService;
    }

    @GetMapping("/current")
    public ResponseEntity<Admin> getCurrentAdmin(@AuthenticationPrincipal Admin admin) {
        if (admin == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(admin);
    }

    @GetMapping("/{id}")
    public Optional<Admin> getAdminById(@PathVariable Long id) {
        return adminService.getAdminById(id);
    }

    @PostMapping("/addWorkshop")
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
