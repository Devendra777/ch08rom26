class Swiggy {
	
	  

     public static int search(String item){
	 	 System.out.println("search started");
		 // local 
		  int price = 0;
          // "Pizza" == 
         if(item == "Burger"){
			  price = 99;
	           // Pizza == Pizza
		 }else if(item == "Pizza"){
			 price = 129;
			 }	
          else if(item == "Veg Biryani"){
			  price = 224;
		  }	
		 else if(item == "Paneer Sandwich"){
			 price = 55;
		 }else if(item == "Chicken Kabab"){
			   price = 155;
		 }else {
			 System.out.println(item  + " not found.. ");
		 }
		
   
	System.out.println("search ended");
	
	   return price;
	 }
	 
	 
	 public static int search(String item , int quantity){
		 
		  System.out.println("search started");
		 // local 
		  int price = 0;
          // "Pizza" == 
         if(item == "Burger"){
			  price = 99 * quantity;
	           // Pizza == Pizza
		 }else if(item == "Pizza"){
			 price = 129 * quantity;
			 }	
          else if(item == "Veg Biryani"){
			  price = 224 * quantity;
		  }	
		 else if(item == "Paneer Sandwich"){
			 price = 55 * quantity;
		 }else if(item == "Chicken Kabab"){
			   price = 155 * quantity;
		 }else {
			 System.out.println(item  + " not found.. ");
		 }
		
   
	System.out.println("search ended");
	
	   return price;
		 
		 
		 
	 }

	 
	public static void main(String food[]){
	 System.out.println("main started");
	 
	 // local variable 
	 String  anyThing = "Paneer Sandwich";
	
	  int   price  =  search(anyThing);
	   System.out.println("The Price  of " + anyThing +" is "+ price);
		
		
		
		int priceWithQuantity          =  search(anyThing , 4);
		 System.out.println("The Price  of " + anyThing +" is "+ priceWithQuantity);
			 System.out.println("main ended");
	 
	 }


}