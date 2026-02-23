package com.user.ServiceImpl;
import java.util.Scanner;
import javax.jws.soap.SOAPBinding.Use;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import com.user.Entity.User;
import com.user.Service.UserService;
import com.user.Util.HibernateUtil;

public class UserServiceImpl implements UserService {
	SessionFactory sf = HibernateUtil.getSessionFactory();
	Session session = sf.openSession();
	Transaction tx = session.beginTransaction();
	User user = new User();
	Scanner sc = new Scanner(System.in);
	@Override
	public void createUser() {
		System.out.println("Enter how many users you want to add");
		int num = sc.nextInt();
		for (int i = 0; i < num; i++) {
			User user = new User();
			System.out.println("Enter user Id:");
			user.setUserId(sc.nextInt());
		
			System.out.println("Enter user name:");
			user.setUserName(sc.next());
			System.out.println("Enter user password:");
			user.setPassword(sc.next());
			System.out.println("Enter user age:");
			user.setAge(sc.nextInt());
			System.out.println("Enter user email:");
			user.setEmail(sc.next());
			System.out.println("Enter contact:");
			user.setMobileNO(sc.nextLong());
			session.save(user);
		}
		tx.commit();
		System.out.println("Success");

	}

	@Override
	public void displayUserById() {
		System.out.println("Enter user id you want to display");
		int userIdN = sc.nextInt();
		User user = session.get(User.class, userIdN);
		System.out.println(user);
	}

	@Override
	public void updateUserById() {
		System.out.println("Enter user id you want to update");
		int userIdN = sc.nextInt();
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		User user = session.get(User.class, userIdN);
		if (user == null) {
			System.out.println("User not found");
			session.close();
			return;
		}
		boolean flag = true;
		while (flag) {
			System.out.println("1. Update user  name");
			System.out.println("2. Update  password");
			System.out.println("3. Update mobile number");
			System.out.println("4. Exit");
			System.out.println("Enter your choice");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				System.out.println("Enter new name you want to update");
				user.setUserName(sc.next());
				session.save(user);
				System.out.println("Name updated successfully");
				break;

			case 2:
				System.out.println("Enter new password you want to update");
				user.setPassword(sc.next());
				session.save(user);
				System.out.println("Password updated successfully");
				break;

			case 3:
				System.out.println("Enter new mobile number you want to update");
				user.setMobileNO(sc.nextLong());
				session.save(user);
				System.out.println("Mobile number updated successfully");
				break;
			case 4:
				flag = false;
				break;
			default:
				System.out.println("Invalid choice try again");
			}
		}
		tx.commit();
		session.close();
		System.out.println("Details updated successfully");
	}
	@Override
	public void deleteUserById() {
		System.out.println("Enter user id which you want to delete");
		int userIdN = sc.nextInt();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		User user = session.get(User.class, userIdN);
		session.delete(user);
		tx.commit();
		session.close();

	}

}
