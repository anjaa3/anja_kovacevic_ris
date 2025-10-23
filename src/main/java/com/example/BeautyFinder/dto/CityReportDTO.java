package com.example.BeautyFinder.dto;

public class CityReportDTO {

	private String grad;
	private Long brojSalona;
	private Long brojRecenzija;

	public CityReportDTO(String grad, Long brojSalona, Long brojRecenzija) {
		this.grad = grad;
		this.brojSalona = brojSalona;
		this.brojRecenzija = brojRecenzija;
	}

	public String getGrad() {
		return grad;
	}

	public Long getBrojSalona() {
		return brojSalona;
	}

	public Long getBrojRecenzija() {
		return brojRecenzija;
	}
}