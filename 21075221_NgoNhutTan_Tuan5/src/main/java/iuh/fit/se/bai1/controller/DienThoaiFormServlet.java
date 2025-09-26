package iuh.fit.se.bai1.controller;

import iuh.fit.se.bai1.dao.DienThoaiDAO;
import iuh.fit.se.bai1.dao.NhaCungCapDAO;
import iuh.fit.se.bai1.daoImpl.DienThoaiDAOImpl;
import iuh.fit.se.bai1.daoImpl.NhaCungCapDAOImpl;
import iuh.fit.se.bai1.models.DienThoai;
import iuh.fit.se.bai1.models.NhaCungCap;
import iuh.fit.se.bai1.utils.EntityManagerFactoryUtil;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Set;

@MultipartConfig
@WebServlet(urlPatterns = "/dienThoai")
public class DienThoaiFormServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EntityManagerFactoryUtil entityManagerFactoryUtil;
    private DienThoaiDAO dienThoaiDAO;
    private NhaCungCapDAO nhaCungCapDAO;

    public DienThoaiFormServlet() {
        super();
    }

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.entityManagerFactoryUtil = new EntityManagerFactoryUtil();
        this.dienThoaiDAO = new DienThoaiDAOImpl(this.entityManagerFactoryUtil.getEntityManager());
        this.nhaCungCapDAO = new NhaCungCapDAOImpl(this.entityManagerFactoryUtil.getEntityManager());
    }

    public void destroy() {
        entityManagerFactoryUtil.close();
        super.destroy();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/views/DienThoaiForm.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String maDT = request.getParameter("maDT");
        String tenDT = request.getParameter("tenDT");
        String namSXStr = request.getParameter("namSX");
        String cauHinh = request.getParameter("cauHinh");
        String nhaCungCap = request.getParameter("nhaCungCap");
        Part filePart = request.getPart("hinhAnh");

        if (filePart == null || filePart.getSize() == 0) {
            request.setAttribute("errors", "Bạn cần chọn hình ảnh.");
            request.getRequestDispatcher("/views/DienThoaiForm.jsp").forward(request, response);
            return;
        }

        String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

        String uploadDir = request.getServletContext().getRealPath("") + File.separator + "uploads" + File.separator + "images";
        File uploadDirFile = new File(uploadDir);
        if (!uploadDirFile.exists()) {
            uploadDirFile.mkdirs();
        }

        String filePath = uploadDir + File.separator + fileName;
        filePart.write(filePath);

        String imageUrl = "uploads/images/" + fileName;

        DienThoai dienThoai = new DienThoai();
        dienThoai.setMaDT(maDT);
        dienThoai.setTenDT(tenDT);
        dienThoai.setNamSX(namSXStr);
        dienThoai.setCauHinh(cauHinh);
        dienThoai.setHinhAnh(imageUrl);

        NhaCungCap ncc = nhaCungCapDAO.getNCCByMa(nhaCungCap);
        if (ncc == null) {
            request.setAttribute("errors", "Nhà cung cấp không hợp lệ.");
            request.getRequestDispatcher("/views/DienThoaiForm.jsp").forward(request, response);
            return;
        }
        dienThoai.setNhaCungCap(ncc);

        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();
        Set<ConstraintViolation<DienThoai>> violations = validator.validate(dienThoai);
        if (violations.isEmpty()) {
            dienThoaiDAO.addDT(dienThoai);
            request.getSession().setAttribute("dienThoai", dienThoai);
            response.sendRedirect(request.getContextPath() + "/danhSachDienThoai");
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            violations.forEach(violation -> {
                stringBuilder.append(violation.getMessage());
                stringBuilder.append("<br/>");
            });
            request.setAttribute("errors", stringBuilder.toString());
            request.setAttribute("dienThoai", dienThoai);

            RequestDispatcher dispatcher = request.getRequestDispatcher("/views/DienThoaiForm.jsp");
            dispatcher.forward(request, response);
        }
    }

}

