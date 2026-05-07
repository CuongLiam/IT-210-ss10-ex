package com.example.model;

import com.example.validator.ReturnDateValidator;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@ReturnDateValidator
public class BorrowRequest {

    @NotBlank(message = "Họ tên không được để trống")
    private String studentName;

    @NotBlank(message = "Mã sinh viên không được để trống")
    @Pattern(
            regexp = "^[A-Z]{2}\\d+$",
            message = "Mã sinh viên phải bắt đầu bằng 2 chữ cái in hoa và theo sau là số"
    )
    private String studentCode;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 1, message = "Số lượng phải lớn hơn 0")
    private Integer quantity;

    @NotNull(message = "Ngày nhận không được để trống")
    @Future(message = "Ngày nhận phải là ngày tương lai")
    private LocalDate borrowDate;

    @NotNull(message = "Ngày trả không được để trống")
    private LocalDate returnDate;

    @NotBlank(message = "Lý do không được để trống")
    private String reason;

    private String equipmentId;

    public BorrowRequest() {
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(String equipmentId) {
        this.equipmentId = equipmentId;
    }
}