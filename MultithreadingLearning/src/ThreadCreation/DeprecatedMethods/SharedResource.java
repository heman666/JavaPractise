package ThreadCreation.DeprecatedMethods;

public class SharedResource {
   public synchronized void produce(){
       System.out.println("Lock Aquired!");
       try{
           Thread.sleep(8000);
       }catch (Exception e){

       }
       System.out.println("Lock Released");
   }
}
