public class Bil {
    private String märke;
    private String modell;
    private String registreringsnummer; 
    private int årsmodell;
    private int hastighet;

    public Bil (String märke, String modell, String registreringsnummer, int årsmodell, int hastighet)
    {
        if(märke == null || märke.trim().isEmpty())
        {
            throw new IllegalArgumentException ("Märke får inte vara tom");
        }
        if(modell == null || modell.trim().isEmpty())
        {
            throw new IllegalArgumentException ("modell får inte vara tom");
        }
        if(registreringsnummer == null || registreringsnummer.trim().isEmpty())
        {
            throw new IllegalArgumentException ("registreringsnummer får inte vara tom");
        }
        if(årsmodell < 1860 || årsmodell > 2025)
        {
            throw new IllegalArgumentException("Högre är 2025 eller mindre än 1860");
        }
        
        this.märke = märke;
        this.modell = modell;
        this.registreringsnummer = registreringsnummer;
        this.årsmodell = årsmodell;
        this.hastighet = 0;
    }

    public String getRegistreringsnummer() 
    {
        return registreringsnummer;
    }

    public int gethastighet() 
    {
        return hastighet;
    }

    public String getModell()
    {
        return modell;
    }

    public int getÅrsmodell()
    {
        return årsmodell;
    }


    public String setModell(String modell)
    {
        if(modell == null || modell.trim().isEmpty())
        {
            throw new IllegalArgumentException("Värde kan inte vara tomt.");
        }
        this.modell = modell;
        return modell;
    }

    public int hastighetÖkning(int hastighetÖkning)
    {
        if(hastighetÖkning <= 0)
        {
            throw new IllegalArgumentException("hastighetsökning kan inte vara 0 eller mindre.");
        }
        hastighet += hastighetÖkning;
        System.out.println("Hastighet är nu " + hastighet);
        return hastighet;
    }
    public int bromsa(int bromsning)
    {
        if(bromsning <= 0)
        {
            throw new IllegalArgumentException("Bromsing kan inte vara 0 eller under");
        }
        if(bromsning > hastighet)
        {
            throw new IllegalArgumentException("Bromsning är större än Hastighet.");
        }
        hastighet -= bromsning;
        System.out.println("Efter bromsning är hastighet: "  + hastighet);
        return hastighet;
    }


    @Override
    public String toString(){
        return "registreringsnummer:" + registreringsnummer +
                " bilmärke:" + märke + 
                " modell:" + modell + 
                " årsmodell:" + årsmodell
                    ;
    }
}
