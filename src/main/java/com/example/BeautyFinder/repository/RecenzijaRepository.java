package com.example.BeautyFinder.repository;

import com.example.BeautyFinder.model.Recenzija;
import com.example.BeautyFinder.model.Salon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecenzijaRepository extends JpaRepository<Recenzija, Long> {

	List<Recenzija> findBySalon(Salon salon);

	List<Recenzija> findByKorisnikId(Long korisnikId);

	@Query("SELECT AVG(r.ocena) FROM Recenzija r WHERE r.salon = ?1")
	Double findAverageRatingBySalon(Salon salon);
}