package tech.csm.citizenCRUD.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tech.csm.citizenCRUD.entity.Country;
import tech.csm.citizenCRUD.entity.State;
import tech.csm.citizenCRUD.util.HibernateUtil;

public class StateDaoImpl implements StateDao {

	@Override
	public List<State> getStatesByCountryId(Integer countryId) {
		List<State> stateList=null;		
		try(Session ses=HibernateUtil.getSessionFactory().openSession()){		
			Query<State> qr=ses.createQuery("from State where country.id=?1",State.class);
			qr.setParameter(1, countryId);			
			stateList=qr.list();		
		}catch(Exception e) {
			e.printStackTrace();
		}		
		return stateList;
	}

	@Override
	public State getStateById(int id) {
		
		State state=null;
		
		try(Session ses=HibernateUtil.getSessionFactory().openSession()){		
			state=ses.get(State.class, id);		
		}catch(Exception e) {
			e.printStackTrace();
		}		
		return state;
	}

}
