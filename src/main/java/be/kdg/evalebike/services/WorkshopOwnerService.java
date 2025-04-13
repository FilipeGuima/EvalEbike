package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.WorkShopOwner;
import be.kdg.evalebike.repositories.WorkshopOwnerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkshopOwnerService {
    private final WorkshopOwnerRepository workshopOwnerRepository;

    public WorkshopOwnerService(WorkshopOwnerRepository workshopOwnerRepository) {
        this.workshopOwnerRepository = workshopOwnerRepository;
    }

    public Optional<WorkShopOwner> getWorkshopOwner(Long id) {
        return workshopOwnerRepository.findById(id);
    }

    public List<WorkShopOwner> getAllWorkshopOwner() {
        return workshopOwnerRepository.findAll();
    }

    public Optional<WorkShopOwner> getWorkshopOwnerByUserId(long userId) {
        return workshopOwnerRepository.findById(userId);
    }

    //    public List<WorkshopOwner> getTechniciansByWorkshopId(Long workshopId) {
//        return workshopownerRepository.findTechniciansByWorkshopId(workshopId);
//    }

}
