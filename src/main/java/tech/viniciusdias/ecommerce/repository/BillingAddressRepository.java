package tech.viniciusdias.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tech.viniciusdias.ecommerce.entity.BillingAddressEntity;

@Repository
public interface BillingAddressRepository extends JpaRepository<BillingAddressEntity, Long> {
}
