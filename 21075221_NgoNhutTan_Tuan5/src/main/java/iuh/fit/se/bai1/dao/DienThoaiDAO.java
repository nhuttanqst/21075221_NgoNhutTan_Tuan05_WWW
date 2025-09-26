package iuh.fit.se.bai1.dao;

import iuh.fit.se.bai1.models.DienThoai;

import java.util.List;

public interface DienThoaiDAO {
    public List<DienThoai> getDSDTByNCC(String maNCC);
    public boolean addDT(DienThoai dienThoai);
    public boolean deleteDT(String maDT);
    public boolean updateDT(DienThoai dienThoai);
    public DienThoai findDT(String maDT);
    public List<DienThoai> getAllDT();
}
