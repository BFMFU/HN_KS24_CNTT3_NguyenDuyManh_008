package cau1;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Phan1 {
	public static void main(String[] args) {
		String string = new String();
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhập vào chuỗi bất kì :");
		string = sc.nextLine();
		int countNumber=0;
		int countChar=0;
		int countSpecial=0;
		String[] stringArray = string.split("");
		Pattern patternNumber = Pattern.compile("[0-9]");
		Pattern patternChar = Pattern.compile("[A-z]");
		for(int i=0;i<stringArray.length;i++) {
			if(patternNumber.matcher(stringArray[i]).matches()) {
				countNumber++;
			} else  if(patternChar.matcher(stringArray[i]).matches()) {
				countChar++;
			} else {
				countSpecial++;
			}
		}
		System.out.println("Số chữ cái : "+countChar);
		System.out.println("Số chữ số : "+countNumber);
		System.out.println("Ký tự đặc biệt : "+countSpecial);
	}
}
