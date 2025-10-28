package com.tka1_28_Oct2025_Problem_set;

public class Cube_Odd {

	public static void main(String[] args) {
		
		for(int i = 12; i>=1; i--) {
			
			if(i % 2 != 0) {
				
				System.out.println("cube of "+i+"="+(i*i*i));
			}
		}
	}
}
