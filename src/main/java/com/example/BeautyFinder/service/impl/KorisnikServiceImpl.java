package com.example.BeautyFinder.service.impl;

import com.example.BeautyFinder.model.Korisnik;
import com.example.BeautyFinder.repository.KorisnikRepository;
import com.example.BeautyFinder.service.KorisnikService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
// DODAJEMO NOVI IMPORT
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;

@Service
public class KorisnikServiceImpl implements KorisnikService {

	@Autowired
	private KorisnikRepository korisnikRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Korisnik korisnik = korisnikRepository.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("Korisnik nije pronađen: " + username));

		GrantedAuthority authority = new SimpleGrantedAuthority(korisnik.getUloga());

		return new User(korisnik.getUsername(), korisnik.getPassword(), Collections.singleton(authority));
	}

	@Override
	public Optional<Korisnik> findByUsername(String username) {
		return korisnikRepository.findByUsername(username);
	}

	@Override
	public Korisnik save(Korisnik korisnik) {
		korisnik.setPassword(passwordEncoder.encode(korisnik.getPassword()));
		return korisnikRepository.save(korisnik);
	}
}