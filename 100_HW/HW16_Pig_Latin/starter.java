/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.Scanner;
class starter {
 public static int wordAmount(String sentence){
   int i =1;
      while(sentence.indexOf(" ")>-1){
      int indexSpace=sentence.indexOf(" ");
      sentence=sentence.substring(indexSpace+1);
      i++;
      }
      return i;
   }
 public static String[] splitWords(String sentence){
   String[]words=new String[wordAmount(sentence)];
   int i=0;
      while(sentence.indexOf(" ")>-1){
      int indexSpace=sentence.indexOf(" ");
      words[i] = sentence.substring(0,indexSpace);
      sentence=sentence.substring(indexSpace+1);
      i++;
      }
      words[i]=sentence;
     return words;
 }
 public static String pigConverter(String Word){
if((Word.length()>=2)&& ((Word.substring(0,2).equals())
 }


	public static void main(String args[]) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Please enter a sentence: ");
      String sentence = sc.nextLine();
	System.out.println(wordAmount(sentence));
   String[] words = splitWords(sentence);
   for(int i=0;i<words.length;i++){
      String wordsCreated=words[i];
   }
	}
}
