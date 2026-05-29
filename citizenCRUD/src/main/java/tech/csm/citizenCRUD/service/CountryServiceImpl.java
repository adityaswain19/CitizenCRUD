package tech.csm.citizenCRUD.service;

import java.util.List;

import tech.csm.citizenCRUD.dao.CountryDao;
import tech.csm.citizenCRUD.dao.CountryDaoImpl;
import tech.csm.citizenCRUD.entity.Country;

public class CountryServiceImpl implements CountryService {

	private CountryDao countryDao= new CountryDaoImpl();
	
	@Override
	public List<Country> getAllCountries() {
		return countryDao.getAllCountries();
	}

	@Override
	public Country getCountryById(int id) {
		return countryDao.getCountryById(id);
	}

}
