package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.Admin;
import be.kdg.evalebike.domain.Ebike;
import be.kdg.evalebike.repositories.AdminRepository;
import be.kdg.evalebike.repositories.EBikeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EBikeService {

    private final EBikeRepository bikeRepository;

    public EBikeService(EBikeRepository bikeRepository) {
        this.bikeRepository = bikeRepository;
    }

    public List<Ebike> getAllEbikes() {
        return bikeRepository.findAll();
    }

    public Optional<Ebike> getEbike(Long id) {
        return bikeRepository.findById(id);
    }
}
