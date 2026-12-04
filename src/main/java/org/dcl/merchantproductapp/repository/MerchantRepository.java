package org.dcl.merchantproductapp.repository;

import java.util.List;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.dcl.merchantproductapp.dto.Merchant;

@Repository
public class MerchantRepository {
	@Autowired
	private SessionFactory sessionFactory;

	public void save(Merchant m) {
		sessionFactory.getCurrentSession().save(m);
	}

	public Merchant findByEmailAndPassword(String email, String password) {
		List<Merchant> r = sessionFactory.getCurrentSession()
				.createQuery("from Merchant m where lower(m.email)=:email and m.password=:password", Merchant.class)
				.setParameter("email", email.toLowerCase()).setParameter("password", password).setMaxResults(1).list();
		return r.isEmpty() ? null : r.get(0);
	}

	public boolean emailExists(String email) {
		Long n = sessionFactory.getCurrentSession()
				.createQuery("select count(m.id) from Merchant m where lower(m.email)=:email", Long.class)
				.setParameter("email", email.toLowerCase()).uniqueResult();
		return n != null && n > 0;
	}

	public boolean phoneExists(long phone) {
		Long n = sessionFactory.getCurrentSession()
				.createQuery("select count(m.id) from Merchant m where m.phone=:phone", Long.class)
				.setParameter("phone", phone).uniqueResult();
		return n != null && n > 0;
	}

	public Merchant findById(int id) {
		return sessionFactory.getCurrentSession().get(Merchant.class, id);
	}
}
