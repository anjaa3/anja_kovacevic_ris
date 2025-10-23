package com.example.BeautyFinder.dto;

public class SalonReportDTO {

	private String naziv;
	private Double prosecnaOcena;
	private Long brojRecenzija;

	public SalonReportDTO(String naziv, Double prosecnaOcena, Long brojRecenzija) {
		this.naziv = naziv;
		this.prosecnaOcena = prosecnaOcena;
		this.brojRecenzija = brojRecenzija;
	}

	public String getNaziv() {
		return naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public Double getProsecnaOcena() {
		return prosecnaOcena;
	}

	public void setProsecnaOcena(Double prosecnaOcena) {
		this.prosecnaOcena = prosecnaOcena;
	}

	public Long getBrojRecenzija() {
		return brojRecenzija;
	}

	public void setBrojRecenzija(Long brojRecenzija) {
		this.brojRecenzija = brojRecenzija;
	}
}