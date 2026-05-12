package com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.repository;

import com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SessionRepository extends JpaRepository<Session, Integer> {

    Optional<Session> findByNameAndStatus(String name, Integer status);
    List<Session> findAllByOrderByCreatedAtDesc();
}
