package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.Ebike;
import org.springframework.stereotype.Service;
import be.kdg.evalebike.repositories.EBikeRepository;


import java.util.List;
import java.util.Optional;

@Service
public class EBikeService {
    private final EBikeRepository ebikeRepository;

    public EBikeService(EBikeRepository eBikeRepository) {
        this.ebikeRepository = eBikeRepository;
    }

    public Ebike createEbike(Ebike eBike) {
        return ebikeRepository.save(eBike);
    }

    public Optional<Ebike> getOneEBike(Long ebikeId) {
        return ebikeRepository.findById(ebikeId);
    }

    public List<Ebike> getAllEBike() {
        return ebikeRepository.findAll();
    }

    public List<Ebike> getAllEBikeByCustomer(Long userId) {
        return ebikeRepository.findByCustomer_UserId(userId);
    }

    public void deleteEBike(Long ebikeId) {
        ebikeRepository.deleteById(ebikeId);
    }

    public Ebike updateEbike(Ebike eBike) {
        return ebikeRepository.save(eBike);
    }

}
