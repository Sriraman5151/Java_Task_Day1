package Tasks;

public class Day1_Task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		  int count=0;
		  int count1=0;
		  int sum=0;
		  int sum1=0;
		 for(int i=1;i<=100;i++) 
		 {
		   if(i%2==0) {
			  sum=sum+i;
			 count++;
		   }
		   else if(i%2!=0) {
			   sum1=sum1+i;
			  count1++;
		   }
		 }
		  System.out.println("Count of even number:"+count);
		  System.out.println("Sum of even number:"+sum);
		  System.out.println("Count of odd number:"+count1);
		  System.out.println("Sum of odd number:"+sum1);
		  
	
	}

}
