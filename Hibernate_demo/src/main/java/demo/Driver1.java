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
		
		String id = sc.nextLine();
		Query query = em.createQuery("Select s from Student s where s.id = " + id);
		List resultList = query.getResultList();
		System.out.println(resultList);
	}
}
