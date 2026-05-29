package tech.csm.citizenCRUD.service;

import java.util.List;

import tech.csm.citizenCRUD.entity.State;

public interface StateService {

	List<State> getStatesByCountryId(Integer countryId);

	State getStateById(int id);
}
