package com.example.BeautyFinder.dto;

public class KategorijaReportDTO {
	private String nazivKategorije;
	private Long brojSalona;

	public KategorijaReportDTO(String nazivKategorije, Long brojSalona) {
		this.nazivKategorije = nazivKategorije;
		this.brojSalona = brojSalona;
	}

	public String getNazivKategorije() {
		return nazivKategorije;
	}

	public Long getBrojSalona() {
		return brojSalona;
	}
}