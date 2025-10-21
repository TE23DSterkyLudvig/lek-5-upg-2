

public class App {
    public static void main(String[] args) throws Exception {
        
      Bil bil1 = new Bil("volvo","v80", "abc123", 1996, 0);

      System.out.println(bil1);

      bil1.hastighetÖkning(50);

      bil1.bromsa(20);

      try 
      {
        bil1.hastighetÖkning(-10);
      } 
      catch (IllegalArgumentException e) 
      {
        System.out.println("Fel, Hastighetsökning kan inte vara negativ. "  + -10);
      }



      Bilregister register = new Bilregister();

      register.läggTillBil(new Bil("volvo", "v80", "abc123", 1923, 0));
      register.läggTillBil(new Bil("audi", "sopp", "abc124", 1932, 0));
      register.läggTillBil(new Bil("bmv", "mos", "abc125", 1943, 0));

      System.out.println(register.toString());

      register.taBortBil("abc125");

      try 
      {
        register.läggTillBil(new Bil("bmv", "mos", "abc125", 1943, 0));
      } catch (IllegalArgumentException e) 
      {
        System.out.println("går inte");
      }
      
}


}
