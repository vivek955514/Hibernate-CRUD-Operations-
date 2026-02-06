package com.anshTechnology.hibernet_curd_using_jpql.entity;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

import jakarta.persistence.Persistence;
import jakarta.persistence.Query;


public class EmployeeDao {

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("h3");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();

	public Employee saveEmployeeDao(Employee emp) {

		et.begin();

		em.persist(emp);

		et.commit();
		System.out.println("data  inserted");

		return emp;

	}

	public List<Employee> getAllEmployee() {

		String jpql = "select e from Employee e"; // COMPULSORY ALIASING

		Query q = em.createQuery(jpql, Employee.class);
		List<Employee> el = q.getResultList();

		return el;

	}

	public int updateEmployee(int id) {

		et.begin();
		String jpql = "update Employee set esalary=:esalary  where eid >=:eid";

		Query q = em.createQuery(jpql);

		q.setParameter("esalary", 35000);
		q.setParameter("eid", id);
		int a = q.executeUpdate();
		et.commit();

		return a;

	}

	public int removeEmployee(int id) {

		et.begin();
//		String jpql = "delete from Employee where eid>=:eid";
//
//		Query q = em.createQuery(jpql);
		Query q = em.createNamedQuery("deleteJPQL");

		q.setParameter("eid", id);

		int a = q.executeUpdate();
		et.commit();

		return a;

	}
}
