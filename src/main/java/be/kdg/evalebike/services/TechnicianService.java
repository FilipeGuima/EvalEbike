package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.Technician;
import be.kdg.evalebike.repositories.TechnicianRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TechnicianService {
    private final TechnicianRepository technicianRepository;

    public TechnicianService(TechnicianRepository technicianRepository) {
        this.technicianRepository = technicianRepository;
    }

    public Technician saveTechnician(Technician technician) {
        return technicianRepository.save(technician);
    }

    public List<Technician> getAllTechnicians() {
        return technicianRepository.findAll();
    }

    public Optional<Technician> getTechnicianById(Long id) {
        return technicianRepository.findById(id);
    }

    public void deleteTechnician(Long id) {
        technicianRepository.deleteById(id);
    }

    public List<Technician> getAllTechniciansWithWorkshop() {
        return technicianRepository.findAllWithWorkshop();
    }

    public List<Technician> getTechniciansByOwnerWorkshops(List<Long> workshopIds) {
        return technicianRepository.findByWorkshopWorkshopIdIn(workshopIds);
    }

}
