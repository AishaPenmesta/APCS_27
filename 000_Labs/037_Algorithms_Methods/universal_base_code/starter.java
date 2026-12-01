/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void toStringArray(int[] arr){
		for(int i = 0; i<arr.length;i++){
			System.out.println(arr[i]);
		}
		return;
	}
	public static int getArrayAverage(int[] arr){
		int count=0;
		int total=0;
		for(int i=0;i<arr.length;i++){
			total = total+arr[i];
			count++;
		}
		int average = total/count;
		return average;
	}
	public static int getArrayMax(int[] arr){
		int max = Integer.MIN_VALUE;
		for(int i=0; i<arr.length;i++){
			if(arr[i]>max){
				max=arr[i];
			}
		}
		return max;
	}
	public static int getArrayMin(int[] arr){
		int min=Integer.MAX_VALUE;
		for(int i = 0; i<arr.length;i++){
			if(arr[i]<min){
				min=arr[i];
			}
		}
		return min;
	}


	public static void main(String args[]) {
		// Your code goes below here
		int[] array = new int[100];
		for(int i = 0; i<array.length;i++){
			array[i]=(int)(Math.random()*100)+1;
		}
		toStringArray(array);
		int arr =getArrayAverage(array);
		int ar =getArrayMax(array);
		int a= getArrayMin(array);
		System.out.println("The average of 100 random numbers is: " + arr);
		System.out.println("The maximum of 100 random numbers is: " + ar);
		System.out.println("The minimum of 100 random numbers is: " + a);





		
	}
}
