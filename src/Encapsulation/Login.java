
package Encapsulation;
import java.util.Scanner;

public class Login {
	private String username;
	private String password;
	
	void setData(String u, String p) {
		username = u;
		password = p;
	}
	
	void checklogin(String u, String p) {
		if(username.equals(u) && password.equals(p)) {
			System.out.println("Login Succesful...");
		}
		else
		{
			System.out.println("Invalid Password....");
		}
	}
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Login l = new Login();
		l.setData("Prachi", "1234");
		
		System.out.println("Enter the username: ");
		String u = sc.nextLine();
		
		System.out.println("Enter the Password: ");
		String p = sc.nextLine();
		l.checklogin(u, p);
		sc.close();
	}

}
