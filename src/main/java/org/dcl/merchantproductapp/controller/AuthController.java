package org.dcl.merchantproductapp.controller;

import javax.servlet.http.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.dcl.merchantproductapp.dto.Merchant;
import org.dcl.merchantproductapp.service.MerchantService;

@Controller
public class AuthController {
	@Autowired
	private MerchantService merchantService;

	@GetMapping({ "/", "/login" })
	public String loginPage(HttpSession session) {
		return session.getAttribute("merchantId") != null ? "redirect:/dashboard" : "login";
	}

	@PostMapping("/login")
	public String login(@RequestParam String email, @RequestParam String password, HttpServletRequest request,
			Model model) {
		if (email.trim().isEmpty() || password.isEmpty()) {
			model.addAttribute("error", "Enter email and password.");
			return "login";
		}
		Merchant m = merchantService.login(email.trim(), password);
		if (m == null) {
			model.addAttribute("error", "Invalid email or password.");
			return "login";
		}
		HttpSession old = request.getSession(false);
		if (old != null)
			old.invalidate();
		HttpSession s = request.getSession(true);
		s.setAttribute("merchantId", m.getId());
		s.setAttribute("merchantName", m.getName());
		return "redirect:/dashboard";
	}

	@GetMapping("/register")
	public String registerPage() {
		return "register";
	}

	@PostMapping("/register")
	public String register(@RequestParam String name, @RequestParam String phone, @RequestParam String gst_num,
			@RequestParam String email, @RequestParam String password, Model model) {
		try {
			if (blank(name) || blank(phone) || blank(gst_num) || blank(email) || blank(password))
				throw new IllegalArgumentException("Complete all fields.");
			if (!phone.matches("[0-9]{10}"))
				throw new IllegalArgumentException("Enter a valid 10-digit phone number.");
			if (password.length() < 8)
				throw new IllegalArgumentException("Password must contain at least 8 characters.");
			Merchant m = new Merchant();
			m.setName(name.trim());
			m.setPhone(Long.parseLong(phone));
			m.setGst_num(gst_num.trim());
			m.setEmail(email.trim());
			m.setPassword(password);
			merchantService.register(m);
			return "redirect:/login?registered=1";
		} catch (IllegalArgumentException e) {
			model.addAttribute("error", e.getMessage());
			return "register";
		}
	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		if (session != null)
			session.invalidate();
		return "redirect:/login";
	}

	private boolean blank(String s) {
		return s == null || s.trim().isEmpty();
	}
}
