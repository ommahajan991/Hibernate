package firstProject;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import javax.persistence.Query;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

public class ProductDao {

	static EntityManager em = Connection.getEntityConnection();
	static EntityTransaction et = em.getTransaction();

	public static void printBill() {

		String jpql = "select p from Product p";
		Query query = em.createQuery(jpql);
		List<Product> list = query.getResultList();

		try (BufferedWriter bw = new BufferedWriter(new FileWriter("Bill.txt"))) {

			bw.write("=========== MEDICINE BILL ===========");
			bw.newLine();
			bw.write("Date : " + LocalDate.now());
			bw.newLine();
			bw.write("====================================");
			bw.newLine();
			bw.newLine();

			double grandTotal = 0;

			for (Product p : list) {
				double itemTotal = p.getPrice() * p.getQuantity();
				grandTotal += itemTotal;

				bw.write(p.getId() + ". " + p.getName());
				bw.newLine();
				bw.write("Price          : ₹" + p.getPrice());
				bw.newLine();
				bw.write("Quantity       : " + p.getQuantity());
				bw.newLine();
				bw.write("Total Amount   : ₹" + itemTotal);
				bw.newLine();
				bw.write("Expiry Date    : " + p.getExpiryDate());
				bw.newLine();
				bw.write("------------------------------------");
				bw.newLine();
			}

			bw.newLine();
			bw.write("GRAND TOTAL PAYABLE : ₹" + grandTotal);
			bw.newLine();
			bw.write("====================================");

			System.out.println("Bill generated successfully!");

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void insertProducts(Product p) {
		et.begin();
		em.persist(p);
		et.commit();
	}

	public static void findByID(int id) {
		Product p = em.find(Product.class, id);
		System.out.println(p);
	}

	public static void findByPrice(Double price) {
		String jpql = "select p from Product p where p.price = ?1";
		Query query = em.createQuery(jpql);
		query.setParameter(1, price);
		List<Product> list = query.getResultList();
		list.forEach(System.out::println);
	}

	public static void findByQuantity(int quantity) {
		String jpql = "select p from Product p where p.quantity = ?1";
		Query query = em.createQuery(jpql);
		query.setParameter(1, quantity);
		List<Product> list = query.getResultList();
		list.forEach(System.out::println);
	}

	public static void findByPriceAndQuantiy(double price, int quantity) {
		String jpql = "select p from Product p where p.price=?1 and p.quantity=?2";
		Query query = em.createQuery(jpql);
		query.setParameter(1, price);
		query.setParameter(2, quantity);
		List<Product> list = query.getResultList();
		list.forEach(System.out::println);
	}

	public static void deleteByDate(LocalDate expiryDate) {
		String jpql = "DELETE FROM Product p WHERE p.expiryDate = :expDate";
		et.begin();
		Query query = em.createQuery(jpql);
		query.setParameter("expDate", expiryDate);
		int rowsDeleted = query.executeUpdate();
		et.commit();
		System.out.println(rowsDeleted + " Records deleted.");
	}
}
