package com.dsa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.dsa.model.Commission;
import com.dsa.model.LoanApplication;
import com.dsa.repository.CommissionRepository;
import com.dsa.repository.LoanApplicationRepository;
import com.dsa.repository.LoanProductRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoanController {
	private final LoanProductRepository products;
	private final LoanApplicationRepository applications;
	private final CommissionRepository commissions;

	public LoanController(LoanProductRepository p, LoanApplicationRepository a, CommissionRepository c) {
		products = p;
		applications = a;
		commissions = c;
	}

	private boolean logged(HttpSession s) {
		return s.getAttribute("agentId") != null;
	}

	@GetMapping("/products")
	public String products(Model m, HttpSession s) {
		if (!logged(s))
			return "redirect:/login";
		m.addAttribute("products", products.findAll());
		return "products";
	}

	@GetMapping("/applications")
	public String applications(@RequestParam(defaultValue = "") String name,
			@RequestParam(defaultValue = "") String loanType, Model model, HttpSession session) {

		if (!logged(session)) {
			return "redirect:/login";
		}

		model.addAttribute("applications",
				applications.findByApplicantNameContainingIgnoreCaseAndLoanTypeContainingIgnoreCase(name, loanType));

		model.addAttribute("searchName", name);
		model.addAttribute("searchLoanType", loanType);

		return "applications";
	}

	@GetMapping("/applications/new")
	public String newApplication(Model m, HttpSession s) {
		if (!logged(s))
			return "redirect:/login";
		m.addAttribute("application", new LoanApplication());
		m.addAttribute("products", products.findAll());
		return "application-form";
	}

	@PostMapping("/applications/save")
	public String save(@ModelAttribute LoanApplication a, HttpSession s) {
		if (!logged(s))
			return "redirect:/login";
		a.setAgentId((Integer) s.getAttribute("agentId"));
		a.setStatus("PENDING");
		applications.save(a);
		return "redirect:/applications";
	}

	@PostMapping("/applications/status")
	public String status(@RequestParam Integer id, @RequestParam String status, HttpSession s) {
		if (!logged(s))
			return "redirect:/login";
		var a = applications.findById(id).orElseThrow();
		a.setStatus(status);
		applications.save(a);
		if ("APPROVED".equals(status)) {
			Commission c = new Commission();
			c.setApplicationId(id);
			c.setAgentId(a.getAgentId());
			c.setAmount(a.getLoanAmount() * 0.01);
			commissions.save(c);
		}
		return "redirect:/applications";
	}

	@GetMapping("/commissions")
	public String commissions(Model m, HttpSession s) {
		if (!logged(s))
			return "redirect:/login";
		m.addAttribute("commissions", commissions.findAll());
		return "commissions";
	}

	
}
