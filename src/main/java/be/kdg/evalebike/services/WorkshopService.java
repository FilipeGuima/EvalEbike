package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.WorkShop;
import be.kdg.evalebike.repositories.WorkshopRepository;
import org.hibernate.jdbc.Work;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class WorkshopService {
    private WorkshopRepository workshopRepository;
    public WorkshopService(WorkshopRepository workshopRepository) {
        this.workshopRepository = workshopRepository;
    }

    public Optional<WorkShop> findById(Long id) {
        return workshopRepository.findById(id);
    }

    public List<WorkShop> findAll() {
        return workshopRepository.findAll();
    }

    @Transactional
    public WorkShop addWorkshop(WorkShop workshop) {
        return workshopRepository.save(workshop);
    }

    @Transactional
    public void deleteWorkshop(Long workshopId) {
        workshopRepository.deleteById(workshopId);
    }

    public Optional<List<WorkShop>> getWorkshopsByName(String name) { return workshopRepository.findAllByNameContainingIgnoreCase(name);}


    public Optional<List<WorkShop>> getWorkshopsByOwner(Long ownerUserId) {
        return workshopRepository.findByOwnerUserId(ownerUserId);
    }





}

