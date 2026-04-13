package com.hugo.spring_boot_thymeleaf.controller;

import com.hugo.spring_boot_thymeleaf.model.Product;
import com.hugo.spring_boot_thymeleaf.model.ProductType;
import com.hugo.spring_boot_thymeleaf.repository.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class ProductController {
    private final ProductRepository productRepository;

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("products", productRepository.findAll());
        return "index";
    }

    @GetMapping("/product/new")
    public String newProduct(Model model){
        model.addAttribute("product", new Product());
        model.addAttribute("types", ProductType.values());
        return "newProduct";
    }

    @PostMapping("/product")
    public String saveProduct(@Valid @ModelAttribute("product") Product product, BindingResult bindingResult, Model model){
        if(bindingResult.hasErrors()){
            model.addAttribute("types", ProductType.values());
            return "newProduct";
        }

        productRepository.save(product);
        return "redirect:/";

    }

    @GetMapping("/product/edit/{id}")
    public String editProduct(@PathVariable("id") Long id, Model model){
        Product product = productRepository.findById(id).get();
        model.addAttribute("product", product);
        model.addAttribute("types", ProductType.values());
        return "editProduct";
    }

    @PostMapping("/productEdit/{id}")
    public String saveEditProduct(@Valid @ModelAttribute("product") @PathVariable("id") Long id, Product product, BindingResult bindingResult, Model model){
        if(bindingResult.hasErrors()){
            model.addAttribute("types", ProductType.values());
            return "editProduct";
        }
        productRepository.findById(id).get();
        productRepository.save(product);
        return "redirect:/";

    }

    @GetMapping("/product/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id){
        productRepository.deleteById(id);
        return "redirect:/";
    }

}
