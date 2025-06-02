package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.WorkShop;
import be.kdg.evalebike.domain.WorkShopOwner;
import be.kdg.evalebike.repositories.WorkshopOwnerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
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

    public boolean approveWorkshopOwner(long workshopOwnerId) {
        var workShopOwnerOptional = workshopOwnerRepository.findById(workshopOwnerId);
        if (workShopOwnerOptional.isEmpty()) {
            return false;
        }
        var workShopOwner = workShopOwnerOptional.get();
        workShopOwner.setAuthorized(true);
        workshopOwnerRepository.save(workShopOwner);
        return true;
    }

    public Optional<WorkShopOwner> getWorkshopOwnerWithWorkshops(long workshopOwnerId) {
        return workshopOwnerRepository.findByIdWithWorkshops(workshopOwnerId);
    }

    public Optional<WorkShopOwner> getWorkshopOwnerByUserId(long userId) {
        return workshopOwnerRepository.findById(userId);
    }

    public Optional<WorkShopOwner> getWorkShopOwnerWithWorkShops(Long id) {
        return workshopOwnerRepository.findByIdWithWorkshops(id);
    }

    //    public List<WorkshopOwner> getTechniciansByWorkshopId(Long workshopId) {
//        return workshopownerRepository.findTechniciansByWorkshopId(workshopId);
//    }

    public long countEbikeByCustomerId(Long userId) {
        return workshopOwnerRepository.countCustomersByWorkshopOwnerId(userId);
    }

    @Transactional
    public void deleteWorkshopOwner(Long workshopOwnerId) {
        workshopOwnerRepository.deleteById(workshopOwnerId);
    }

    public List<WorkShopOwner> getPendingWorkshopOwners() {
        return workshopOwnerRepository.findByAuthorizedFalse();
    }
}
