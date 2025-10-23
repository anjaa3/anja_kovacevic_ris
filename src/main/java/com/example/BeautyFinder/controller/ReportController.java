package com.example.BeautyFinder.controller;

import com.example.BeautyFinder.service.ReportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/izvestaj")
public class ReportController {

	private static final Logger logger = LoggerFactory.getLogger(ReportController.class);

	@Autowired
	private ReportService reportService;

	@GetMapping("/prosecne-ocene")
	public ResponseEntity<byte[]> getProsecneOceneReport() {
		logger.info("Primljen zahtev za izvestaj o prosecnim ocenama.");
		try {
			byte[] pdfData = reportService.generateSalonRatingReport();
			logger.info("Servis vratio PDF podatke za ocene (veličina: {} bajtova).", pdfData.length);
			// ... (ostatak koda za prvi izveštaj) ...
			if (pdfData == null || pdfData.length == 0) {
				logger.error("Generisani PDF podaci za ocene su prazni!");
				return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
			}
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_PDF);
			headers.setContentDispositionFormData("filename", "izvestaj_prosecne_ocene.pdf");
			logger.info("Slanje PDF odgovora za ocene...");
			return new ResponseEntity<>(pdfData, headers, HttpStatus.OK);
		} catch (Exception e) {
			logger.error("Greška pri generisanju izveštaja o ocenama!", e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/po-kategorijama")
	public ResponseEntity<byte[]> getKategorijaChartReport() {
		logger.info("Primljen zahtev za izvestaj po kategorijama.");
		try {
			byte[] pdfData = reportService.generateReportByCategoryChart();
			logger.info("Servis vratio PDF podatke po kategorijama (veličina: {} bajtova).", pdfData.length); // LOG C2

			if (pdfData == null || pdfData.length == 0) {
				logger.error("Generisani PDF podaci po kategorijama su prazni!");
				return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
			}

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_PDF);
			headers.setContentDispositionFormData("filename", "izvestaj_po_kategorijama.pdf");

			logger.info("Slanje PDF odgovora po kategorijama...");
			return new ResponseEntity<>(pdfData, headers, HttpStatus.OK);

		} catch (Exception e) {
			logger.error("Greška pri generisanju izveštaja po kategorijama!", e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/po-gradovima")
	public ResponseEntity<byte[]> getGradoviReport() {
		logger.info("Primljen zahtev za izvestaj po gradovima.");
		try {
			byte[] pdfData = reportService.generateReportByCity();
			logger.info("Servis vratio PDF podatke po gradovima (veličina: {} bajtova).", pdfData.length);

			if (pdfData == null || pdfData.length == 0) {
				logger.error("Generisani PDF podaci po gradovima su prazni!");
				return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
			}

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_PDF);
			headers.setContentDispositionFormData("filename", "izvestaj_po_gradovima.pdf");
			logger.info("Slanje PDF odgovora po gradovima...");
			return new ResponseEntity<>(pdfData, headers, HttpStatus.OK);

		} catch (Exception e) {
			logger.error("Greška pri generisanju izveštaja po gradovima!", e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}