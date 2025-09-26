package iuh.fit.se.bai1.daoImpl;

import java.util.List;

import iuh.fit.se.bai1.dao.DienThoaiDAO;
import iuh.fit.se.bai1.models.DienThoai;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.transaction.TransactionalException;

public class DienThoaiDAOImpl implements DienThoaiDAO {
    private EntityManager en;

    public DienThoaiDAOImpl(EntityManager en) {
        this.en = en;
    }

    @Override
    public List<DienThoai> getDSDTByNCC(String maNCC) {
        String jpql = "SELECT dt FROM DienThoai dt WHERE dt.nhaCungCap.maNCC = :maNCC";
        return en.createQuery(jpql, DienThoai.class)
                .setParameter("maNCC", maNCC)
                .getResultList();
    }

    @Override
    public boolean addDT(DienThoai dienThoai) {
        EntityTransaction trans = null;
        try {
            trans = en.getTransaction();
            trans.begin();
            en.persist(dienThoai);
            trans.commit();
            return true;
        } catch (TransactionalException e) {
            if(trans!=null || trans.isActive()) {
                trans.rollback();
            }
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteDT(String maDT) {
        EntityTransaction trans = null;
        try {
            trans = en.getTransaction();
            trans.begin();
            DienThoai dt = en.find(DienThoai.class, maDT);
            if(dt != null) {
                en.remove(dt);
            }
            trans.commit();
            return true;
        } catch (TransactionalException e) {
            if(trans!=null || trans.isActive()) {
                trans.rollback();
            }
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updateDT(DienThoai dienThoai) {
        EntityTransaction trans = null;
        try {
            trans = en.getTransaction();
            trans.begin();
            DienThoai dt = en.find(DienThoai.class, dienThoai.getMaDT());
            if(dt != null) {
                en.merge(dt);
            }
            trans.commit();
            return true;
        } catch (TransactionalException e) {
            if(trans!=null || trans.isActive()) {
                trans.rollback();
            }
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public DienThoai findDT(String maDT) {
        return en.find(DienThoai.class, maDT);
    }

    @Override
    public List<DienThoai> getAllDT() {
        return en.createQuery("FROM DienThoai", DienThoai.class).getResultList();
    }

}

