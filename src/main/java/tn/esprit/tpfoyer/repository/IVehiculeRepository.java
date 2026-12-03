package tn.esprit.tpfoyer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import tn.esprit.tpfoyer.domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    @Query("SELECT v FROM Maintenance m JOIN m.vehicule v WHERE m.idMaintenance = :idMaintenance")
    List<Vehicule> findByMaintenanceIdJpql(@Param("idMaintenance") Long idMaintenance);

    @Query(value = "SELECT v.* FROM vehicule v JOIN maintenance m ON m.vehicule_id_vehicule = v.id_vehicule WHERE m.id_maintenance = :idMaintenance", nativeQuery = true)
    List<Vehicule> findByMaintenanceIdSql(@Param("idMaintenance") Long idMaintenance);
}
