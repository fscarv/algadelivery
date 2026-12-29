package com.algaworks.algadelivery.delivery.trancking.domain.repository;

import com.algaworks.algadelivery.delivery.trancking.domain.model.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DeliveryRepository extends JpaRepository<Delivery, UUID> {
}
