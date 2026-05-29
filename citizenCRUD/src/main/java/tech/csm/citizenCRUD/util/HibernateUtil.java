package tech.csm.citizenCRUD.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import tech.csm.citizenCRUD.entity.Citizen;
import tech.csm.citizenCRUD.entity.Country;
import tech.csm.citizenCRUD.entity.State;




public class HibernateUtil {
	
	private static SessionFactory sessionFactory=null;
	
	static {
		Configuration cnf=new Configuration();
		cnf.addAnnotatedClass(Country.class).
		addAnnotatedClass(State.class).addAnnotatedClass(Citizen.class);

		sessionFactory=cnf.buildSessionFactory();
		
	}
	
	
	public static SessionFactory getSessionFactory(){
		
		return sessionFactory;
		
	}
	
	public static void closeSessionFactory() {
		if(sessionFactory!=null) {
			sessionFactory.close();
		}
	}
	

}
