interface Animal{
    void speak();
}

class Dog implements Animal{
    public void speak(){
        System.out.println("Dog says : Woof Woof !");
    }
}
class Cat implements Animal{
    public void speak(){
        System.out.println("Cat says : meow meow !");
    }
}
class Cow implements Animal{
    public void speak(){
        System.out.println("Cow says : Moo Moo !");
    }
}

class AnimalFactory{
    public Animal getAnimal(String animalType){
        if(animalType == null){
            return null;
        }
        if(animalType.equalsIgnoreCase("DOG")){
            return new Dog();
        }else if(animalType.equalsIgnoreCase("Cat")){
            return new Cat();
        }else if(animalType.equalsIgnoreCase("Cow")){
            return new Cow();
        }
        return null;
    }
}
public class AnimailFactoryDemo {
    public static void main(String[] args) {
        AnimalFactory factory = new AnimalFactory();
        Animal a1 = factory.getAnimal("Dog");
        a1.speak();

        Animal a2 = factory.getAnimal("Cat");
        a2.speak();

        Animal a3 = factory.getAnimal("Cow");
        a3.speak();

    }
}