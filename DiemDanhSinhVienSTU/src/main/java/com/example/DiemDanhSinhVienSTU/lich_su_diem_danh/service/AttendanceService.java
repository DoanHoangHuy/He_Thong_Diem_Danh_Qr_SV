package com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.service;

import com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.entity.AttendanceLog;
import com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.entity.Session;
import com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.repository.AttendanceLogRepository;
import com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.repository.SessionRepository;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class AttendanceService {
    private final SessionRepository sessionRepository;
    private final AttendanceLogRepository logRepository;

    public AttendanceService(SessionRepository sessionRepository, AttendanceLogRepository logRepository) {
        this.sessionRepository = sessionRepository;
        this.logRepository = logRepository;
    }

    public List<Session> getAllSession(){
        return sessionRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<AttendanceLog> getLogBySessionId(Integer sessionnId){
        return logRepository.findBySession(sessionnId);
    }

    public String xuLyDiemDanh(String maQr, String caHocName){
        String[] phantach = maQr.split("_");
        if(phantach.length <1 || maQr.trim().isEmpty()){
            throw new IllegalArgumentException("Mã Qr không hợp lệ");
        }
        String mssv = phantach[0];

        Session session = sessionRepository.findByNameAndStatus(caHocName,1).orElseGet(()->{
            Session newSession = new Session();
            newSession.setName(caHocName);
            newSession.setCreatedAt(LocalDateTime.now());
            newSession.setStatus(1);
            return sessionRepository.save(newSession);
        });
        boolean daDiemDanh = logRepository.existsBySessionAndStudentId(session, mssv);
        if (daDiemDanh){
            throw new IllegalStateException("Sinh viên " + mssv + " đã được điểm danh rồi!");
        }
        AttendanceLog log = new AttendanceLog();
        log.setSession(session);
        log.setStudentId(mssv);
        log.setScannedAt(LocalDateTime.now());
        logRepository.save(log);

        return mssv;
    }

    public ByteArrayInputStream xuatExcelTheoCa(Integer sessionId) throws IOException {
        Session session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ca học"));

        List<AttendanceLog> logs = logRepository.findBySession(sessionId);

        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Điểm danh");

            Row header = sheet.createRow(0);
            String[] columns = {"STT", "MSSV", "Giờ Quét"};
            for (int i = 0; i < columns.length; i++) {
                Cell cell = header.createCell(i);
                cell.setCellValue(columns[i]);
            }

            int rowIdx = 1;
            for (AttendanceLog log : logs) {
                Row row = sheet.createRow(rowIdx);
                row.createCell(0).setCellValue(rowIdx);
                row.createCell(1).setCellValue(log.getStudentId());
                row.createCell(2).setCellValue(log.getScannedAt().toLocalTime().toString());
                rowIdx++;
            }

            workbook.write(out);
            return new ByteArrayInputStream(out.toByteArray());
        }
    }
}
