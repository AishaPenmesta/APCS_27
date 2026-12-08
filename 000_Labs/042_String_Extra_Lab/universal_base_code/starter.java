/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a scentence: ");
        String scentence = sc.nextLine();
		for(int i = 0; i<scentence.length+1;i++){
			scentence.substring(scentence.indexOf(0),scentence.indexOf("")+1)
		}

		
	}
}
