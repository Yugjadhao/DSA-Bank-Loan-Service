
package com.dsa.controller;

import com.dsa.repository.*;
import com.dsa.model.Agent;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

    private final AgentRepository agents;
    private final CustomerRepository customers;
    private final LoanApplicationRepository applications;
    private final LoanProductRepository products;
    private final CommissionRepository commissions;

    public HomeController(
            AgentRepository agents,
            CustomerRepository customers,
            LoanApplicationRepository applications,
            LoanProductRepository products,
            CommissionRepository commissions) {

        this.agents = agents;
        this.customers = customers;
        this.applications = applications;
        this.products = products;
        this.commissions = commissions;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model, HttpSession session) {

        if (session.getAttribute("agentId") == null) {
            return "redirect:/login";
        }

        model.addAttribute("customerCount", customers.count());
        model.addAttribute("applicationCount", applications.count());
        model.addAttribute("productCount", products.count());
        model.addAttribute("commissionCount", commissions.count());

        model.addAttribute("recentApplications", applications.findAll());

        return "dashboard";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        Agent agent = agents.findAll()
                .stream()
                .filter(a -> a.getEmail().equals(email)
                        && a.getPassword().equals(password))
                .findFirst()
                .orElse(null);

        if (agent == null) {
            model.addAttribute("error", "Invalid email or password");
            return "login";
        }

        session.setAttribute("agentId", agent.getId());
        session.setAttribute("agentName", agent.getName());

        return "redirect:/dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
