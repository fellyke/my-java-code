public class mycode{
     
     public static void main(String[] args){
      //print statement
        System.out.println("hello world");
        //variables
        String Myname = "felix "; 

        System.out.println(Myname);

         int Myage = 22;

        System.out.println(Myage);
  //if statement
        int weather= 70;

        if (weather<=20){
          System.out.println("it is cold outside");
          
        }else{
         System.out.println("it is very hot outside");
        }
  //while loop
        int i = 0;
         while (i<10){
            System.out.println(i);
            i++;
            //countdown
            int countdown = 1;
            while(countdown>0){
               System.out.println(countdown);
               countdown--;
            }
         }
         //while loop with if statement
         int dice =0;

         while(dice<=6){
            if(dice<6){
            System.out.println("no yaxxy");
         }else{
            System.out.println("yaxxy");
         }
          dice = dice + 1;
         }
    //try catch block
       try {
            int result = 10 / 0;
        } catch (Exception e) {
            System.out.println("Error occurred");
        }
          }
         
}