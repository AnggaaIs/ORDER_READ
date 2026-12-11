package com.angga.order_read.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.angga.order_read.entity.OrderView;

@Repository
public interface OrderViewRepository extends JpaRepository<OrderView, Long> {

  List<OrderView> findByEmail(String email);

  List<OrderView> findAllByOrderByIdAsc();

  Optional<OrderView> findByIdAndEmail(Long id, String email);
}
