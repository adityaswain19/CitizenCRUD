package tech.csm.citizenCRUD.dao;

import java.util.List;

import tech.csm.citizenCRUD.entity.State;

public interface StateDao {

	List<State> getStatesByCountryId(Integer countryId);

	State getStateById(int id);

}
