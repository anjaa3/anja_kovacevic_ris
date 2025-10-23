package com.example.BeautyFinder.service;

public interface ReportService {

	byte[] generateSalonRatingReport() throws Exception;

	byte[] generateReportByCategoryChart() throws Exception;

	byte[] generateReportByCity() throws Exception;
}