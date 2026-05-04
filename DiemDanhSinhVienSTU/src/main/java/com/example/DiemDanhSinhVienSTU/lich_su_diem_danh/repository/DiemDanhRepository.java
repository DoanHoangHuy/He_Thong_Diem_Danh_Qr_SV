package com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.repository;

import com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.entity.DiemDanh;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
@Repository
public interface DiemDanhRepository extends JpaRepository<DiemDanh, Integer> {

    boolean existsByMssvAndNgayDiemDanhAndCaHoc(String mssv, LocalDate ngayDiemDanh, String caHoc);
}
