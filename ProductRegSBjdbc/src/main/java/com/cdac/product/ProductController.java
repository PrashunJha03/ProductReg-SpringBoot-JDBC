package com.cdac.product;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class ProductController {

    @Autowired
    private ProductDAO dao;

    // Display Registration Form
    @GetMapping("/")
    public String home() {

        return "index";
    }

    // Insert Product
    @PostMapping("/save")
    public String saveProduct(Product p, Model model) {

        int result = dao.insertProduct(p);

        if (result > 0) {
            model.addAttribute("msg",
                    "Product Registered Successfully!");
        }

        return "success";
    }

    // View All Products
    @GetMapping("/view")
    public String viewProducts(Model model) {

        List<Product> products = dao.getAllProducts();

        model.addAttribute("products", products);

        return "view";
    }
}
