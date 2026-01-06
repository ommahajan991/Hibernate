package hibernateconnection;

import java.util.List;
import java.util.stream.Stream;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class Example3 {

	public static void main(String[] args) {

		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("postgres");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();

		// This method is used for retrieving data using jpql query(Hibernate query Language)
		
		String jpql = "select e from Employee e";
		Query query = entityManager.createQuery(jpql);
		List<Employee> list = query.getResultList();
		list.stream().forEach(System.out::println);

		
		// This method is used for retrieving data using sql query(Structured Query Language)
		
		String sql = "select * from Employee";
		Query queery = entityManager.createNativeQuery(sql);
		List lt = queery.getResultList();
		lt.stream().forEach(System.out::println);
		
	}
}