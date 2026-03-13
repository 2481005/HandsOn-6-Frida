package com.fridacarolina.handson6_v3;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
    public class ProductController {

        @GetMapping
        public String showListProducts() {
            return "Products/List";
        }

        @GetMapping("/add")
        public String showAddFormProducts(Model model) {
            model.addAttribute("Product", new Product());
            model.addAttribute("categories", Category.values());
            return "products/form";
        }

        @PostMapping("/save")
        public String saveProduct(@ModelAttribute Product product, RedirectAttributes redirectAttributes) {
            System.out.println("Saved product data : ");
            System.out.println("- " + product.getId());
            System.out.println("- " + product.getName());
            System.out.println("- " + product.getPrice());
            System.out.println("- " + product.getStock());
            System.out.println("- " + product.getDescription());
            System.out.println("- " + product.getActive());
            System.out.println("- " + product.getCategory());

            redirectAttributes.addFlashAttribute("message", "Product has been saved successfully");
            return "redirect:/products";
        }
    }
