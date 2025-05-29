package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.EbikeModel;
import be.kdg.evalebike.repositories.EBikeModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EBikeModelService {

    private final EBikeModelRepository ebikeModelRepository;

    public EBikeModelService(EBikeModelRepository ebikeModelRepository) {
        this.ebikeModelRepository = ebikeModelRepository;
    }

    public List<EbikeModel> getAllEbikeModels() {
        return ebikeModelRepository.findAll();
    }

    public EbikeModel getEbikeModelById(Long id) {
        return ebikeModelRepository.findById(id).orElse(null);
    }

    public List<String> getAllBikeTypes() {
        return ebikeModelRepository.findDistinctByModelNotNull()
                .stream()
                .map(EbikeModel::getModel)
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

    public EbikeModel createEbikeModel(EbikeModel ebikeModel) {
        return ebikeModelRepository.save(ebikeModel);
    }


}
