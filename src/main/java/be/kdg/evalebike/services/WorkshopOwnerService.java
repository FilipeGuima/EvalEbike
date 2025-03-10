package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.WorkShopOwner;
import be.kdg.evalebike.repositories.WorkshopOwnerRepository;
import org.springframework.stereotype.Service;

@Service
public class WorkshopOwnerService {
    private final WorkshopOwnerRepository workshopOwnerRepository;

    public WorkshopOwnerService(WorkshopOwnerRepository workshopOwnerRepository) {
        this.workshopOwnerRepository = workshopOwnerRepository;
    }

    public WorkShopOwner findById(Long id) {
        return workshopOwnerRepository.findById(id).orElse(null);
    }
}
