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
		
		
		
//		Student s1 = new Student();
//		s1.setName("vishal");
//		s1.setId(2);
//		s1.setMarks(50);
//		
//		try {
//		et.begin();
////		em.persist(s1);
//		et.commit();
//		}catch (Exception e){
//			et.rollback();
//			e.printStackTrace();
//		}
		
//		Student student = em.find(Student.class, 1);
//		System.out.println(student);
		
//		et.begin();
//		em.remove(em.find(Student.class,3));
//		et.commit();
		
		
		
		et.begin();
		Student student = em.find(Student.class, 2);
		student.setMarks(100);
		em.merge(student);
		et.commit();
		

	}
	
	
	
	

}
