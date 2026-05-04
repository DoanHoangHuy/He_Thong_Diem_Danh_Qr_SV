package com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.service;

import com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.entity.DiemDanh;
import com.example.DiemDanhSinhVienSTU.lich_su_diem_danh.repository.DiemDanhRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class DiemDanhService {
    @Autowired
    private DiemDanhRepository diemDanhRepository;

    private final String TEN_FILE = "Danh sách điểm danh.txt";
    private String caHocDangGhi = "";
    private LocalDate ngayDangGhi = null;

    public String xulyDiemDanh(String maQr, String caHoc){

        String[] phanTach = maQr.split("_");
        if (phanTach.length < 1 || maQr.trim().isEmpty()){
            throw new IllegalArgumentException("Mã Qr không hợp lệ!");
        }
        String mssv = phanTach[0];

        LocalDate homNay = LocalDate.now();
        boolean daDiemDanh = diemDanhRepository.existsByMssvAndNgayDiemDanhAndCaHoc(mssv,homNay,caHoc);
        if (daDiemDanh){
            throw new IllegalArgumentException("Sinh viên " + mssv + " đã điểm danh rồi!");
        }
        LocalDateTime gioDiemDanh = LocalDateTime.now();
        DiemDanh diemDanhMoi = new DiemDanh(mssv, homNay, caHoc, gioDiemDanh);
        diemDanhRepository.save(diemDanhMoi);
        ghiFileText(mssv, caHoc, homNay);

        return mssv;
    }

    private void ghiFileText(String mssv, String caHoc, LocalDate homNay){
        try (FileWriter fw = new FileWriter(TEN_FILE, true)) {

            if (!caHoc.equals(caHocDangGhi) || !homNay.equals(ngayDangGhi)) {
                fw.write("\n===================================\n");
                fw.write("Ngày: " + homNay + " | Ca học: " + caHoc + "\n");
                fw.write("===================================\n");
                caHocDangGhi = caHoc;
                ngayDangGhi = homNay;
            }
            fw.write(mssv + ",\n");

        } catch (IOException e) {
            System.err.println("Lỗi khi ghi ra file text: " + e.getMessage());
        }
    }
}
