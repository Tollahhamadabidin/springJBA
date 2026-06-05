package co.istad.bidin.iecommerce.repository;

import co.istad.bidin.iecommerce.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
