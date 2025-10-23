package com.example.BeautyFinder.model;

import jakarta.persistence.*;
import java.util.Set; // Koristimo Set za ManyToMany da izbegnemo duplikate

@Entity
@Table(name = "kategorija")
public class Kategorija {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true)
	private String naziv;

	@Column(columnDefinition = "TEXT")
	private String opis;

	@ManyToMany(mappedBy = "kategorije")
	private Set<Salon> saloni;

	public Kategorija() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNaziv() {
		return naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public String getOpis() {
		return opis;
	}

	public void setOpis(String opis) {
		this.opis = opis;
	}

	public Set<Salon> getSaloni() {
		return saloni;
	}

	public void setSaloni(Set<Salon> saloni) {
		this.saloni = saloni;
	}
}