class HeadSet {
 
   //
     static boolean   isConnected ;

	   static  int    maxVolume = 7;
		static		int  currentVolume ; 
		static		int   minVolume ; 
  
       public static   void  onOrOff(){
		     
      
			     // false == false
			   if(isConnected == false){
			        isConnected = true;
					System.out.println("HeadSet is connected..."+ isConnected);
			   }
			   else if(isConnected == true) {
			            isConnected = false;
						System.out.println("HeadSet is dis-connected..." + isConnected);
			   }
			   
			   return ;
			   }
			   
			   
			   
			public static  void  increaseVolume(){
         
		     if(isConnected == true){  
			 
                      if(currentVolume < maxVolume){
						  
						      currentVolume   =  currentVolume + 1 ;
                        System.out.println("The current volume is "+ currentVolume);							  
					  }else {
						  System.out.println("Max volume reached....");
						  
					  }		 				   
			 }else {
				 System.out.println("Gubeee... turn On the headset first....");
			 }
			}
			   
			   
			   public static void decreaseVolume(){
				   
				   
			   }
			   
			   
			   
			   public static void main(String boat[]){
				   System.out.println("main started");
				   
				    System.out.println(isConnected);
			           onOrOff();
					   increaseVolume();
					   increaseVolume();
					   increaseVolume();
					    increaseVolume();
						  onOrOff();
						 
					  // onOrOff();
				   
					// onOrOff();
					
				   System.out.println("main ended");
			   }

          



}