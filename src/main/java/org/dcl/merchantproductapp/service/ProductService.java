package org.dcl.merchantproductapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.dcl.merchantproductapp.repository.ProductRepository;
import org.dcl.merchantproductapp.dto.Product;

@Service
@Transactional
public class ProductService {
	@Autowired
	private ProductRepository repository;

	public void addProduct(int merchantId, Product p) {
		repository.save(merchantId, p);
	}

	@Transactional(readOnly = true)
	public List<Product> findByMerchantId(int id) {
		return repository.findByMerchantId(id);
	}
}
