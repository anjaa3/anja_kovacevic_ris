package com.example.BeautyFinder.controller;

import com.example.BeautyFinder.model.Kategorija;
import com.example.BeautyFinder.model.Salon;
import com.example.BeautyFinder.service.KategorijaService;
import com.example.BeautyFinder.service.SalonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {

	private static final String SALON2 = "salon";

	private static final String ID2 = "id";

	private static final String KATEGORIJA2 = "kategorija";

	@Autowired
	private SalonService salonService;

	@Autowired
	private KategorijaService kategorijaService;

	@GetMapping
	public String adminHome(Model model) {
		model.addAttribute("saloni", salonService.findAll());
		model.addAttribute("kategorije", kategorijaService.findAll());
		return "admin/admin_panel";
	}

	@GetMapping("/kategorija/dodaj")
	public String showAddKategorijaForm(Model model) {
		model.addAttribute(KATEGORIJA2, new Kategorija());
		return "admin/forma_kategorija";
	}

	@PostMapping("/kategorija/sacuvaj")
	public String saveKategorija(@ModelAttribute(KATEGORIJA2) Kategorija kategorija) {
		kategorijaService.save(kategorija);
		return "redirect:/admin";
	}

	@GetMapping("/kategorija/izmeni/{id}")
	public String showEditKategorijaForm(@PathVariable(ID2) Long id, Model model) {
		Optional<Kategorija> kategorijaOpt = kategorijaService.findById(id);
		if (kategorijaOpt.isPresent()) {
			model.addAttribute(KATEGORIJA2, kategorijaOpt.get());
			return "admin/forma_kategorija";
		}
		return "redirect:/admin";
	}

	@GetMapping("/kategorija/obrisi/{id}")
	public String deleteKategorija(@PathVariable(ID2) Long id) {
		kategorijaService.deleteById(id);
		return "redirect:/admin";
	}

	@GetMapping("/salon/dodaj")
	public String showAddSalonForm(Model model) {
		model.addAttribute(SALON2, new Salon());
		model.addAttribute("sveKategorije", kategorijaService.findAll());
		return "admin/forma_salon";
	}

	@PostMapping("/salon/sacuvaj")
	public String saveSalon(@ModelAttribute(SALON2) Salon salon) {
		salonService.save(salon);
		return "redirect:/admin";
	}

	@GetMapping("/salon/izmeni/{id}")
	public String showEditSalonForm(@PathVariable(ID2) Long id, Model model) {
		Optional<Salon> salonOpt = salonService.findById(id);
		if (salonOpt.isPresent()) {
			model.addAttribute(SALON2, salonOpt.get());
			model.addAttribute("sveKategorije", kategorijaService.findAll());
			return "admin/forma_salon";
		}
		return "redirect:/admin";
	}

	@GetMapping("/salon/obrisi/{id}")
	public String deleteSalon(@PathVariable(ID2) Long id) {
		salonService.deleteById(id);
		return "redirect:/admin";
	}
}