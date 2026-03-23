public class Singleton1 {
   private static Singleton1 Singleton1_instance;

   private Singleton1() {}

   public static Singleton1 getInstanceSingleton1() {
      if (Singleton1_instance == null) {
         Singleton1_instance = new Singleton1();
      }

      return Singleton1_instance;
   }


    public static void main(String[] args)
    { 
        Singleton1 s1 = Singleton1.getInstanceSingleton1();
        Singleton1 s2 =Singleton1.getInstanceSingleton1();
    
            
            System.out.println(s1);
            System.out.println(s2);
            System.out.println(s1==s2);
        
    }
}