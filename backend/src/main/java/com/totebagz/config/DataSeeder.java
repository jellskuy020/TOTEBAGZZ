package com.totebagz.config;

import com.totebagz.model.Product;
import com.totebagz.model.User;
import com.totebagz.repo.ProductRepository;
import com.totebagz.repo.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Locale;

@Configuration
public class DataSeeder {
    @Bean CommandLineRunner seed(ProductRepository products,UserRepository users,PasswordEncoder encoder,
                                 @Value("${seed.admin.email:admin@totebagz.local}") String adminEmail,
                                 @Value("${seed.admin.password:Admin12345!}") String adminPassword,
                                 @Value("${seed.customer.email:customer@totebagz.local}") String customerEmail,
                                 @Value("${seed.customer.password:Customer12345!}") String customerPassword){
        return args -> {
            if(products.count()==0){
                products.save(new Product("Everyday Canvas Tote","Totebag kanvas untuk aktivitas harian.",69000L,40,"Canvas","https://images.unsplash.com/photo-159087682?auto=format&fit=crop&w=600&q=80"));
                products.save(new Product("Sunday Market Bag","Tote ringan untuk jalan santai dan belanja.",79000L,30,"Daily","https://images.unsplash.com/photo-1544816155-12df9643f363?auto=format&fit=crop&w=600&q=80"));
                products.save(new Product("Minimalist Daily Tote","Desain minimalis dengan ruang penyimpanan luas.",85000L,25,"Minimalist","https://images.unsplash.com/photo-1591561954557-26941169b49e?auto=format&fit=crop&w=600&q=80"));
                products.save(new Product("The Workday Tote","Tote premium untuk kebutuhan kerja dan kuliah.",99000L,20,"Premium","https://images.unsplash.com/photo-1553062407-98eeb64c6a62?auto=format&fit=crop&w=600&q=80"));
            }
            seedUser(users,encoder,"TOTEBAGZ Admin",adminEmail,adminPassword,"ADMIN");
            seedUser(users,encoder,"Demo Customer",customerEmail,customerPassword,"CUSTOMER");
        };
    }

    private void seedUser(UserRepository users,PasswordEncoder encoder,String name,String email,String password,String role){
        String normalizedEmail=email.trim().toLowerCase(Locale.ROOT);
        if(normalizedEmail.isBlank()||password.length()<8)
            throw new IllegalStateException("Seed account email and password (at least 8 characters) must be configured.");
        if(users.findByEmail(normalizedEmail).isEmpty())
            users.save(new User(name,normalizedEmail,encoder.encode(password),role));
    }
}
