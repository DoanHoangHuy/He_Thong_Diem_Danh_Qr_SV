package com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.controller;

import com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.entity.AttendanceLog;
import com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.repository.AttendanceLogRepository;
import com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Controller
public class DiemDanhConntroller {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private AttendanceLogRepository attendanceLogRepository;

    @GetMapping("/")
    public String TrangChu() {
        return "index";
    }

    @GetMapping("/sessions")
    public String listSession(Model model){
        model.addAttribute("sessions", attendanceService.getAllSession());
        return "sessions-list";
    }

    @GetMapping("/sessions/{id}")
    public String sessionDetails(@PathVariable Integer id, Model model){
        List<AttendanceLog> logs = attendanceService.getLogBySessionId(id);
        model.addAttribute("logs",logs);
        model.addAttribute("sessionId", id);

        return "session-details";
    }

    static class DiemDanhRequest {
        public String maQr;
        public String caHoc;
    }

    @PostMapping("/api/quet-ma")
    @ResponseBody
    public ResponseEntity<String> xuLyQrCode(@RequestBody DiemDanhRequest request){
        try{
            String mssv = attendanceService.xuLyDiemDanh(request.maQr, request.caHoc);

            return ResponseEntity.ok("Đã điểm danh " + mssv +"!");
        }
        catch (IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
        catch (IllegalStateException e){
            return ResponseEntity.status(409).body(e.getMessage());
        }
        catch (Exception e){
            return ResponseEntity.internalServerError().body("Lỗi hệ thống: " + e.getMessage());
        }
    }

    @GetMapping("/api/xuat-excel/{id}")
    public ResponseEntity<InputStreamResource> downloadExcel(@PathVariable Integer id){
        try {
            ByteArrayInputStream in = attendanceService.xuatExcelTheoCa(id);
            String fileName = "DiemDanh_STU_" + id +"_"+ LocalDateTime.now()+ ".xlsx";

            HttpHeaders headers = new HttpHeaders();
            headers.add("Content-Disposition", "attachment; filename=" + fileName);

            return ResponseEntity.ok()
                    .headers(headers)
                    .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                    .body(new InputStreamResource(in));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }

    }
}
