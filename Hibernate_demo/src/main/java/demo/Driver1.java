package demo;

import java.util.List;
import java.util.Scanner;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Driver1 {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("sweety");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Scanner sc = new Scanner(System.in);
		
		//SQL Injection
//		String id = sc.nextLine();
//		Query query = em.createQuery("Select s from Student s where s.id = " + id);
//		List resultList = query.getResultList();
//		System.out.println(resultList);
		
//		//SQL Injection solution : Positional query parameter
//		String id = sc.nextLine();
//		Query query = em.createQuery("Select s from Student s where s.id = ?1 and s.name = ?2");
//		query.setParameter(1, id);
//		query.setParameter(2, "vishal");
//		List resultList = query.getResultList();
//		System.out.println(resultList);
		
		//SQL Injection solution : Named query parameter
		String id = sc.nextLine();
		Query query = em.createQuery("Select s from Student s where s.id = :studId and s.name = :studName");
		query.setParameter("studId", id);
		query.setParameter("studName", "vishal");
		List resultList = query.getResultList();
		System.out.println(resultList);
		
	}
}
