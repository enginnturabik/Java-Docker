abstract class Animal{
    abstract void sound();
}

class Dog extends Animal{
    @Override
void sound()
{
    System.out.println("hav! :)");
}
}

public class Main {
    public static void main(String[] args)
    {
        Dog tommy =new Dog();
        tommy.sound();
    }
}