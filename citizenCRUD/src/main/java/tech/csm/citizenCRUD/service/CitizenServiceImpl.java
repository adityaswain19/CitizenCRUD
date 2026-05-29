package tech.csm.citizenCRUD.service;

import tech.csm.citizenCRUD.dao.CitiZenDaoImpl;
import tech.csm.citizenCRUD.dao.CitizenDao;
import tech.csm.citizenCRUD.entity.Citizen;

public class CitizenServiceImpl implements CitizenService {

	CitizenDao citizenDao =new CitiZenDaoImpl();
	
	@Override
	public String saveCitizen(Citizen c) {
		return citizenDao.saveCitizen(c);
	}

}
