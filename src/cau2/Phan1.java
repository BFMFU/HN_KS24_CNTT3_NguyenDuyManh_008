package cau2;

import java.util.Scanner;

public class Phan1 {
	public static void main(String[] args) {
		int[] array= new int[100];
		int number = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhập số lượng phần tử muốn thêm: ");
		number = sc.nextInt();
		if (number<=0){
			System.out.println("Số lượng phần tử không hợp lệ");
		} else{
			for (int i = 0; i < number; i++) {
				System.out.println("Nhập giá trị cho phần tử thứ " +  (i + 1) + ": ");
				array[i] = sc.nextInt();
			}

			boolean isTrue=true;
			for (int i = 0; i< number; i++) {
				if (array[i]!=array[number-1-i]) {
					isTrue=false;
				}
			}
			if(isTrue) {
				System.out.println("Mảng đối xứng");
			} else {
				System.out.println("Mảng không đối xứng");
			}
		}

	}
}
