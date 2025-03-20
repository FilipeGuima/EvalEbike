package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Customer;
import be.kdg.evalebike.domain.EbikeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EbikeModelRepository extends JpaRepository<EbikeModel, Long> {

    List<EbikeModel> findDistinctByTypeNotNull();

    List<EbikeModel> findByEbikeModelId(Long brandId);

    List<EbikeModel> findDistinctByBrandNotNull();

    @Query("SELECT DISTINCT e.type FROM EbikeModel e WHERE e.ebikeModelId = :brandId")
    List<String> findTypesByBrand(@Param("brandId") Long brandId);
}
