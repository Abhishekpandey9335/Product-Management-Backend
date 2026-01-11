package Abhishek.Pandey.Product.Manager.service;
import java.util.*;
import Abhishek.Pandey.Product.Manager.model.Product;

public interface ProductService {
    public Product saveProduct(Product product);
    public List<Product>getAllProduct();
    public Product getProductById(Integer id);
    public String deleteProduct(Integer Id);
    public Product editProduct(Product product , Integer id);




    }

