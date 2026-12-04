package org.dcl.merchantproductapp.controller;

import javax.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.dcl.merchantproductapp.dto.Product;
import org.dcl.merchantproductapp.service.ProductService;

@Controller
public class ProductController {
	@Autowired
	private ProductService productService;

	@GetMapping("/products")
	public String products(HttpSession session, Model model) {
		Integer id = (Integer) session.getAttribute("merchantId");
		if (id == null)
			return "redirect:/login";
		model.addAttribute("products", productService.findByMerchantId(id));
		return "products";
	}

	@GetMapping("/products/add")
	public String addPage(HttpSession session) {
		return session.getAttribute("merchantId") == null ? "redirect:/login" : "add-product";
	}

	@PostMapping("/products")
	public String add(@RequestParam String name, @RequestParam String brand, @RequestParam String category,
			@RequestParam String price, HttpSession session, Model model) {
		Integer id = (Integer) session.getAttribute("merchantId");
		if (id == null)
			return "redirect:/login";
		try {
			if (blank(name) || blank(brand) || blank(category))
				throw new IllegalArgumentException("Complete all fields.");
			double value = Double.parseDouble(price);
			if (Double.isNaN(value) || Double.isInfinite(value) || value < 0)
				throw new IllegalArgumentException("Enter a valid non-negative price.");
			Product p = new Product();
			p.setName(name.trim());
			p.setBrand(brand.trim());
			p.setCategory(category.trim());
			p.setPrice(value);
			productService.addProduct(id, p);
			return "redirect:/products?added=1";
		} catch (IllegalArgumentException e) {
			model.addAttribute("error", e.getMessage());
			return "add-product";
		}
	}

	private boolean blank(String s) {
		return s == null || s.trim().isEmpty();
	}
}
