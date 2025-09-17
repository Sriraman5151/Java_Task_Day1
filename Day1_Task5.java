package Tasks;
import java.util.*;
public class Day1_Task5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the String:");
		String a=sc.nextLine();
		
		for(int i=0;i<a.length();i++) {//s
			int count=0;
			for(int j=0;j<a.length();j++) {
				if((a.charAt(i))==(a.charAt(j))) 
					count++;
			}
		// if(a.charAt(i)!=(a.charAt(j)))
		System.out.println("The frequency of "+a.charAt(i)+" is"+count);
		}
		
	}

}
