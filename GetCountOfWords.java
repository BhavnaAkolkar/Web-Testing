package Sample_Java_Programs;

public class GetCountOfWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String words = "India is a country India is a great country";
		
        // Convert entire sentence to lowercase (optional)
        words=words.toLowerCase();
        
        // Split by space → convert sentence into array of words

		String [] arr = words.split(" ");
		
        // Using HashMap to store word → count
      java.util.HashMap<String	, Integer> map = new java.util.HashMap<>();
      
      for(String w:arr)
      {
    	  	if(map.containsKey(w))
    	  		
    	  	{
    	  		map.put(w, map.get(w) +1 );   // increment count	
    	  		
    	  	}
    	  	else
    	  	{
    	  		map.put(w,1);       // first time word appears
    	  	}
      }
    	  	for	(String key : map.keySet())
    	  	{
    	  		System.out.println(key + " : "  +map.get(key));
    	  	}
      }
        
	
	
	}


