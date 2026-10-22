package com.angga.order_read.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_view")
public class OrderView {

  @Id
  private Long id;
  private Long produk_id;
  private String produk_nama;
  private Double produk_harga;
  private Long pelanggan_id;
  private String pelanggan_nama;
  private String pelanggan_alamat;
  private String email;
  private LocalDate tgl_trans;
  private Integer jumlah;
  private Double total;

  public OrderView() {
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Long getProduk_id() {
    return produk_id;
  }

  public void setProduk_id(Long produk_id) {
    this.produk_id = produk_id;
  }

  public String getProduk_nama() {
    return produk_nama;
  }

  public void setProduk_nama(String produk_nama) {
    this.produk_nama = produk_nama;
  }

  public Double getProduk_harga() {
    return produk_harga;
  }

  public void setProduk_harga(Double produk_harga) {
    this.produk_harga = produk_harga;
  }

  public Long getPelanggan_id() {
    return pelanggan_id;
  }

  public void setPelanggan_id(Long pelanggan_id) {
    this.pelanggan_id = pelanggan_id;
  }

  public String getPelanggan_nama() {
    return pelanggan_nama;
  }

  public void setPelanggan_nama(String pelanggan_nama) {
    this.pelanggan_nama = pelanggan_nama;
  }

  public String getPelanggan_alamat() {
    return pelanggan_alamat;
  }

  public void setPelanggan_alamat(String pelanggan_alamat) {
    this.pelanggan_alamat = pelanggan_alamat;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public LocalDate getTgl_trans() {
    return tgl_trans;
  }

  public void setTgl_trans(LocalDate tgl_trans) {
    this.tgl_trans = tgl_trans;
  }

  public Integer getJumlah() {
    return jumlah;
  }

  public void setJumlah(Integer jumlah) {
    this.jumlah = jumlah;
  }

  public Double getTotal() {
    return total;
  }

  public void setTotal(Double total) {
    this.total = total;
  }
}
