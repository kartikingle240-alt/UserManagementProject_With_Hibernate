package com.user.Controller;

import java.util.Scanner;

import javax.jws.soap.SOAPBinding.Use;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import com.user.Entity.User;
import com.user.Service.UserService;
import com.user.ServiceImpl.UserServiceImpl;
import com.user.Util.HibernateUtil;

public class UserController {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		UserService user = new UserServiceImpl();
		boolean flag = true;
		while (flag) {
			System.out.println("_______________________________");
			System.out.println("1. Create user                 |");
			System.out.println("2. Display user details by Id  |");
			System.out.println("3. Update user details by Id   |");
			System.out.println("4. Delete user by Id           |");
			System.out.println("5. Exit                        |");
			System.out.println("_______________________________|");
			System.out.println("Enter your choice");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				user.createUser();
				break;
			case 2:
				user.displayUserById();
				break;
			case 3:
				user.updateUserById();
				break;
			case 4:
				user.deleteUserById();
				break;
			case 5:
				flag = false;
				System.out.println("You are Exit from application");
				break;
			default:
				System.out.println("Please enter valid choice");
				break;
		}

	}
}
}
