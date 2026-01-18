package com.reactapp.config;

import com.reactapp.model.Product;
import com.reactapp.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(ProductRepository repository) {
        return args -> {
            // Only add data if database is empty
            if (repository.count() == 0) {
                repository.save(new Product("Basmati Rice (1kg)", 150.00, "https://images.unsplash.com/photo-1586201375761-83865001e31c?w=200"));
                repository.save(new Product("Indian Spice Set", 299.00, "https://images.unsplash.com/photo-1596040033229-a0b51dcb5f50?w=200"));
                repository.save(new Product("Masala Chai Tea", 89.00, "https://images.unsplash.com/photo-1597318130806-5f868a5de475?w=200"));
                repository.save(new Product("Turmeric Powder", 120.00, "https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=200"));
                repository.save(new Product("Papad (200g)", 45.00, "https://images.unsplash.com/photo-1601050690597-df0568f70950?w=200"));
                repository.save(new Product("Pure Desi Ghee", 550.00, "https://images.unsplash.com/photo-1624353365286-3f8d62daad51?w=200"));
                repository.save(new Product("Chana Masala Mix", 65.00, "https://images.unsplash.com/photo-1585937421612-70a008356fbe?w=200"));
                repository.save(new Product("Mango Pickle", 180.00, "https://images.unsplash.com/photo-1626200339940-40f9145ebcb8?w=200"));
                repository.save(new Product("Atta Flour (5kg)", 220.00, "https://images.unsplash.com/photo-1623428454614-abaf00244e52?w=200"));
                repository.save(new Product("Cardamom Pods", 350.00, "https://images.unsplash.com/photo-1594631252845-29fc4cc8cde9?w=200"));
                
                System.out.println(" Sample Indian products loaded successfully!");
            }
        };
    }
}