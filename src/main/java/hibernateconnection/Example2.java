package hibernateconnection;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Example2 {

	public static void main(String[] args) {

		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("postgres");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();

		Employee e = entityManager.find(Employee.class, 7);///Find by primary key. Search for an entity of the specified class and primary key. If the entity instance is contained in the persistence context, it is returned from there.
		
		entityTransaction.begin();///Start a resource transaction.
		entityManager.merge(e);///Merge the state of the given entity into the current persistence context.
		entityManager.remove(e);///Remove the entity instance.
		entityTransaction.commit();///Commit the current resource transaction, writing any unflushed changes to the database.
		
		System.out.println(e.getName());
	}
}