package com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "attendance_logs", uniqueConstraints = {
@UniqueConstraint(columnNames = {"session_id", "student_id"})
        })
public class AttendanceLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id", nullable = false)
    private Session session;

    @Column(name = "student_id")
    private String studentId;

    @Column(name = "scanned_at")
    private LocalDateTime scannedAt;

    public AttendanceLog() {
    }

    public AttendanceLog(Session session, String studentId, LocalDateTime scannedAt) {
        this.session = session;
        this.studentId = studentId;
        this.scannedAt = scannedAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Session getSession() {
        return session;
    }

    public void setSession(Session session) {
        this.session = session;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public LocalDateTime getScannedAt() {
        return scannedAt;
    }

    public void setScannedAt(LocalDateTime scannedAt) {
        this.scannedAt = scannedAt;
    }
}
