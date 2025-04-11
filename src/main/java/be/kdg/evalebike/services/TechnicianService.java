package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.Technician;
import be.kdg.evalebike.domain.WorkShop;
import be.kdg.evalebike.repositories.TechnicianRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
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

    public boolean approveTechnician(long technicianID, LocalDate trainingDate, WorkShop workshop) {
        var technicianOptional = technicianRepository.findById(technicianID);
        if (technicianOptional.isEmpty()) {
            return false;
        }
        var technician = technicianOptional.get();
        technician.setTrainingDate(trainingDate);
        technician.setWorkshop(workshop);
        technician.setAuthorized(true);
        technicianRepository.save(technician);
        return true;
    }
}
