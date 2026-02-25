package cau1;
import java.util.Scanner;

public class Phan2 {
	public static void main(String[] args) {
		String string = new String();
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhập vào chuỗi bất kì :");
		string = sc.nextLine();
		if(string.isEmpty()){
			System.out.println("Lỗi: Không nhập nội dung");
		} else {
			String[] arrString = string.split("");
			boolean isPalindrome = true;
			for (int i = 0; i < arrString.length; i++) {
				if (!arrString[i].equals(arrString[arrString.length - 1 - i])) {
					isPalindrome = false;
					break;
				}
			}
			if (isPalindrome) {
				System.out.println("Chuoi doi xung");
			} else {
				System.out.println("Chuoi khong doi xung");
			}
		}
	}
}
