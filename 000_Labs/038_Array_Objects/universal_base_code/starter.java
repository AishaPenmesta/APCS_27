/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Warrior[] warrior = new Warrior[100];
		Wizard[] wizard= new Wizard[100];
		for(int i=0;i<100;i++){
			warrior[i]= new Warrior();
			wizard[i]=new Wizard();
		}
		int warriorsLeft=100;
		int wizardsLeft=100;
		int wiz = 0;
		int war =0;
		while(wizardsLeft>0&&warriorsLeft>0){
			wizard[wiz].attack(warrior[war]);
			if(!warrior[war].isDead()){
				warrior[war].attack(wizard[wiz]);
			}
			if(warrior[war].isDead()){
				warriorsLeft--;
				war++;
			}
			if(wizard[wiz].isDead()){
				wizardsLeft--;
				wiz++;
			}
		}
		if(wizardsLeft>0&& warriorsLeft==0){
			System.out.println("Wizards won with "+ wizardsLeft+" left in their army.");
		}
		else if((wizardsLeft==0) && (warriorsLeft>0)){
			System.out.println("Warriors won with" + warriorsLeft+" left in their army.");
		}

	}
}
