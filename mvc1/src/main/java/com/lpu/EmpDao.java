package com.lpu;

import java.util.*;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class EmpDao {

	private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");

	public void saveData(Employee e) {

		EntityManager em = emf.createEntityManager();
		EntityTransaction tr = em.getTransaction();

		tr.begin();
		em.persist(e);
		tr.commit();
		em.close();
	}

	public Employee fetchData(int id) {
		EntityManager em = emf.createEntityManager();
		Employee det = em.find(Employee.class, id);
		if (det != null)
			return det;
		return null;

	}
 

	public int deleteData(int id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tr = em.getTransaction();
		Employee emp = em.find(Employee.class, id);

		if (emp != null) {
			tr.begin();
			em.remove(emp);
			tr.commit();
			return 1;
		}
		return 0;
	}

	public void updateData(Employee e) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tr = em.getTransaction();
		tr.begin();
		em.merge(e);
		tr.commit();

	}

	public List<Employee> fetchAll() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tr = em.getTransaction();

		Query qm = em.createQuery("select e from Employee e", Employee.class);
		List<Employee> ls = qm.getResultList();
		return ls;

	}
	 public void saveUser(User user) {
	        EntityManager em = emf.createEntityManager();
	        EntityTransaction tr = em.getTransaction();

	        tr.begin();
	        em.persist(user);
	        tr.commit();

	        em.close();
	    }

 	    public User login(String email, String password) {

	        EntityManager em = emf.createEntityManager();

	        try {
	            return em.createQuery(
	                    "select u from User u where u.email = :em and u.password = :pw",
	                    User.class)
	                    .setParameter("em", email)
	                    .setParameter("pw", password)
	                    .getSingleResult();

	        } catch (Exception e) {
	            return null;
	        }
	    }
 	    
 	    
	
 

}
