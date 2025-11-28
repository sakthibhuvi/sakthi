package Sakthibhu.Fashions.Productseed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import Sakthibhu.Fashions.Entity.ProductEntity;
import Sakthibhu.Fashions.ProductRepository.ProductRepository;

@Component
public class ProductSeed implements CommandLineRunner {

    @Autowired
    private ProductRepository repo;

    @Override
    public void run(String... args) throws Exception {

        if (repo.count() == 0) {

            List<ProductEntity> products = List.of(

                new ProductEntity(null,
                        "Men Cotton T-Shirt",
                        499.0,
                        "Soft breathable cotton t-shirt for everyday wear.",
                        "Men Clothing",   // CATEGORY
                        4.2,
                        "FashionHub",
                        50,List.of("/products/1.avif")),

                new ProductEntity(null,
                        "Women Party Dress",
                        1999.0,
                        "Elegant red party dress with satin finish.",
                        "Women Clothing",
                        4.7,
                        "GlamStore",
                        20,List.of("/products/2.webp")),

                new ProductEntity(null,
                        "Samsung Galaxy M34",
                        14999.0,
                        "5G smartphone with 6000mAh battery and AMOLED display.",
                        "Electronics",
                        4.5,
                        "Samsung",
                        15,List.of("/products/3.webp")),

                new ProductEntity(null,
                        "Boat Rockerz 255 Pro+",
                        1599.0,
                        "Bluetooth neckband with fast charging and deep bass.",
                        "Electronics",
                        4.3,
                        "Boat",
                        30,List.of("/products/4.webp")),

                new ProductEntity(null,
                        "Football Size 5",
                        799.0,
                        "Durable synthetic leather football for training.",
                        "Sports",
                        4.1,
                        "SportsKing",
                        40,List.of("/products/5.jpg")),

                new ProductEntity(null,
                        "Men Running Shoes",
                        2299.0,
                        "Lightweight running shoes with cushioned sole.",
                        "Footwear",
                        4.4,
                        "RunnerPro",
                        25,List.of("/products/6.avif")),

                new ProductEntity(null,
                        "Kids Remote Car",
                        999.0,
                        "High-speed rechargeable remote control toy car.",
                        "Toys",
                        4.6,
                        "ToyZone",
                        35,List.of("/products/7.jpg")),

                new ProductEntity(null,
                        "Non-Stick Fry Pan",
                        749.0,
                        "Premium non-stick frying pan for daily cooking.",
                        "Home & Kitchen",
                        4.2,
                        "HomeChef",
                        60,List.of("/products/8.webp")),

                new ProductEntity(null,
                        "Women Handbag",
                        1299.0,
                        "Stylish PU leather handbag with spacious compartments.",
                        "Accessories",
                        4.3,
                        "StyleMart",
                        18,List.of("/products/9.png")),

                new ProductEntity(null,
                        "Noise Smartwatch ColorFit",
                        2499.0,
                        "Smartwatch with heart rate monitor and AMOLED display.",
                        "Electronics",
                        4.5,
                        "Noise",
                        22,List.of("/products/10.webp"))

            );

            repo.saveAll(products);
            System.out.println("✔ 10 Products seeded successfully!");
        }
        else {
            System.out.println("already products are there");
        }
    }
}

