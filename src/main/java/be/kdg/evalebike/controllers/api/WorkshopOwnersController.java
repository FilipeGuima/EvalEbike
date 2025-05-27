package be.kdg.evalebike.controllers.api;


import be.kdg.evalebike.controllers.api.dtos.WorkshopOwnerDto;
import be.kdg.evalebike.controllers.api.dtos.WorkshopOwnerMapper;
import be.kdg.evalebike.domain.WorkShopOwner;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.WorkshopOwnerService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/workshopowners")
public class WorkshopOwnersController {
    final private WorkshopOwnerService workshopOwnerService;
    private final WorkshopOwnerMapper workshopOwnerMapper;

    public WorkshopOwnersController(WorkshopOwnerService workshopOwnerService, WorkshopOwnerMapper workshopOwnerMapper) {
        this.workshopOwnerService = workshopOwnerService;
        this.workshopOwnerMapper = workshopOwnerMapper;
    }


    @GetMapping("{workshopOwnerID}")
    public ResponseEntity<WorkshopOwnerDto> getWorkshopOwner(@PathVariable long workshopOwnerID) {
        var workshopOwnerOptional = workshopOwnerService.getWorkshopOwner(workshopOwnerID);
        if (workshopOwnerOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            WorkShopOwner workshopOwner = workshopOwnerOptional.get();
            return ResponseEntity.ok(
                    workshopOwnerMapper.toWorkshopDto(workshopOwner));
        }
    }

    @PostMapping("{workshopOwnerId}")
    public ResponseEntity<WorkshopOwnerDto> updateWorkshopOwner(@PathVariable long workshopOwnerId, @AuthenticationPrincipal UserDetailsImpl userDetails,
                                                                HttpServletRequest request) {

        if (workshopOwnerService.approveWorkshopOwner(workshopOwnerId)) {
                return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
