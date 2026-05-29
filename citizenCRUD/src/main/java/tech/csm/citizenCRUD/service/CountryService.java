package tech.csm.citizenCRUD.service;

import java.util.List;

import tech.csm.citizenCRUD.entity.Country;

public interface CountryService {

	List<Country> getAllCountries();

	Country getCountryById(int int1);

}
