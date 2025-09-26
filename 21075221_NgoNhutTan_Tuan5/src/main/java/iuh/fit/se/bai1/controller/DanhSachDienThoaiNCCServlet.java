package iuh.fit.se.bai1.controller;

import iuh.fit.se.bai1.dao.DienThoaiDAO;
import iuh.fit.se.bai1.dao.NhaCungCapDAO;
import iuh.fit.se.bai1.daoImpl.DienThoaiDAOImpl;
import iuh.fit.se.bai1.daoImpl.NhaCungCapDAOImpl;
import iuh.fit.se.bai1.models.DienThoai;
import iuh.fit.se.bai1.models.NhaCungCap;
import iuh.fit.se.bai1.utils.EntityManagerFactoryUtil;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet(urlPatterns = "/danhSachDienThoai")
public class DanhSachDienThoaiNCCServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EntityManagerFactoryUtil entityManagerFactoryUtil;
    private NhaCungCapDAO nhaCungCapDAO;
    private DienThoaiDAO dienThoaiDAO;

    public DanhSachDienThoaiNCCServlet() {
        super();
    }

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.entityManagerFactoryUtil = new EntityManagerFactoryUtil();
        this.nhaCungCapDAO = new NhaCungCapDAOImpl(this.entityManagerFactoryUtil.getEntityManager());
        this.dienThoaiDAO = new DienThoaiDAOImpl(this.entityManagerFactoryUtil.getEntityManager());
    }

    public void destroy() {
        super.destroy();
        entityManagerFactoryUtil.close();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String search = request.getParameter("search");

        List<NhaCungCap> nhaCungCapList = nhaCungCapDAO.getAllNhaCungCap();
        Map<NhaCungCap, List<DienThoai>> dienThoaiMap = new HashMap<>();

        if (search != null && !search.isEmpty()) {
            for (NhaCungCap nhaCungCap : nhaCungCapList) {
                if (nhaCungCap.getMaNCC().contains(search) ||
                        nhaCungCap.getTenNCC().contains(search) ||
                        nhaCungCap.getDiaChi().contains(search) ||
                        nhaCungCap.getSdt().contains(search)) {

                    List<DienThoai> dienThoaiList = dienThoaiDAO.getDSDTByNCC(nhaCungCap.getMaNCC());
                    dienThoaiMap.put(nhaCungCap, dienThoaiList);
                }
            }
        } else {
            for (NhaCungCap nhaCungCap : nhaCungCapList) {
                List<DienThoai> dienThoaiList = dienThoaiDAO.getDSDTByNCC(nhaCungCap.getMaNCC());
                dienThoaiMap.put(nhaCungCap, dienThoaiList);
            }
        }

        request.setAttribute("dienThoaiMap", dienThoaiMap);
        request.setAttribute("nhaCungCapList", nhaCungCapList);
        request.getRequestDispatcher("/views/DanhSachDienThoaiNCC.jsp").forward(request, response);
    }


    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}

