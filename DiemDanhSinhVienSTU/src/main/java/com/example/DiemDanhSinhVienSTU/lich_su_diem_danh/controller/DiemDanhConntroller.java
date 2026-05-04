package com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.controller;

import com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.service.DiemDanhService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class DiemDanhConntroller {
    @Autowired
    private DiemDanhService diemDanhService;

    @GetMapping("/")
    public String TrangChu(){
        return "index";
    }

    static class DiemDanhRequest{
        public String maQr;
        public String caHoc;
    }

    @PostMapping("/api/quet-ma")
    @ResponseBody
    public ResponseEntity<String> xuLyQrCode(@RequestBody DiemDanhRequest request){
        try{
            String mssv = diemDanhService.xulyDiemDanh(request.maQr, request.caHoc);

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
}
