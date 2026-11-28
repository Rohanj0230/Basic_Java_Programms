package Day1;

public class Check_Number_Palindrome {
	
	
	public static void main(String[] args) {
		
		int no =121;
		int rev=0;
		int rem=0;
		int temp=no;
		
		while(no>0) {
			
			rem =no%10;
			rev=rev*10+rem;
			no=no/10;
			
		}
		
		
		if(temp==rev) {
			System.out.println("this no is palimdrom Number "+rev);
		}
		else {
			System.out.println("This is not Palimdrom number " +rev);
		}
		
	}

}
