package io.spring.pan.repo;

import io.spring.pan.model.PanData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PanRepository extends JpaRepository<PanData, String> {
    PanData getPanDataByPanId(String panId);

    boolean existsPanDataByMobile(Long mobile);
}
