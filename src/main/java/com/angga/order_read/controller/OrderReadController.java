package com.angga.order_read.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.angga.order_read.config.AuthConfig;
import com.angga.order_read.entity.OrderView;
import com.angga.order_read.repository.OrderViewRepository;

import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/order-read")
@Slf4j
public class OrderReadController {

  @Autowired
  private OrderViewRepository orderViewRepository;

  @GetMapping
  public List<OrderView> getAll(@RequestAttribute(AuthConfig.CLAIMS_ATTRIBUTE) Claims claims) {
    String role = claims.get("role", String.class);
    log.info("Mengambil semua order-read, role={}", role);
    if ("admin".equalsIgnoreCase(role)) {
      return orderViewRepository.findAllByOrderByIdAsc();
    }
    return orderViewRepository.findByEmail(claims.get("email", String.class));
  }

  @GetMapping("/{id}")
  public ResponseEntity<OrderView> getById(@PathVariable("id") Long id,
      @RequestAttribute(AuthConfig.CLAIMS_ATTRIBUTE) Claims claims) {
    log.info("Mengambil order-read dengan ID: {}", id);
    if ("admin".equalsIgnoreCase(claims.get("role", String.class))) {
      return orderViewRepository.findById(id)
          .map(ResponseEntity::ok)
          .orElseGet(() -> ResponseEntity.notFound().build());
    }
    return orderViewRepository.findByIdAndEmail(id, claims.get("email", String.class))
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }
}
