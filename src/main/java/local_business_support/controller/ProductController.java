package local_business_support.controller;

import local_business_support.model.Product;
import local_business_support.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;

@Controller
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/")
    public String viewDashboard(Model model) {
        List<Product> products = productRepository.findAll();

        // Calculate Live Metrics
        int totalProducts = products.size();
        double totalCost = 0;
        double totalRevenue = 0;

        for (Product p : products) {
            // Check for potential null values safely
            int quantity = p.getStockQuantity() != null ? p.getStockQuantity() : 0;
            double purchase = p.getPurchasePrice() != null ? p.getPurchasePrice() : 0.0;
            double selling = p.getSellingPrice() != null ? p.getSellingPrice() : 0.0;

            totalCost += (purchase * quantity);
            totalRevenue += (selling * quantity);
        }

        // Pass metrics data to Thymeleaf template
        model.addAttribute("products", products);
        model.addAttribute("product", new Product());
        model.addAttribute("totalProducts", totalProducts);
        model.addAttribute("totalCost", totalCost);
        model.addAttribute("totalRevenue", totalRevenue);

        return "dashboard";
    }

    @PostMapping("/products")
    public String addProduct(@ModelAttribute("product") Product product) {
        productRepository.save(product);
        return "redirect:/";
    }

    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        productRepository.deleteById(id);
        return "redirect:/";
    }
}