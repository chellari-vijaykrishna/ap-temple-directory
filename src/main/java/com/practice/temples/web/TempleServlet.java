package com.practice.temples.web;

import com.practice.temples.service.TempleDirectory;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/temples")
public class TempleServlet extends HttpServlet {
    private TempleDirectory directory;
    @Override public void init(){ directory=new TempleDirectory(); }

    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String q=request.getParameter("q");
        String district=request.getParameter("district");
        String id=request.getParameter("id");
        request.setAttribute("temples",directory.search(q,district));
        request.setAttribute("districts",directory.getDistricts());
        request.setAttribute("selectedDistrict",district==null?"":district);
        request.setAttribute("query",q==null?"":q);
        if(id!=null && !id.isBlank()){
            try { request.setAttribute("selectedTemple",directory.findById(Integer.parseInt(id))); }
            catch(NumberFormatException ignored){ request.setAttribute("selectedTemple",null); }
        }
        request.getRequestDispatcher("/WEB-INF/views/temples.jsp").forward(request,response);
    }
}
