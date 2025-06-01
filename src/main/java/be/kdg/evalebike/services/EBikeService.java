package be.kdg.evalebike.services;

import be.kdg.evalebike.controllers.api.dtos.EbikeCustomerIdDto;
import be.kdg.evalebike.controllers.api.dtos.EbikeDto;
import be.kdg.evalebike.controllers.api.dtos.EbikeIdDto;
import be.kdg.evalebike.domain.Ebike;
import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestReport;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import be.kdg.evalebike.repositories.EBikeRepository;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EBikeService {
    private final EBikeRepository ebikeRepository;

    public EBikeService(EBikeRepository eBikeRepository) {
        this.ebikeRepository = eBikeRepository;
    }

    public Ebike createEBike(Ebike eBike) {
        return ebikeRepository.save(eBike);
    }

    public List<Ebike> getAllEBikeByCustomer(Long userId) {
        return ebikeRepository.findByCustomer_UserId(userId);
    }

    public List<Ebike> getAllEBikesWithEBikeModelAndTests() {
        return ebikeRepository.findAllByEbikeModelAndTests();
    }

    public List<Ebike> getAllEBikesWithEBikeModel() {
        List<Ebike> bikes = ebikeRepository.findAllByEbikeModel();

        for (Ebike bike : bikes) {
            if (bike.getTests() != null) {
                bike.setTests(
                        bike.getTests().stream()
                                .sorted(Comparator.comparing(Test::getDate).reversed())
                                .toList()
                );
            }
        }

        return bikes;
    }

    public List<Ebike> getAllEBikesWithEBikeModelForTechnician(Long technicianId) {
        List<Ebike> bikes = ebikeRepository.findAllByEbikeModelByTechnician(technicianId);

        for (Ebike bike : bikes) {
            if (bike.getTests() != null) {
                bike.setTests(
                        bike.getTests().stream()
                                .sorted(Comparator.comparing(Test::getDate).reversed())
                                .toList()
                );
            }
        }

        return bikes;
    }

    public List<Ebike> getAllEbikes() {
        return ebikeRepository.findAll();}

    public void deleteEBike(Long ebikeId) {
        ebikeRepository.deleteById(ebikeId);
    }

    public Optional<Ebike> getEbike(Long id) {
        return ebikeRepository.findById(id);}

    public Ebike updateEbike(Ebike eBike) {
        return ebikeRepository.save(eBike);
    }

    public Optional<Test> getLastTestFromEbike(Long ebikeId) {
        return ebikeRepository.findLastTestFromEbike(ebikeId);
    }

    public Ebike getEbikeWithTests(Long ebikeId) {return ebikeRepository.findByIdWithTests(ebikeId);}

    public Ebike getEbikebyIdWithEBikeModel(Long ebikeId) {return ebikeRepository.findbyIdWithEBikeModel(ebikeId);}

    public List<Test> getActiveTestsInOwnerWorkshops(Long ownerId) {
        return ebikeRepository.findActiveTestsInOwnerWorkshops(ownerId);
    }

    public long countEbikesByWorkshopId(Long workshopId) {
        return ebikeRepository.countEbikesByWorkshopOwnerId(workshopId);
    }

    public long countEbikeByUserId(Long userId) {
        return ebikeRepository.countEBikesByUserId(userId);
    }

    public List<EbikeIdDto> getEbikeByUserId(Long userId) {
        return ebikeRepository.findEbikeByUserId(userId);
    }

    public List<EbikeCustomerIdDto> getEbikeByCustomerId(Long userId) {
        return ebikeRepository.findEbikeByCustomerId(userId);
    }

    @Transactional
    public void deleteBike(Long ebikeId) {
        ebikeRepository.deleteById(ebikeId);
    }

    public Optional<Ebike> getEbikeById(Long ebikeId) {
        return ebikeRepository.findByIdWithEbikeModel(ebikeId);
    }
}
