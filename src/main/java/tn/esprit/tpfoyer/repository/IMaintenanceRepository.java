package tn.esprit.tpfoyer.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.tpfoyer.domain.Maintenance;

public interface IMaintenanceRepository extends JpaRepository<Maintenance, Long> {
    @Query("SELECT m FROM Maintenance m WHERE m.vehicule.idVehicule = :idVehicule ORDER BY m.idMaintenance ASC")
    List<Maintenance> findByVehiculeIdJpql(@Param("idVehicule") Long idVehicule);
}
