package com.angga.order_read.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.angga.order_read.entity.OrderView;

@Repository
public interface OrderViewRepository extends JpaRepository<OrderView, Long> {

  /**
   * order_view adalah snapshot saat order dibuat. Hanya boleh ditulis saat itu juga,
   * tidak pernah diubah oleh perubahan produk atau pelanggan.
   *
   * - harga produk saat pembelian tidak boleh berubah karena harga katalog berubah
   * - alamat tujuan saat order dibuat tidak boleh berubah karena pelanggan pindah
   * - produk yang dihapus dari katalog tidak menghapus riwayat transaksinya
   */
  List<OrderView> findByEmail(String email);

  Optional<OrderView> findByIdAndEmail(Long id, String email);
}