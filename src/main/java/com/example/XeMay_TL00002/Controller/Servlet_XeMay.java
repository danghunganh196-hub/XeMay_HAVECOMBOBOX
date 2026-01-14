package com.example.XeMay_TL00002.Controller;

import com.example.XeMay_TL00002.Entity.XeMay;
import com.example.XeMay_TL00002.Repository.repoXemay;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

@WebServlet(name = "Servlet_XeMay", value = {"/Servlet_XeMay",

"/write","/read","/detail","/delete","/update"

})
public class Servlet_XeMay extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
String uri = request.getRequestURI();
repoXemay repo = new repoXemay();
if(uri.contains("read")){
    ArrayList<XeMay> listXe = repo.getAll();
    request.setAttribute("dsxm", listXe);
    request.getRequestDispatcher("/view/dsXemay.jsp").forward(request, response);
}else if(uri.contains("detail")){
    int id = Integer.parseInt(request.getParameter("id"));
    XeMay xm = repo.findByID(id);
    request.setAttribute("x_detail",xm);

    ArrayList<XeMay> listXe = repo.getAll();
    request.setAttribute("dsxm", listXe);
    request.getRequestDispatcher("/view/dsXemay.jsp").forward(request, response);
}else if(uri.contains("delete")){
    int id = Integer.parseInt(request.getParameter("id"));
    repo.delet(id);

    ArrayList<XeMay> listXe = repo.getAll();
    request.setAttribute("dsxm", listXe);
    request.getRequestDispatcher("/view/dsXemay.jsp").forward(request, response);
}
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
String uri = request.getRequestURI();
repoXemay repo = new repoXemay();
if(uri.contains("update")){
    String bienso = request.getParameter("bienso");
    String hangxe = request.getParameter("hangxe");
    BigDecimal giatien = new BigDecimal(request.getParameter("giatien"));
    boolean tinhtrang = Boolean.parseBoolean(request.getParameter("tinhtrang"));
    LocalDate ngaynhap = LocalDate.parse(request.getParameter("ngaynhap"));

    repo.upd(bienso,hangxe,giatien,tinhtrang,ngaynhap);

    ArrayList<XeMay> listXe = repo.getAll();
    request.setAttribute("dsxm", listXe);
    request.getRequestDispatcher("/view/dsXemay.jsp").forward(request, response);
}
    }
}
