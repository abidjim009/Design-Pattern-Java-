class email{
    String sender;
    Boolean isSpam;
    Boolean hasVirus;

    public email(String sender, boolean isSpam, boolean hasVirus){
        this.hasVirus = hasVirus;
        this.isSpam = isSpam;
        this.sender = sender;
    }
}
interface EmailFilter{
    void setNext(EmailFilter emailFilter);
    void handle(email request);
}
abstract class BEH implements EmailFilter{
    protected EmailFilter next;

    public void setNext(EmailFilter next){
        this.next = next;
    }
    public void forward(email request){
        if(next != null){
            System.out.println("Email send");
        }
    }
}
class SpamFilter extends BEH{

    public void handle(email request){
        if(request.isSpam){
            System.out.println("Email go to spam");
        }else{
            System.out.println("Not to fo spam");
        }
    }
}
class VirusScanner extends  BEH{

    public void handle(email request){
        if(request.hasVirus){
            System.out.println("virus dicted");
        }else{
            System.out.println("Not have virus");
        }
    }
}
public class chaindemo2 {
    // Section i
    public static void main(String[] args) {

        // Create handlers
        EmailFilter SF = new SpamFilter();
        EmailFilter VS = new VirusScanner();

        // Set chain
        SF.setNext(VS);

        // Create email requests
        email em1 = new email("alice@example.com", false, false);
        email em2 = new email("spam@example.com", true, false);
        email em3 = new email("bob@example.com", false, true);

        SF.handle(em1);
        SF.handle(em2);
        SF.handle(em3);
    }
}
