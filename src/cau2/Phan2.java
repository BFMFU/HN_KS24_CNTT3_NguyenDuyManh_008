package cau2;

import java.util.Scanner;

public class Phan2 {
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
			int currentNumber=0;
			int currentCount = 0;
			for (int i = 0; i < number; i++) {
				int count =1;
				for (int j = i + 1; j < number; j++) {
					if(array[i]==array[j]){
						count++;
					}
				}
				if(count>currentCount){
					currentNumber = array[i];
					currentCount = count;
				}
			}
			System.out.println("Số xuất hiện nhiều nhất: " + currentNumber);
			System.out.println("Số lần xuất hiện "+ currentCount);
		}
	}
}
