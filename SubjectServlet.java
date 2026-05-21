/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.controller;

import com.lab.bean.SubjectBean;
import com.lab.dao.SubjectDAO;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class SubjectServlet extends HttpServlet {

    SubjectDAO dao = new SubjectDAO();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        HttpSession session = request.getSession();

        String matricNo = (String) session.getAttribute("loggedMatric");

        if ("add".equals(action)) {

            SubjectBean s = new SubjectBean();

            s.setMatricNo(matricNo);
            s.setSubjectCode(request.getParameter("subjectCode"));
            s.setSubjectName(request.getParameter("subjectName"));

            dao.addSubject(s);

            response.sendRedirect("subject/viewSubjects.jsp");
        }

        else if ("update".equals(action)) {

            SubjectBean s = new SubjectBean();

            s.setId(Integer.parseInt(request.getParameter("id")));
            s.setSubjectCode(request.getParameter("subjectCode"));
            s.setSubjectName(request.getParameter("subjectName"));

            dao.updateSubject(s);

            response.sendRedirect("subject/viewSubjects.jsp");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("delete".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));

            dao.deleteSubject(id);

            response.sendRedirect("subject/viewSubjects.jsp");
        }
    }
}