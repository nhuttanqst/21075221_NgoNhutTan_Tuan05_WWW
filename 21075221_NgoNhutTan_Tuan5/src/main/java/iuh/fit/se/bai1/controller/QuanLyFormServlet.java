package iuh.fit.se.bai1.controller;

import iuh.fit.se.bai1.dao.DienThoaiDAO;
import iuh.fit.se.bai1.daoImpl.DienThoaiDAOImpl;
import iuh.fit.se.bai1.models.DienThoai;
import iuh.fit.se.bai1.utils.EntityManagerFactoryUtil;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = "/quanLyDienThoai")
public class QuanLyFormServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EntityManagerFactoryUtil entityManagerFactoryUtils;
    private DienThoaiDAO dienThoaiDAO;
    public QuanLyFormServlet() {
        super();
    }

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.entityManagerFactoryUtils = new EntityManagerFactoryUtil();
        this.dienThoaiDAO = new DienThoaiDAOImpl(this.entityManagerFactoryUtils.getEntityManager());
    }

    public void destroy() {
        entityManagerFactoryUtils.close();
        super.destroy();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<DienThoai> listDienThoai = dienThoaiDAO.getAllDT();
        request.setAttribute("dienThoaiList", listDienThoai);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/views/QuanLyForm.jsp");
        dispatcher.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String maDT = request.getParameter("maDT");
        if (maDT != null) {
            dienThoaiDAO.deleteDT(maDT);
        }
        response.sendRedirect(request.getContextPath() + "/quanLyDienThoai");
    }
}
