import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
         boolean strength1=false;
        int count1=0;
        boolean strength2=false;
        int count2=0;
        boolean strength3=false;
        int count3=0;
        int countNone=0;
        for(int j =0; j<passwords.length;j++){
            strength1=false;
            strength2=false;
            strength3=false;
        if(passwords[j].length()>=8){
            strength1=true;
            count1++;
        }
        if(passwords[j].contains("!")||passwords[j].contains("@")||passwords[j].contains("#")||passwords[j].contains("$")||passwords[j].contains("%")||passwords[j].contains("^")||passwords[j].contains("&")||passwords[j].contains("*")){
            strength2=true;
            count2++;
        }
        if(strength1==true&&strength2==true){
        strength3=true;
        count3++;
        }
        if(strength1==false&&strength2==false&&strength3==false){
        countNone++;
        }
        }
            System.out.println("There are "+ count1+" passwords with strength of 8 or more characters." );

      
            System.out.println("There are "+ count2+" passwords with a special symbol." );
   
      
            System.out.println("There are "+ count3+" passwords with both strength 1 and 2." );
       
        
       
            System.out.println("There are "+ countNone+" passwords with no strength." );
      
	}
}
