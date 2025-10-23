package com.example.BeautyFinder.service;

import com.example.BeautyFinder.model.Korisnik;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.Optional;

public interface KorisnikService extends UserDetailsService {

	Optional<Korisnik> findByUsername(String username);

	Korisnik save(Korisnik korisnik);
}