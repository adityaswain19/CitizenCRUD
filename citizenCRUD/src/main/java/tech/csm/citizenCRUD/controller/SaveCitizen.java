package tech.csm.citizenCRUD.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tech.csm.citizenCRUD.entity.Citizen;
import tech.csm.citizenCRUD.service.CitizenService;
import tech.csm.citizenCRUD.service.CitizenServiceImpl;
import tech.csm.citizenCRUD.service.CountryService;
import tech.csm.citizenCRUD.service.CountryServiceImpl;
import tech.csm.citizenCRUD.service.StateService;
import tech.csm.citizenCRUD.service.StateServiceImpl;
import tech.csm.citizenCRUD.util.FileUtil;
import tech.csm.citizenCRUD.util.HibernateUtil;

import java.io.IOException;
import java.util.Date;

import org.hibernate.Hibernate;


/**
 * Servlet implementation class SaveCitizen
 */
@WebServlet("/save-citizen")
@MultipartConfig
public class SaveCitizen extends HttpServlet {
	CountryService countryService=new CountryServiceImpl();
	StateService stateService=new StateServiceImpl();
	CitizenService citizenService=new CitizenServiceImpl();
	
	
	private static final long serialVersionUID = 1L;
	
	@Override
		public void init() throws ServletException {
			HibernateUtil hUtil=new HibernateUtil();
			
		}
   
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String msg="";
		Citizen c=new Citizen();
		c.setName(req.getParameter("nameId"));
		c.setEmail(req.getParameter("emailId"));
		c.setCountry(countryService.getCountryById(Integer.parseInt(req.getParameter("countryId"))));
		c.setState(stateService.getStateById(Integer.parseInt(req.getParameter("stateId"))));
		c.setIdProof(FileUtil.uploadFile(req.getPart("proofId")));
		c.setCreatedAt(new Date());
		msg=citizenService.saveCitizen(c);
		req.getSession().setAttribute("msg", msg);
		resp.sendRedirect("http://localhost:8098/citizenCRUD/CitizenForm");
	}

}
