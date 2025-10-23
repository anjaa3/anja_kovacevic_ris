package com.example.BeautyFinder.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "recenzija")
public class Recenzija {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private int ocena; // 1-5

	@Column(columnDefinition = "TEXT")
	private String komentar;

	@Column(name = "datum_kreiranja", insertable = false, updatable = false) // <-- Uklonjen columnDefinition
	@Temporal(TemporalType.TIMESTAMP)
	private Date datumKreiranja;

	@ManyToOne(fetch = FetchType.LAZY) // LAZY = učitaj korisnika samo kad nam zatreba
	@JoinColumn(name = "korisnik_id", nullable = false) // Ovo je kolona u 'recenzija' tabeli
	private Korisnik korisnik;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "salon_id", nullable = false) // Ovo je kolona u 'recenzija' tabeli
	private Salon salon;

	public Recenzija() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public int getOcena() {
		return ocena;
	}

	public void setOcena(int ocena) {
		this.ocena = ocena;
	}

	public String getKomentar() {
		return komentar;
	}

	public void setKomentar(String komentar) {
		this.komentar = komentar;
	}

	public Date getDatumKreiranja() {
		return datumKreiranja;
	}

	public void setDatumKreiranja(Date datumKreiranja) {
		this.datumKreiranja = datumKreiranja;
	}

	public Korisnik getKorisnik() {
		return korisnik;
	}

	public void setKorisnik(Korisnik korisnik) {
		this.korisnik = korisnik;
	}

	public Salon getSalon() {
		return salon;
	}

	public void setSalon(Salon salon) {
		this.salon = salon;
	}
}