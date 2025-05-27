package be.kdg.evalebike.controllers.api;

import be.kdg.evalebike.controllers.api.dtos.TechnicianDto;
import be.kdg.evalebike.controllers.api.dtos.TechnicianMapper;
import be.kdg.evalebike.controllers.api.dtos.UpdateTechnicianDto;
import be.kdg.evalebike.domain.WorkShop;
import be.kdg.evalebike.services.TechnicianService;
import be.kdg.evalebike.services.WorkshopService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/technicians")
public class TechniciansController {
    private final TechnicianService technicianService;
    private final TechnicianMapper technicianMapper;
    private final WorkshopService workshopService;

    public TechniciansController(TechnicianService technicianService, TechnicianMapper technicianMapper, WorkshopService workshopService) {
        this.technicianService = technicianService;
        this.technicianMapper = technicianMapper;
        this.workshopService = workshopService;
    }

    @GetMapping("{technicianID}")
    public ResponseEntity<TechnicianDto> getTechnician(@PathVariable long technicianID) {
        var technicianOptional = technicianService.getTechnicianById(technicianID);
        if (technicianOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(
                    technicianMapper.toTechnicianDto(technicianOptional.orElseThrow()));
        }
    }

    @PatchMapping("{technicianID}")
    public ResponseEntity<TechnicianDto> updateTechnician(@PathVariable long technicianID,
                                                          @RequestBody @Valid UpdateTechnicianDto technicianDto) {
        var workshopOptional = workshopService.findById(technicianDto.workshop());
        if (workshopOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        else {
            WorkShop workshop = workshopOptional.get();
            if (technicianService.approveTechnician(technicianID, technicianDto.trainingDate(), workshop)) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        }
    }

}
