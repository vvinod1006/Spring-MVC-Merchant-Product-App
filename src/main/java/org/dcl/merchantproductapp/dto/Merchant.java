package org.dcl.merchantproductapp.dto;

import java.util.*;
import javax.persistence.*;

@Entity
@Table(name = "merchant")
public class Merchant {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(nullable = false)
	private String name;
	@Column(nullable = false, unique = true)
	private long phone;
	@Column(name = "gst_num", nullable = false)
	private String gst_num;
	@Column(nullable = false, unique = true)
	private String email;
	@Column(nullable = false)
	private String password;
	@OneToMany(mappedBy = "merchant", fetch = FetchType.LAZY)
	private List<Product> products = new ArrayList<Product>();

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String v) {
		name = v;
	}

	public long getPhone() {
		return phone;
	}

	public void setPhone(long v) {
		phone = v;
	}

	public String getGst_num() {
		return gst_num;
	}

	public void setGst_num(String v) {
		gst_num = v;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String v) {
		email = v;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String v) {
		password = v;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> v) {
		products = v;
	}
}
