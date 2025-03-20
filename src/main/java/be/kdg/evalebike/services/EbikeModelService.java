package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.Ebike;
import be.kdg.evalebike.domain.EbikeModel;
import be.kdg.evalebike.repositories.EbikeModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EbikeModelService {

    private final EbikeModelRepository ebikeModelRepository;

    public EbikeModelService(EbikeModelRepository ebikeModelRepository) {
        this.ebikeModelRepository = ebikeModelRepository;
    }

    public List<EbikeModel> getAllEbikeModels() {
        return ebikeModelRepository.findAll();
    }

    public EbikeModel getEbikeModelById(Long id) {
        return ebikeModelRepository.findById(id).orElse(null);
    }

    public List<String> getAllBikeTypes() {
        return ebikeModelRepository.findDistinctByTypeNotNull()
                .stream()
                .map(EbikeModel::getType)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<String> getAllBikeBrands() {
        return ebikeModelRepository.findDistinctByBrandNotNull()
                .stream()
                .map(EbikeModel::getBrand)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<String> getTypesByBrand(Long brandId) {
        return ebikeModelRepository.findTypesByBrand(brandId);
    }

    public List<EbikeModel> getModelsByBrandId(Long brandId) {
        return ebikeModelRepository.findByEbikeModelId(brandId);
    }

}
