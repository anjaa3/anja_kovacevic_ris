package com.example.BeautyFinder.model;

import jakarta.persistence.*;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "salon")
public class Salon {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String naziv;

	@Column(nullable = false)
	private String adresa;

	@Column(nullable = false)
	private String grad;

	private String telefon;

	@Column(columnDefinition = "TEXT")
	private String opis;

	@Column(name = "putanja_slike")
	private String putanjaSlike;

	@OneToMany(mappedBy = "salon", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Recenzija> recenzije;

	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "salon_kategorija", joinColumns = @JoinColumn(name = "salon_id"), inverseJoinColumns = @JoinColumn(name = "kategorija_id"))
	private Set<Kategorija> kategorije;

	public Salon() {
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

	public String getAdresa() {
		return adresa;
	}

	public void setAdresa(String adresa) {
		this.adresa = adresa;
	}

	public String getGrad() {
		return grad;
	}

	public void setGrad(String grad) {
		this.grad = grad;
	}

	public String getTelefon() {
		return telefon;
	}

	public void setTelefon(String telefon) {
		this.telefon = telefon;
	}

	public String getOpis() {
		return opis;
	}

	public void setOpis(String opis) {
		this.opis = opis;
	}

	public String getPutanjaSlike() {
		return putanjaSlike;
	}

	public void setPutanjaSlike(String putanjaSlike) {
		this.putanjaSlike = putanjaSlike;
	}

	public List<Recenzija> getRecenzije() {
		return recenzije;
	}

	public void setRecenzije(List<Recenzija> recenzije) {
		this.recenzije = recenzije;
	}

	public Set<Kategorija> getKategorije() {
		return kategorije;
	}

	public void setKategorije(Set<Kategorija> kategorije) {
		this.kategorije = kategorije;
	}
}