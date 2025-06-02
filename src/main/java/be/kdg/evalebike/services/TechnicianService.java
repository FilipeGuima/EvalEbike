package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.Technician;
import be.kdg.evalebike.domain.TestBench;
import be.kdg.evalebike.domain.WorkShop;
import be.kdg.evalebike.repositories.TechnicianRepository;
import be.kdg.evalebike.repositories.TestBenchRepository;
import be.kdg.evalebike.repositories.WorkshopRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TechnicianService {
    private final TechnicianRepository technicianRepository;
    private final WorkshopRepository workshopRepository;
    private final TestBenchRepository testBenchRepository;

    public TechnicianService(TechnicianRepository technicianRepository, WorkshopRepository workshopRepository, TestBenchRepository testBenchRepository) {
        this.technicianRepository = technicianRepository;
        this.workshopRepository = workshopRepository;
        this.testBenchRepository = testBenchRepository;
    }

    public Technician saveTechnician(Technician technician) {
        return technicianRepository.save(technician);
    }

    public List<Technician> getAllTechnicians() {
        return technicianRepository.findAll();
    }

    public Optional<Technician> getTechnicianById(Long id) {
        return technicianRepository.findByIdWithWorkshop(id);
    }


    @Transactional
    public void deleteTechnician(Long id) {
        Optional<Technician> technicianOptional = technicianRepository.findById(id);

        if (technicianOptional.isPresent()) {
            Technician technician = technicianOptional.get();

            testBenchRepository.setTechnicianNullForTechnician(technician.getUserId());

            technicianRepository.delete(technician);
        } else {
            throw new IllegalArgumentException("Technician with ID " + id + " not found.");
        }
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

    public List<Technician> getTechniciansByOwnerWorkshops(List<Long> workshopIds) {
        return technicianRepository.findByWorkshopWorkshopIdIn(workshopIds);
    }

    public List<Technician> getUnassignedTechnicians() {
        List<Technician> allTechnicians = technicianRepository.findAll();
        List<Technician> unassignedTechnicians = allTechnicians.stream()
                .filter(technician -> technician.getWorkshop() == null)
                .collect(Collectors.toList());
        return unassignedTechnicians;
    }

    public void assignTechnicianToWorkshop(Long technicianId, Long workshopId) {
        Technician technician = technicianRepository.findById(technicianId)
                .orElseThrow(() -> new IllegalArgumentException("Technician not found"));
        WorkShop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new IllegalArgumentException("Workshop not found"));

        technician.setWorkshop(workshop);
        technicianRepository.save(technician);
    }

    public Optional<Technician> findById(Long id) {
        return technicianRepository.findById(id);
    }

    public List<Technician> getPendingTechnicians() {
        return technicianRepository.findByAuthorizedFalse();
    }

}
