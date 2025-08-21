package co.rean.controller;

import co.rean.model.Product;
import co.rean.service.ProductService;
import co.rean.service.ProductServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<Product> getProducts() {
        return productService.loadProducts();
    }


    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public void createNewProduct(@RequestBody Product product) {
        productService.createNewProduct(product);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/{id}")
    public void updateProduct(@PathVariable Integer id,@PathVariable Product newProduct) {
        productService.updateProductById(id,newProduct);

    }
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Integer id) {
        productService.deleteProductById(id);
    }
    @GetMapping("/{id}/{slug}")
    public Product getProductById(@PathVariable Integer id, @PathVariable String slug) {
        System.out.println("Product ID: " + id);
        System.out.println("Product ID: " + slug);
        return productService.loadProductById(id);
    }




    @PatchMapping
    public String updateProductPartially() {
        return "Update product partially";
    }


    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam(required = false, defaultValue = "") String name,
                                        @RequestParam(required = false, defaultValue = "true") Boolean status) {
        System.out.println("Name : " + name);
        System.out.println("Status : " + status);
        return null;
    }
}
