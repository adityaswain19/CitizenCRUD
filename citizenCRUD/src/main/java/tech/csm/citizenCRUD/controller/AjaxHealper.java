package tech.csm.citizenCRUD.controller;

import java.io.IOException;
import java.util.List;



import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tech.csm.citizenCRUD.entity.State;
import tech.csm.citizenCRUD.service.StateService;
import tech.csm.citizenCRUD.service.StateServiceImpl;

@WebServlet("/state-by-contry-id")
public class AjaxHealper extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
    private StateService stateService=new StateServiceImpl();  
   
    public AjaxHealper() {
        super();
    }

	
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		Integer countryId=Integer.parseInt(req.getParameter("cId"));
		List<State> stateList=stateService.getStatesByCountryId(countryId);
		Gson gson=new Gson();
		resp.setContentType("application/json");
		resp.getWriter().print(gson.toJson(stateList));		
	}

}
