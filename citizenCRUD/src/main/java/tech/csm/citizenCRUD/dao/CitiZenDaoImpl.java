package tech.csm.citizenCRUD.dao;

import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.Transaction;

import tech.csm.citizenCRUD.entity.Citizen;
import tech.csm.citizenCRUD.util.HibernateUtil;

public class CitiZenDaoImpl implements CitizenDao {

	@Override
	public String saveCitizen(Citizen c) {
		
		Session ses=HibernateUtil.getSessionFactory().openSession();
		Transaction tx=ses.beginTransaction();
		ses.saveOrUpdate(c);
		tx.commit();
		
		return "Saved";
	}
	
	

}
