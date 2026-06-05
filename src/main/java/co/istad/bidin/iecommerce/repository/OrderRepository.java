package co.istad.bidin.iecommerce.repository;

import co.istad.bidin.iecommerce.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}
