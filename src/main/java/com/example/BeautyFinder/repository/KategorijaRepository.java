package com.example.BeautyFinder.repository;

import com.example.BeautyFinder.dto.KategorijaReportDTO;
import com.example.BeautyFinder.model.Kategorija;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface KategorijaRepository extends JpaRepository<Kategorija, Long> {

	@Query("SELECT new com.example.BeautyFinder.dto.KategorijaReportDTO(k.naziv, COUNT(s.id)) " +

			"FROM Kategorija k LEFT JOIN k.saloni s " + "GROUP BY k.id, k.naziv " + "ORDER BY k.naziv ASC")
	List<KategorijaReportDTO> getCategoryReportData(); // Proveri tip liste ovde
}