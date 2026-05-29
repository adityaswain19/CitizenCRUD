package tech.csm.citizenCRUD.dao;

import java.util.List;

import tech.csm.citizenCRUD.entity.Country;

public interface CountryDao {

	List<Country> getAllCountries();

	Country getCountryById(int id);

}
