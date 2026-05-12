package com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.repository;

import com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.entity.AttendanceLog;
import com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
@Repository
public interface AttendanceLogRepository extends JpaRepository<AttendanceLog, Integer> {
    @Query(value = "SELECT * " +
            "FROM attendance_logs " +
            "WHERE session_id = :sessionId " +
            "ORDER BY scanned_at ASC", nativeQuery = true)
    List<AttendanceLog> findBySession(@Param("sessionId") int sessionId);

    boolean existsBySessionAndStudentId(Session session, String studentId);

    List<AttendanceLog> findByScannedAtBetweenOrderByScannedAtDesc(LocalDateTime start, LocalDateTime end);
}
