package Abhishek.Pandey.Product.Manager.service;

import Abhishek.Pandey.Product.Manager.model.Product;
import Abhishek.Pandey.Product.Manager.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class ProductServiceImpl implements ProductService{
    @Override
    public Product editProduct(Product p, Integer id) {
       Product oldProduct = productRepo.findById(id).get();

       oldProduct.setProductName(p.getProductName());
       oldProduct.setDescription(p.getDescription());
       oldProduct.setPrice(p.getPrice());
       oldProduct.setStatus(p.getStatus());

        return null;
    }

    public ProductServiceImpl() {
        super();
    }

//    @Override
//    public int hashCode() {
//        return super.hashCode();
//    }
//
//    @Override
//    public boolean equals(Object obj) {
//        return super.equals(obj);
//    }
//
//    @Override
//    protected Object clone() throws CloneNotSupportedException {
//        return super.clone();
//    }
//
//    @Override
//    public String toString() {
//        return super.toString();
//    }
//
//    @Override
//    protected void finalize() throws Throwable {
//        super.finalize();
//    }


    @Autowired
    private ProductRepository productRepo;
    @Override
    public Product saveProduct(Product product) {
        return productRepo.save(product);
    }

    @Override
    public List<Product> getAllProduct() {
        return productRepo.findAll();
    }

    @Override
    public Product getProductById(Integer id) {
        return productRepo.findById(id).get();
    }

    @Override
    public String deleteProduct(Integer id) {

        Product product = productRepo.findById(id).get();

        if(product != null){
            productRepo.delete(product);
            return "Product delete SucessFully";
        }
        return "somthing wrong on server";

    }

}
