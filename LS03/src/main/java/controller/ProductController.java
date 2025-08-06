package controller;

import entity.Product;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")
public class ProductController {

    private List<Product> products;

    @PostConstruct
    public void init() {
        products = new ArrayList<>();
        products.add(new Product(1, "iPhone 15 Pro Max", 33990000.0, "Điện thoại cao cấp của Apple, hiệu năng mạnh mẽ", "iphone15.jpg"));
        products.add(new Product(2, "Samsung Galaxy S24 Ultra", 30990000.0, "Flagship Android mạnh nhất 2025", "s24ultra.jpg"));
        products.add(new Product(3, "MacBook Pro M3", 48990000.0, "Laptop M3 chip mới nhất của Apple", "macbookm3.jpg"));
        products.add(new Product(4, "AirPods Pro 2", 5490000.0, "Tai nghe chống ồn chủ động, âm thanh sống động", "airpodspro2.jpg"));
        products.add(new Product(5, "iPad Pro M4", 37990000.0, "Máy tính bảng mạnh mẽ với chip M4", "ipadpro.jpg"));
        products.add(new Product(6, "Apple Watch Series 9", 11990000.0, "Đồng hồ thông minh theo dõi sức khỏe", "watchseries9.jpg"));
        products.add(new Product(7, "Dell XPS 15", 42900000.0, "Laptop cao cấp dành cho công việc sáng tạo", "dellxps.jpg"));
        products.add(new Product(8, "Loa JBL Charge 5", 3390000.0, "Loa di động chống nước, pin 20h", "jblcharge5.jpg"));
        products.add(new Product(9, "Canon EOS R6", 51900000.0, "Máy ảnh mirrorless full-frame cao cấp", "canoneosr6.jpg"));
        products.add(new Product(10, "Kindle Paperwhite", 3590000.0, "Máy đọc sách chống nước, màn hình e-ink", "kindle.jpg"));
    }

    @GetMapping("/")
    public String showProductList(Model model) {
        model.addAttribute("productList", products);
        return "listProduct";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        return "addProduct";
    }

    @PostMapping("/add")
    public String addProduct(@ModelAttribute("product") Product product) {
        product.setId(products.size() + 1);
        products.add(product);
        return "redirect:/";
    }
}
