package co.rean.controller;

import co.rean.model.Product;
import co.rean.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

//    @RequestMapping(method = RequestMethod.GET, value = "/products")


    private final ProductService productService;

    @GetMapping
    public List<Product> getProducts() {
        return productService.loadProducts();
    }


    @PostMapping
    public Product createNewProduct() {
        Product newProduct = Product.builder()
                .id(5)
                .name("Microphone")
                .price(200.0)
                .inStock(true)
                .build();
        return productService.addProduct(newProduct);
    }


    @PutMapping
    public Product updateProduct() {
        Product newProduct = Product.builder()
                .id(4)
                .name("Mouse")
                .price(200.0)
                .inStock(false)
                .build();
        return productService.updateProduct(4, newProduct);
    }

    @PatchMapping
    public String updateProductPartially() {
        return "Update product partially";
    }

    @DeleteMapping
    public Product deleteProduct() {
        return productService.deleteProduct(1);
    }

    @GetMapping("/{id}/{slug}")
    public Product getProductById(@PathVariable Integer id, @PathVariable String slug) {
        System.out.println("Product ID: " + id);
        System.out.println("Product ID: " + slug);
        return productService.loadProductById(id);
    }

    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam(required = false, defaultValue = "") String name,
                                        @RequestParam(required = false, defaultValue = "true") Boolean status) {
        System.out.println("Name : " + name);
        System.out.println("Status : " + status);
        return productService.searchProducts(name,status);
    }
}
