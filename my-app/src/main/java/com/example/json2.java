package com.example;

public class json2 {
	public int addition(int a, int b) {
		int sum=a+b;
		return sum;		
	}
	public static void main(String[] args) {
		json2 obj=new json2();
		int result=obj.addition(10,10);
		System.out.println(result);
	}

}