package demo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Driver {
	
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("sweety");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		
		
		Student s1 = new Student();
		s1.setName("vishal");
		s1.setId(3);
		s1.setMarks(50);
		
		try {
		em.persist(s1);
		et.commit();
		}catch (Exception e){
			et.rollback();
			e.printStackTrace();
		}
		
	}

}
