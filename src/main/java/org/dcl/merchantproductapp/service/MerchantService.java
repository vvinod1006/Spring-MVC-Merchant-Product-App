package org.dcl.merchantproductapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.dcl.merchantproductapp.repository.MerchantRepository;
import org.dcl.merchantproductapp.dto.Merchant;

@Service
@Transactional
public class MerchantService {
	@Autowired
	private MerchantRepository repository;

	public void register(Merchant m) {
		if (repository.emailExists(m.getEmail()))
			throw new IllegalArgumentException("An account with this email already exists.");
		if (repository.phoneExists(m.getPhone()))
			throw new IllegalArgumentException("An account with this phone number already exists.");
		repository.save(m);
	}

	@Transactional(readOnly = true)
	public Merchant login(String email, String password) {
		return repository.findByEmailAndPassword(email, password);
	}
}
