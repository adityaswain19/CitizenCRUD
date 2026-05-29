package tech.csm.citizenCRUD.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tech.csm.citizenCRUD.service.CountryService;
import tech.csm.citizenCRUD.service.CountryServiceImpl;
import tech.csm.citizenCRUD.service.StateService;
import tech.csm.citizenCRUD.service.StateServiceImpl;


@WebServlet("/CitizenForm")

public class CitizenForm extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
   
	
	private CountryService countryService = new CountryServiceImpl();
	private StateService stateService= new StateServiceImpl();
    public CitizenForm() {
        super();
    }

	
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println(stateService.getStatesByCountryId(1));
		req.setAttribute("countries", countryService.getAllCountries());
		req.getRequestDispatcher("citizen.jsp").forward(req, resp);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
