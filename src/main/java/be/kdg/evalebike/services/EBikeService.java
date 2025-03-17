package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.Admin;
import be.kdg.evalebike.domain.Ebike;
import be.kdg.evalebike.domain.TestReport;
import org.springframework.stereotype.Service;
import be.kdg.evalebike.repositories.AdminRepository;
import be.kdg.evalebike.repositories.EBikeRepository;
import org.springframework.stereotype.Service;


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


    public List<Ebike> getAllEBikeByCustomer(Long userId) {
        return ebikeRepository.findByCustomer_UserId(userId);
    }

    public List<Ebike> getAllEBikesWithEBikeModel() {
        return ebikeRepository.findAllByEbikeModel();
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

    public Optional<TestReport> getLastTestReportFromEbike(Long ebikeId) {
        return ebikeRepository.findLastTestReportFromEbike(ebikeId);
    }

}
