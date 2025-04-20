package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.WorkShopOwner;
import be.kdg.evalebike.repositories.WorkshopOwnerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class WorkshopOwnerService {
    private final WorkshopOwnerRepository workshopOwnerRepository;

    public WorkshopOwnerService(WorkshopOwnerRepository workshopOwnerRepository) {
        this.workshopOwnerRepository = workshopOwnerRepository;
    }

    @Transactional
    public Optional<WorkShopOwner> getWorkshopOwner(Long id) {
        return workshopOwnerRepository.findById(id);
    }

    public List<WorkShopOwner> getAllWorkshopOwner() {
        return workshopOwnerRepository.findAll();
    }

    public Optional<WorkShopOwner> getWorkshopOwnerByUserId(long userId) {
        return workshopOwnerRepository.findById(userId);
    }

    public Optional<WorkShopOwner> getWorkShopOwnerWithWorkShops(Long id) {
        return Optional.ofNullable(workshopOwnerRepository.findByIdWithWorkShops(id));
    }


    //    public List<WorkshopOwner> getTechniciansByWorkshopId(Long workshopId) {
//        return workshopownerRepository.findTechniciansByWorkshopId(workshopId);
//    }

}
