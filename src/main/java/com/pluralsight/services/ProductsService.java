package com.pluralsight.services;

import com.pluralsight.models.Product;
import com.pluralsight.repositories.ProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductsService {
    ProductsRepository repository;

    @Autowired
    public ProductsService(ProductsRepository repository){
        this.repository = repository;
    }

    public List<Product> findAllProducts()
    {

        return repository.findAll();
    }

    public Product findProductsById(int id)
    {

        return repository.findById(id).get();
    }

    public Product addProduct(Product product)
    {

        return repository.save(product);
    }

    public Product updateProduct(int id, Product product)
    {
        Product newProduct = repository.findById(id).get();

        newProduct.setProductName(product.getProductName());
        newProduct.setUnitPrice(product.getUnitPrice());

        return repository.save(newProduct);
    }

    public void deleteProduct(int id)
    {
        repository.deleteById(id);
    }

}
