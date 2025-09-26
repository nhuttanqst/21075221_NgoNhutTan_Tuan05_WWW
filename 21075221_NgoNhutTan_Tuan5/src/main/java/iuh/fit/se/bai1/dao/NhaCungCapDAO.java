package iuh.fit.se.bai1.dao;

import iuh.fit.se.bai1.models.NhaCungCap;

import java.util.List;

public interface NhaCungCapDAO {
    public List<NhaCungCap> getAllNhaCungCap();
    public NhaCungCap getNCCByMa(String maNCC);
    public NhaCungCap findNCC(String maNCC, String tenNCC, String diaChi, String sdt);
}
