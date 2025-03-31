package be.kdg.evalebike.controllers.api;

import be.kdg.evalebike.controllers.api.dtos.TechnicianDto;
import be.kdg.evalebike.controllers.api.dtos.TechnicianMapper;
import be.kdg.evalebike.services.TechnicianService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/technicians")
public class TechniciansController {
    private final TechnicianService technicianService;
    private final TechnicianMapper technicianMapper;
    public TechniciansController(TechnicianService technicianService, TechnicianMapper technicianMapper) {
        this.technicianService = technicianService;
        this.technicianMapper = technicianMapper;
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
}
