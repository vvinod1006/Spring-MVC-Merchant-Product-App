package org.dcl.merchantproductapp.repository;

import java.util.List;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.dcl.merchantproductapp.dto.*;

@Repository
public class ProductRepository {
	@Autowired
	private SessionFactory sessionFactory;

	public void save(int merchantId, Product product) {
		Merchant m = sessionFactory.getCurrentSession().get(Merchant.class, merchantId);
		if (m == null)
			throw new IllegalArgumentException("Merchant account not found.");
		product.setMerchant(m);
		sessionFactory.getCurrentSession().save(product);
	}

	public List<Product> findByMerchantId(int id) {
		return sessionFactory.getCurrentSession()
				.createQuery("from Product p where p.merchant.id=:id order by p.id desc", Product.class)
				.setParameter("id", id).list();
	}
}
