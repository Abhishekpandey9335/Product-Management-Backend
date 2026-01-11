package Abhishek.Pandey.Product.Manager.repository;

import Abhishek.Pandey.Product.Manager.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
}
