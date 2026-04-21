package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;

@Controller
public class InventoryController {

    @Autowired
    private ProductRepository repo;

    // Load homepage
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("products", repo.findAll());
        return "index";
    }

    // THIS IS THE NEW PART (important)
    @PostMapping("/updateStock")
    public String updateStock(@RequestParam Integer pid,
                              @RequestParam Integer change) {

        Product p = repo.findById(pid).orElse(null);

        if (p != null) {
            int newQty = p.getQuantity() + change;

            // prevent negative stock
            if (newQty >= 0) {
                p.setQuantity(newQty);
                repo.save(p);
            }
        }

        return "redirect:/";
    }
}