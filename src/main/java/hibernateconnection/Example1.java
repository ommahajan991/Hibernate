package hibernateconnection;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Example1 {
	
	public static void main(String[] args) {// Persistence will help EntityManager to Create Table
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("postgres");//Interface used to interact with the entity manager factory for the persistence unit.
		EntityManager entityManager = entityManagerFactory.createEntityManager();//Interface used to interact with the persistence context.	
		EntityTransaction entityTransaction = entityManager.getTransaction();//Interface used to control transactions on resource-local entity managers.
		
		Employee emp = new Employee();
		emp.setId(4);
		emp.setName("Ben");
		
		entityTransaction.begin();///Start a resource transaction.
		entityManager.persist(emp);///Make an instance managed and persistent.
		entityTransaction.commit();///Commit the current resource transaction, writing any unflushed changes to the database.
		
		System.out.println("Transaction Added ID = "+emp.getId()+" Name = "+emp.getName());
	}
}