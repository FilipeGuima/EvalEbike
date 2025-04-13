package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.Technician;
import be.kdg.evalebike.domain.WorkShop;
import be.kdg.evalebike.repositories.TechnicianRepository;
import be.kdg.evalebike.repositories.WorkshopRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TechnicianService {
    private final TechnicianRepository technicianRepository;
    private final WorkshopRepository workshopRepository;

    public TechnicianService(TechnicianRepository technicianRepository, WorkshopRepository workshopRepository) {
        this.technicianRepository = technicianRepository;
        this.workshopRepository = workshopRepository;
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

}
