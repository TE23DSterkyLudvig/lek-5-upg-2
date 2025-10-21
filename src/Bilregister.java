import java.util.ArrayList;

public class Bilregister {
    private ArrayList <Bil> register;


    public Bilregister()
    {
        this.register = new ArrayList<Bil>();
    }

    public Bil hittaBil (String registreringnummer)
    {
        if(registreringnummer == null || registreringnummer.trim().isEmpty())
        {
            throw new IllegalArgumentException("Tom");
        }
        for (int index = 0; index < this.register.size(); index++) {
            if (this.register.get(index).getRegistreringsnummer().equalsIgnoreCase(registreringnummer))
            {
                System.out.println("Hittad:" + registreringnummer);
                return this.register.get(index);
            }
         
        }
         return null;
    }

    public Bil läggTillBil (Bil bil)
    {
        if (register.contains(bil)){
            throw new IllegalArgumentException("Finns redan");
        }
        this.register.add(bil);
        return bil;
    }

    public Bil taBortBil (String registreringnummer)
    {
        if(registreringnummer == null || registreringnummer.trim().isEmpty())
        {
            throw new IllegalArgumentException("Tom");
        }
        for (int index = 0; index < this.register.size(); index++) {
            if (this.register.get(index).getRegistreringsnummer().equalsIgnoreCase(registreringnummer))
            {
                System.out.println("tar bort:" + registreringnummer);
                this.register.remove(index);
                return this.register.get(index);
            }
         
        }
         return null;
    }

    @Override
    public String toString()
    {
        return "Register:" + this.register.get(1);


    }
    



}
