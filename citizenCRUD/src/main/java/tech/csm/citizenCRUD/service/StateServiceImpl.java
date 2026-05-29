package tech.csm.citizenCRUD.service;

import java.util.List;

import tech.csm.citizenCRUD.dao.StateDao;
import tech.csm.citizenCRUD.dao.StateDaoImpl;
import tech.csm.citizenCRUD.entity.State;

public class StateServiceImpl implements StateService {
	
	private StateDao stateDao=new StateDaoImpl();
	
	@Override
	public List<State> getStatesByCountryId(Integer countryId) {
		return stateDao.getStatesByCountryId(countryId);
	}

	@Override
	public State getStateById(int id) {
		return stateDao.getStateById(id);
	}

}
