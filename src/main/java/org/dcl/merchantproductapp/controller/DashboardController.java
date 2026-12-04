package org.dcl.merchantproductapp.controller;

import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
	@GetMapping("/dashboard")
	public String dashboard(HttpSession session) {
		return session.getAttribute("merchantId") == null ? "redirect:/login" : "dashboard";
	}
}
