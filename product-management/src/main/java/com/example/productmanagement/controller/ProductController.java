package com.example.productmanagement.controller;

import com.example.productmanagement.entity.Product;
import com.example.productmanagement.repository.ProductRepository;
import com.example.productmanagement.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {
    
    private final ProductService productService;
    private final ProductRepository productRepository;
    
    @Autowired
    public ProductController(ProductService productService , ProductRepository productRepository) {
        this.productService = productService;
        this.productRepository = productRepository;
    }
    
    
// @GetMapping 
// public String listProducts(
//         @RequestParam(required = false) String sortBy,
//         @RequestParam(defaultValue = "asc") String sortDir, 
//         Model model) {

//     List<Product> products;
    
   
//     if (sortBy != null) {
        
//         Sort sort = sortDir.equalsIgnoreCase("asc") 
//                     ? Sort.by(sortBy).ascending()
//                     : Sort.by(sortBy).descending();
        
       
//         products = productService.findAll(sort);
//     } else {
       
//         products = productService.getAllProducts(); 
//     }

   
//     model.addAttribute("products", products);
//     model.addAttribute("sortBy", sortBy);
//     model.addAttribute("sortDir", sortDir);

    
//     return "product-list";
// }
    
    // Show form for new product
    @GetMapping("/new")
    public String showNewForm(Model model) {
        Product product = new Product();
        model.addAttribute("product", product);
        return "product-form";
    }
    
    // Show form for editing product
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return productService.getProductById(id)
                .map(product -> {
                    model.addAttribute("product", product);
                    return "product-form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Product not found");
                    return "redirect:/products";
                });
    }
    
    // Save product (create or update)
    @PostMapping("/save")
    public String saveProduct(
      @Valid @ModelAttribute("product") Product product,
      BindingResult result,
      Model model,
      RedirectAttributes redirectAttributes) {
    
    if (result.hasErrors()) {
        return "product-form";
    }
    
    try {
        productService.saveProduct(product);
        redirectAttributes.addFlashAttribute("message", "Product saved successfully!");
    } catch (Exception e) {
        redirectAttributes.addFlashAttribute("error", "Error: " + e.getMessage());
    }
    
    return "redirect:/products";
 }
    
    // Delete product
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            productService.deleteProduct(id);
            redirectAttributes.addFlashAttribute("message", "Product deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting product: " + e.getMessage());
        }
        return "redirect:/products";
    }
    
    // Search products
    @GetMapping("/search")
    public String searchProducts(@RequestParam("keyword") String keyword, Model model) {
        List<Product> products = productService.searchProducts(keyword);
        model.addAttribute("products", products);
        model.addAttribute("keyword", keyword);
        return "product-list";
    }

   @GetMapping
  public String advancedSearch(
        @RequestParam(required = false) String name,
        @RequestParam(required = false) String category,
        @RequestParam(required = false) BigDecimal minPrice,
        @RequestParam(required = false) BigDecimal maxPrice,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(required = false) String sortBy,   
        @RequestParam(defaultValue = "asc") String sortDir, 
        Model model) {

    Sort sort = Sort.unsorted();
    if (sortBy != null && !sortBy.isEmpty()) {
        sort = sortDir.equalsIgnoreCase("asc") 
               ? Sort.by(sortBy).ascending()
               : Sort.by(sortBy).descending();
    }
    
    Pageable pageable = PageRequest.of(page, size, sort); 

    Page<Product> productPage = productService.searchProducts(name, category, minPrice, maxPrice, pageable);

    List<String> categories = productService.findAllCategories();
    model.addAttribute("categories", categories);
    model.addAttribute("selectedCategory", category);

    model.addAttribute("products", productPage.getContent()); 
    
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", productPage.getTotalPages());
    model.addAttribute("totalItems", productPage.getTotalElements());
    

    
    model.addAttribute("name", name);
    model.addAttribute("minPrice", minPrice);
    model.addAttribute("maxPrice", maxPrice);
    
    model.addAttribute("sortBy", sortBy);
    model.addAttribute("sortDir", sortDir);

    return "product-list";
}
}
