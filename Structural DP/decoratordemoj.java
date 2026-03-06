interface TestCraft{
    String render();
}
class PlainText implements TestCraft{
    private String Contest;

    public PlainText(String Contest){
        this.Contest= Contest;
    }
    public String render(){
        return Contest;
    }
}
class TestDecorator implements TestCraft{
    protected TestCraft testCraft;

    public TestDecorator(TestCraft testCraft){
        this.testCraft = testCraft;
    }
    public String render(){
        return testCraft.render();
    }
}
class Bold extends TestDecorator{

    public Bold(TestCraft testCraft){
        super(testCraft);
    }
    public String render(){
        return "<b" +testCraft.render();
    }

}
class Italic extends TestDecorator{
    public Italic(TestCraft testCraft){
        super(testCraft);
    }
    public String render(){
        return testCraft.render();
    }
}
public class decoratordemoj {
    public static void main(String[] args) {
        TestCraft Tc= new Bold(new Italic(new PlainText("Jim")));

        System.out.println(Tc.render());
    }
}
