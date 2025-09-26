package iuh.fit.se.bai1.models;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "dien_thoai")
public class DienThoai implements Serializable {
    private static final long serialVersionUID = 9017602316365718604L;

    @Id
    @Column(name = "ma_dien_thoai")
    @NotEmpty(message = "Mã điện thoại không được rỗng.")
    private String maDT;

    @Column(name = "ten_dien_thoai")
    @NotEmpty(message = "Tên điện thoại không được rỗng.")
    private String tenDT;

    @Column(name = "nam_sx")
    @NotEmpty(message = "Năm sản xuất không được rỗng.")
    @Pattern(regexp = "^[0-9]{4}$", message = "Năm sản xuất phải là số nguyên có 4 chữ số.")
    private String namSX;

    @Column(name = "thong_tin_cau_hinh")
    @NotEmpty(message = "Cấu hình khồng được rỗng.")
    @Size(max = 255, message = "Thông tin cấu hình không được vượt quá 255 kí tự.")
    private String cauHinh;

    @ManyToOne
    @JoinColumn(name = "ma_ncc")
    @NotNull(message = "Nhà cung cấp không được rỗng.")
    private NhaCungCap nhaCungCap;

    @Column(name = "img")
    @Pattern(regexp = "^(.*\\.(jpg|jpeg|png|JPG|JPEG|PNG))$", message = "Hình ảnh chỉ chấp nhận .jpg, .jpeg, .png")
    private String hinhAnh;

    public DienThoai() {
        super();
    }

    public DienThoai(String maDT, String tenDT, String namSX, String cauHinh, NhaCungCap nhaCungCap, String hinhAnh) {
        super();
        this.maDT = maDT;
        this.tenDT = tenDT;
        this.namSX = namSX;
        this.cauHinh = cauHinh;
        this.nhaCungCap = nhaCungCap;
        this.hinhAnh = hinhAnh;
    }

    public String getMaDT() {
        return maDT;
    }

    public void setMaDT(String maDT) {
        this.maDT = maDT;
    }

    public String getTenDT() {
        return tenDT;
    }

    public void setTenDT(String tenDT) {
        this.tenDT = tenDT;
    }

    public String getNamSX() {
        return namSX;
    }

    public void setNamSX(String namSX) {
        this.namSX = namSX;
    }

    public String getCauHinh() {
        return cauHinh;
    }

    public void setCauHinh(String cauHinh) {
        this.cauHinh = cauHinh;
    }

    public NhaCungCap getNhaCungCap() {
        return nhaCungCap;
    }

    public void setNhaCungCap(NhaCungCap nhaCungCap) {
        this.nhaCungCap = nhaCungCap;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    @Override
    public String toString() {
        return "DienThoai [maDT=" + maDT + ", tenDT=" + tenDT + ", namSX=" + namSX + ", cauHinh=" + cauHinh
                + ", nhaCungCap=" + nhaCungCap + ", hinhAnh=" + hinhAnh + "]";
    }
}
