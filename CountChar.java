package Sample_Java_Programs;

public class CountChar {

	public static void main(String[] args) {
   
		String str = "Automation";
		char chr = 'o';
		int count = 0;
		
		for (int i=0; i<str.length(); i++) 
		{
			if(str.charAt(i) == chr)
			
			count++;
			
		
	}
		System.out.println("Count:"+count);

}
}