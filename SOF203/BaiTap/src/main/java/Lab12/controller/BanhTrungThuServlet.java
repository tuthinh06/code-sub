package Lab12.controller;

import Lab12.entity.BanhTrungThu;
import Lab12.service.BanhTrungThuService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "banhtrungthu-servlet", value = {
        "/banh/get-all",
        "/banh/detail",
        "/banh/view-add",
        "/banh/add",
        "/banh/view-edit",
        "/banh/edit",
        "/banh/search",
        "/banh/remove"
})
public class BanhTrungThuServlet extends HttpServlet {
    private BanhTrungThuService service = new BanhTrungThuService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String uri = req.getRequestURI();
        if (uri.contains("get-all")){
            List<BanhTrungThu> btt = service.getAll();
            req.setAttribute("list", btt);
            req.getRequestDispatcher("/Lab12/index.jsp").forward(req,resp);
        }else if (uri.contains("detail")) {
            String ma = req.getParameter("ma");
            BanhTrungThu b = service.findById(ma);
            req.setAttribute("banh", b);
            req.getRequestDispatcher("/Lab12/detail.jsp").forward(req, resp);

        } else if (uri.contains("view-add")) {
            req.getRequestDispatcher("/Lab12/add.jsp").forward(req, resp);

        } else if (uri.contains("view-edit")) {
            String ma = req.getParameter("ma");
            BanhTrungThu b = service.findById(ma);
            req.setAttribute("banh", b);
            req.getRequestDispatcher("/Lab12/edit.jsp").forward(req, resp);

        } else if (uri.contains("remove")) {
            String ma = req.getParameter("ma");
            service.remove(ma);
            resp.sendRedirect(req.getContextPath() + "/banh/get-all");

        } else if (uri.contains("search")) {
            String ma = req.getParameter("ma");
            List<BanhTrungThu> ds = service.searchByMa(ma);
            req.setAttribute("list", ds);
            req.getRequestDispatcher("/Lab12/index.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();

        if (uri.contains("add")) {
            String ma = req.getParameter("ma");
            String loaiBanh = req.getParameter("loaiBanh");
            String nhanBanh = req.getParameter("nhanBanh");
            int sl = Integer.parseInt(req.getParameter("soLuong"));
            int giaTien = Integer.parseInt(req.getParameter("giaTien"));
            service.add(new BanhTrungThu(ma, loaiBanh, nhanBanh, sl, giaTien));
            resp.sendRedirect(req.getContextPath() + "/banh/get-all");


        } else if (uri.contains("edit")) {
            String ma = req.getParameter("ma");
            String loaiBanh = req.getParameter("loaiBanh");
            String nhanBanh = req.getParameter("nhanBanh");
            int sl = Integer.parseInt(req.getParameter("soLuong"));
            int giaTien = Integer.parseInt(req.getParameter("giaTien"));
            service.update(new BanhTrungThu(ma, loaiBanh, nhanBanh, sl, giaTien));
            resp.sendRedirect(req.getContextPath() + "/banh/get-all");

        }
    }
}
