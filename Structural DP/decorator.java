interface TestDisplay{
    void display(String Text);
}
class Plaintext implements TestDisplay{

    public void display(String Text){
        System.out.println("The text is normal," + Text);
    }
}
abstract class testDecorator implements TestDisplay{
    protected TestDisplay testDisplay;

    public testDecorator(TestDisplay testDisplay){
        this.testDisplay= testDisplay;
    }
}
class SerifFont extends testDecorator{
    public SerifFont(TestDisplay testDisplay){
        super(testDisplay);
    }
    public void display(String Text){
        System.out.println("This text is Serifrot");
        testDisplay.display(Text);
    }
}
class Monospacefront extends testDecorator{
    public Monospacefront(TestDisplay testDisplay){
        super(testDisplay);
    }
    public void display(String Text){
        System.out.println("Test under monospaceafront");
        testDisplay.display(Text);
    }

}
public class decoratordemoL {
    public static void main(String[] args) {
        TestDisplay TD1 = new Monospacefront(new SerifFont(new Plaintext()));

        TD1.display("Jimu from plain text");
    }
}
