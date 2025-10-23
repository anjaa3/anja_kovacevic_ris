package com.example.BeautyFinder.repository;

import com.example.BeautyFinder.dto.SalonReportDTO;
import com.example.BeautyFinder.model.Kategorija;
import com.example.BeautyFinder.model.Salon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import com.example.BeautyFinder.dto.CityReportDTO;

@Repository
public interface SalonRepository extends JpaRepository<Salon, Long> {

	List<Salon> findByGrad(String grad);

	List<Salon> findByKategorijeContains(Kategorija kategorija);

	List<Salon> findByNazivContainingIgnoreCase(String naziv);

	List<Salon> findByGradAndKategorijeContains(String grad, Kategorija kategorija);

	@Query("SELECT new com.example.BeautyFinder.dto.SalonReportDTO(s.naziv, COALESCE(AVG(r.ocena), 0.0), COUNT(r.id)) "
			+ "FROM Salon s LEFT JOIN s.recenzije r " + "GROUP BY s.id, s.naziv "
			+ "ORDER BY COALESCE(AVG(r.ocena), 0.0) DESC")
	List<SalonReportDTO> getSalonReportData();

	@Query("SELECT new com.example.BeautyFinder.dto.CityReportDTO(s.grad, COUNT(DISTINCT s.id), COUNT(r.id)) "
			+ "FROM Salon s LEFT JOIN s.recenzije r " + "GROUP BY s.grad " + "ORDER BY s.grad ASC")
	List<CityReportDTO> getCityReportData();

}