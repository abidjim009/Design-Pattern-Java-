interface MassageState{
   void send(Contect contect);
   void reciveDelivery(Contect contect);
   String getStatus();
}
class TypingState implements MassageState{
   public void send(Contect context){
       System.out.println("Sending massage formto to");
       context.setState(new sentState());

   }
   public void reciveDelivery(Contect contect){
       System.out.println("Massge not recive");
   }
   public void getStatus(){
       return "Typing";
   }
}
class sentState implements MassageState{
   public void sent(Contect contect){
       System.out.println("Massage already send");
   }
   public void reciveDelivery(Contest contest){
       System.out.println("Delivery this massgae");
       contest.setState(new DeliveryState());
   }
   public void getStatus(){
       return "sent"
   }
}
class DeliveryState implements  MassageState{
   public void sent(Contect contect){
       System.out.println("");
   }
   public void reciveDelivery(contect contect){
       System.out.println("");
   }
   public void getStatus(){
       return "delivery"
   }

}
class Context{
   private MassageState state;
   private final String content;

   public Context(String content) {
       this.content = content;
       this.state = new TypingState();
       System.out.println("");
   }
   public void setState(MassageState newState){
       this.state= newState;
       System.out.println("Current state:" +state.getStatus());
   }
   public void sent(){
       System.out.println("");
       this.state.send(this);
   }
   public void revieDelivery(){
       System.out.println("");
       this.state.reciveDelivery(this);
   }
   public MassageState getStatus(){
       return state;
   }
}
public class statepattern1 {
   public static void main(String[] args) {

       MassageState m1 = new MassageState("ami kicu pari na");
       m1.getStatus();
       m1.send();
       m1.getStatus();
       m1.reciveDelivery();

   }
}
