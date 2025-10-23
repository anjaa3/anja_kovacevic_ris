package com.example.BeautyFinder.service.impl;

import com.example.BeautyFinder.dto.CityReportDTO;
// *** VAŽNI IMPORTOVI ***
import com.example.BeautyFinder.dto.KategorijaReportDTO; // Proveri ime DTO
import com.example.BeautyFinder.dto.SalonReportDTO;
import com.example.BeautyFinder.repository.KategorijaRepository; // Da li si dodala ovaj import?
import com.example.BeautyFinder.repository.SalonRepository;
import com.example.BeautyFinder.service.ReportService;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.slf4j.Logger; // Logovanje
import org.slf4j.LoggerFactory; // Logovanje
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

	private static final Logger logger = LoggerFactory.getLogger(ReportServiceImpl.class);

	@Autowired
	private SalonRepository salonRepository;

	@Autowired
	private KategorijaRepository kategorijaRepository;

	@Override
	public byte[] generateSalonRatingReport() throws Exception {
		// ... (kod za prvi izveštaj) ...
		logger.info("Pokretanje generisanja izveštaja o prosečnim ocenama...");
		List<SalonReportDTO> reportData = salonRepository.getSalonReportData();
		logger.info("Dobavljeno {} redova podataka za izveštaj o ocenama.", reportData.size());
		File reportTemplateFile = ResourceUtils.getFile("classpath:reports/prosecne_ocene.jrxml");
		logger.info("Uspešno učitan templejt: {}", reportTemplateFile.getAbsolutePath());
		JasperReport jasperReport = JasperCompileManager.compileReport(reportTemplateFile.getAbsolutePath());
		logger.info("Templejt za ocene uspešno kompajliran.");
		JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(reportData);
		Map<String, Object> parameters = new HashMap<>();
		logger.info("Popunjavanje izveštaja o ocenama podacima...");
		JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
		logger.info("Izveštaj o ocenama uspešno popunjen.");
		logger.info("Eksportovanje izveštaja o ocenama u PDF...");
		byte[] pdfBytes = JasperExportManager.exportReportToPdf(jasperPrint);
		logger.info("PDF za ocene uspešno generisan (veličina: {} bajtova).", pdfBytes.length);
		return pdfBytes;
	}

	@Override
	public byte[] generateReportByCategoryChart() throws Exception {
		logger.info("Pokretanje generisanja izveštaja po kategorijama..."); // LOG 1

		List<KategorijaReportDTO> reportData = kategorijaRepository.getCategoryReportData();
		logger.info("Dobavljeno {} redova podataka za izveštaj po kategorijama.", reportData.size());

		if (reportData.isEmpty()) {
			logger.warn("Nema podataka za izveštaj po kategorijama!");

		}

		File reportTemplateFile = ResourceUtils.getFile("classpath:reports/po_kategorijama.jrxml");
		logger.info("Uspešno učitan templejt: {}", reportTemplateFile.getAbsolutePath());

		JasperReport jasperReport = JasperCompileManager.compileReport(reportTemplateFile.getAbsolutePath());
		logger.info("Templejt po kategorijama uspešno kompajliran.");

		JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(reportData);

		Map<String, Object> parameters = new HashMap<>();

		logger.info("Popunjavanje izveštaja po kategorijama podacima...");
		JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
		logger.info("Izveštaj po kategorijama uspešno popunjen.");

		logger.info("Eksportovanje izveštaja po kategorijama u PDF...");
		byte[] pdfBytes = JasperExportManager.exportReportToPdf(jasperPrint);
		logger.info("PDF po kategorijama uspešno generisan (veličina: {} bajtova).", pdfBytes.length);

		return pdfBytes;
	}

	@Override
	public byte[] generateReportByCity() throws Exception {
		logger.info("Pokretanje generisanja izveštaja po gradovima...");

		List<CityReportDTO> reportData = salonRepository.getCityReportData();
		logger.info("Dobavljeno {} redova podataka za izveštaj po gradovima.", reportData.size());

		if (reportData.isEmpty()) {
			logger.warn("Nema podataka za izveštaj po gradovima!");

		}

		File reportTemplateFile = ResourceUtils.getFile("classpath:reports/po_gradovima.jrxml");
		logger.info("Uspešno učitan templejt: {}", reportTemplateFile.getAbsolutePath());

		JasperReport jasperReport = JasperCompileManager.compileReport(reportTemplateFile.getAbsolutePath());
		logger.info("Templejt po gradovima uspešno kompajliran.");

		JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(reportData);

		Map<String, Object> parameters = new HashMap<>();

		logger.info("Popunjavanje izveštaja po gradovima podacima...");
		JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
		logger.info("Izveštaj po gradovima uspešno popunjen.");

		logger.info("Eksportovanje izveštaja po gradovima u PDF...");
		byte[] pdfBytes = JasperExportManager.exportReportToPdf(jasperPrint);
		logger.info("PDF po gradovima uspešno generisan (veličina: {} bajtova).", pdfBytes.length);

		return pdfBytes;
	}
}