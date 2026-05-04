package com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "diem_danh")
public class DiemDanh {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    private String mssv;
    private LocalDate ngayDiemDanh;
    private String caHoc;
    private LocalDateTime thoiGianQuet;

    public DiemDanh() {
    }

    public DiemDanh( String mssv, LocalDate ngayDiemDanh, String caHoc, LocalDateTime thoiGianQuet) {
        this.mssv = mssv;
        this.ngayDiemDanh = ngayDiemDanh;
        this.caHoc = caHoc;
        this.thoiGianQuet = thoiGianQuet;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMssv() {
        return mssv;
    }

    public void setMssv(String mssv) {
        this.mssv = mssv;
    }

    public LocalDate getNgayDiemDanh() {
        return ngayDiemDanh;
    }

    public void setNgayDiemDanh(LocalDate ngayDiemDanh) {
        this.ngayDiemDanh = ngayDiemDanh;
    }

    public String getCaHoc() {
        return caHoc;
    }

    public void setCaHoc(String caHoc) {
        this.caHoc = caHoc;
    }

    public LocalDateTime getThoiGianQuet() {
        return thoiGianQuet;
    }

    public void setThoiGianQuet(LocalDateTime thoiGianQuet) {
        this.thoiGianQuet = thoiGianQuet;
    }
}
