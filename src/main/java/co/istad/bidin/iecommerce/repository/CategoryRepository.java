package co.istad.bidin.iecommerce.repository;

import co.istad.bidin.iecommerce.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category , Integer> {
}
