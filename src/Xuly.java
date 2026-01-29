import java.util.Scanner;

public class Xuly {

	public Xuly() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// Khai báo hằng số tỷ giá
		final float TY_GIA = 23.500f;
		
		float usd;
		float vnd;
		
		Scanner scan = new Scanner(System.in); 
		System.out.println("Đổi tiền USD => VND"); 
		// Yêu cầu người dùng nhập số USD
		System.out.print("Vui lòng nhập số USD cần đổi: "); 
		usd = scan.nextFloat(); 
		//Tính tiền VND 
		vnd = usd * TY_GIA; 
		System.out.printf("Số VND sau khi đổi là: %.2f vnđ", vnd); 
		 

	}

}
