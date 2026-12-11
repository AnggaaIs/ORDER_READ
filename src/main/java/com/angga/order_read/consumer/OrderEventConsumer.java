package com.angga.order_read.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.angga.order_read.config.RabbitMQConfig;
import com.angga.order_read.dto.OrderEvent;
import com.angga.order_read.entity.OrderView;
import com.angga.order_read.repository.OrderViewRepository;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrderEventConsumer {

  @Autowired
  private OrderViewRepository orderViewRepository;

  private final ObjectMapper objectMapper = new ObjectMapper()
      .registerModule(new JavaTimeModule())
      .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
      .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);

  @RabbitListener(queues = RabbitMQConfig.ORDER_READ_QUEUE)
  public void receive(String payload) {
    try {
      OrderEvent event = objectMapper.readValue(payload, OrderEvent.class);
      String type = event.getEventType() == null ? "ORDER_CREATED" : event.getEventType();
      log.info("Event order diterima: {} id={}", type, event.getId());

      switch (type) {
        case "ORDER_CREATED":
          orderViewRepository.save(toView(event));
          break;
        case "ORDER_UPDATED":
          orderViewRepository.save(toView(event));
          break;
        case "ORDER_DELETED":
          orderViewRepository.deleteById(event.getId());
          break;
        default:
          log.warn("eventType tidak dikenal: {}", type);
      }
      log.info("Read model diperbarui: {} id={}", type, event.getId());
    } catch (Exception e) {
      log.error("Gagal memproses event order: {}", e.getMessage());
    }
  }

  private OrderView toView(OrderEvent event) {
    OrderView view = new OrderView();
    view.setId(event.getId());
    view.setProduk_id(event.getProdukId());
    view.setProduk_nama(event.getProdukNama());
    view.setProduk_harga(event.getProdukHarga());
    view.setPelanggan_id(event.getPelangganId());
    view.setPelanggan_nama(event.getPelangganNama());
    view.setPelanggan_alamat(event.getPelangganAlamat());
    view.setEmail(event.getEmail());
    view.setTgl_trans(event.getTglTrans());
    view.setJumlah(event.getJumlah());
    view.setTotal(event.getTotal());
    return view;
  }
}
