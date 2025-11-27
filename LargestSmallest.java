package Sample_Java_Programs;

public class LargestSmallest {
	
	public static void main(String[] args) {
		
		int[] arr = {10, 20,5, 25, 2};
		
		int largest = arr[0];
		int smallest = arr[0];
		
		for(int num: arr)
		{
		
		
		   if(num > largest)
			   largest = num;
		  
		
		if(num < smallest)
			
			smallest = num;
	}
 
		System.out.println("Largest:" +largest);
		System.out.println("smallest:" +smallest);
}
}