package co.rean.service;

import co.rean.model.Product;
import co.rean.util.SlugUtil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private List<Product> products;

    public ProductService() {

        products = new ArrayList<>();
        products.add(Product.builder()
                .id(1)
                .name("Dell Desktop")
                .slug(SlugUtil.toSlug("Dell Desktop"))
                .inStock(true)
                .price(1500.00)
                .build());
        products.add(Product.builder()
                .id(2)
                .name("ASUS Desktop")
                .slug(SlugUtil.toSlug("ASUS Desktop"))
                .inStock(true)
                .price(1800.00)
                .build());
        products.add(Product.builder()
                .id(3)
                .name("Mac Book M1 Pro")
                .slug(SlugUtil.toSlug("Mac Book M1 Pro"))
                .inStock(true)
                .price(3500.00)
                .build());
        products.add(Product.builder()
                .id(4)
                .name("Speaker JBL")
                .slug(SlugUtil.toSlug("Speaker JBL"))
                .inStock(true)
                .price(100.00)
                .build());
    }

    public List<Product> loadProducts() {
        return products;
    }

    public Product addProduct(Product product) {
        if (product != null) {
            product.setSlug(SlugUtil.toSlug(product.getName()));
            products.add(product);
            return product;
        }
        throw new RuntimeException("Product cannot be added");
    }

    public Product updateProduct(Integer id, Product newProduct) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .peek(product -> {
                    product.setName(newProduct.getName());
                    product.setSlug(SlugUtil.toSlug(product.getName()));
                    product.setPrice(newProduct.getPrice());
                    product.setInStock(newProduct.getInStock());
                })
                .findFirst()
                .orElseThrow();
    }

    public Product deleteProduct(Integer id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .map(product -> {
                    products.remove(product);
                    return product;
                })
                .orElseThrow(() -> new RuntimeException("Product with id " + id + " not found"));
    }

    public Product loadProductById(Integer id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product is not found!"));
    }

    public List<Product> searchProducts(String name, Boolean status) {
        return products.stream()
                .filter(product ->
                        product.getName().toLowerCase().contains((name.toLowerCase())) && product.getInStock().equals(status)).toList();
    }
}
