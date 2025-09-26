package iuh.fit.se.bai1.daoImpl;

import java.util.List;

import iuh.fit.se.bai1.dao.NhaCungCapDAO;
import iuh.fit.se.bai1.models.NhaCungCap;
import jakarta.persistence.EntityManager;

public class NhaCungCapDAOImpl implements NhaCungCapDAO {
    private EntityManager en;

    public NhaCungCapDAOImpl(EntityManager en) {
        this.en = en;
    }

    @Override
    public List<NhaCungCap> getAllNhaCungCap() {
        return en.createQuery("FROM NhaCungCap", NhaCungCap.class).getResultList();
    }

    @Override
    public NhaCungCap getNCCByMa(String maNCC) {
        try {
            return en.find(NhaCungCap.class, maNCC);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public NhaCungCap findNCC(String maNCC, String tenNCC, String diaChi, String sdt) {
        try {
            String jpql = "SELECT ncc FROM NhaCungCap ncc WHERE ncc.maNCC LIKE :maNCC OR"
                    + "ncc.tenNCC LIKE :tenNCC OR"
                    + "ncc.diaChi LIKE :diaChi OR"
                    + "ncc.sdt LIKE :sdt";
            return en.createQuery(jpql, NhaCungCap.class).setParameter("maNCC", "%" + maNCC + "%")
                    .setParameter("tenNCC", "%" + tenNCC + "%")
                    .setParameter("diaChi", "%" + diaChi + "%")
                    .setParameter("sdt", "%" + sdt + "%")
                    .getSingleResult();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}

