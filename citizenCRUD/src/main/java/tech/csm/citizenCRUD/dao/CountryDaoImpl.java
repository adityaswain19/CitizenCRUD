package tech.csm.citizenCRUD.dao;

import java.util.List;

import org.hibernate.Session;

import tech.csm.citizenCRUD.entity.Country;
import tech.csm.citizenCRUD.util.HibernateUtil;

public class CountryDaoImpl implements CountryDao {

	@Override
	public List<Country> getAllCountries() {
		
		List<Country> countryList=null;
		
		try(Session ses=HibernateUtil.getSessionFactory().openSession()){		
			countryList=ses.createQuery("from Country", Country.class).list();
					
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
		return countryList;
	}

	@Override
	public Country getCountryById(int id) {
		Country c=null;
		try(Session ses=HibernateUtil.getSessionFactory().openSession()){		
		    c=new Country();
			c=ses.get(Country.class, id);
					
		}catch(Exception e) {
			e.printStackTrace();
		}
		return c;
	}

}
