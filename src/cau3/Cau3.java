package cau3;

import java.util.Scanner;

public class Cau3 {
	public static void main(String[] args) {
		int[] array= new int[100];
		int number = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhập số lượng phần tử muốn thêm: ");
		number = sc.nextInt();
		if (number<=0){
			System.out.println("Số lượng phần tử không hợp lệ");
		} else {
			for (int i = 0; i < number; i++) {
				System.out.println("Nhập giá trị cho phần tử thứ " + (i + 1) + ": ");
				array[i] = sc.nextInt();
			}
			System.out.println("Nhập vào tổng K mục tiêu: ");
			int target=sc.nextInt();
			int firstNumber=0;
			int secondNumber=0;
			boolean isTrue = false;
			for (int i = 0; i < number; i++) {

				for (int j = i + 1; j < number; j++) {
					if(array[i]+array[j]==target){
						isTrue=true;
						firstNumber=array[i];
						secondNumber=array[j];
						break;
					}
				}
				if(isTrue){
					break;
				}
			}
			if(isTrue){
				System.out.println("Cặp tìm được: "+ firstNumber +" và "+ secondNumber);
			} else {
				System.out.println("Không tồn tại cặp nào");
			}
		}
	}
}
