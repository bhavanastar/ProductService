package com.example.psfeb2026.services;

import com.example.psfeb2026.dtos.FakeStoreProductDTO;
import com.example.psfeb2026.exceptions.ProductNotFoundException;
import com.example.psfeb2026.models.Category;
import com.example.psfeb2026.models.Product;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service("fakeStoreProductService")
@Primary
public class FakeStoreProductSevice implements ProductService {

    private RestTemplate restTemplate;

    public FakeStoreProductSevice(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public List<Product> getAllProducts() {
        ResponseEntity<FakeStoreProductDTO[]> responseEntity =
                restTemplate.getForEntity("https://fakestoreapi.com/products",
                        FakeStoreProductDTO[].class);

        List<Product> products = new ArrayList<>();

        for(FakeStoreProductDTO fakeStoreProductDTO : responseEntity.getBody()) {
            products.add(convertFakeStoreProductToProduct(fakeStoreProductDTO));
        }
        return products;
    }

    @Override
    public Product getSingleProduct(Long productId) throws ProductNotFoundException {

        ResponseEntity<FakeStoreProductDTO> responseEntity =
            restTemplate.getForEntity(
                    "https://fakestoreapi.com/products/" + productId,
                    FakeStoreProductDTO.class);

        FakeStoreProductDTO fakeStoreProductDTO = responseEntity.getBody();
        if(fakeStoreProductDTO == null) {
            throw new ProductNotFoundException(productId);
        }

        Product product = convertFakeStoreProductToProduct(fakeStoreProductDTO);
        return product;
    }

    @Override
    public Product createProduct(Product product) {
        return null;
    }

    @Override
    public Product updateProduct(Long productId, Product product) {
        return null;
    }

    private Product convertFakeStoreProductToProduct(FakeStoreProductDTO fakeStoreProductDTO) {
        //if(fakeStoreProductDTO == null) return null;
        Product product = new Product();
        product.setTitle(fakeStoreProductDTO.getTitle());
        product.setDescription(fakeStoreProductDTO.getDescription());
        product.setPrice(fakeStoreProductDTO.getPrice());
        Category category = new Category();
        category.setName(fakeStoreProductDTO.getCategory());
        product.setCategory(category);
        product.setId(fakeStoreProductDTO.getId());
        product.setImageUrl(fakeStoreProductDTO.getImage());
        return product;
    }
}
