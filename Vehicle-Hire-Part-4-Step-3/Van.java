import java.util.*;
/**
 * Write a description of class Van here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Van extends Commercial
{
    // instance variables - replace the example below with your own
    private double loadVolume;
    private boolean slidingSideDoor;
    
    /**
     * Constructor for objects of class Van
     */
    public Van()
    {
        // initialise instance variables
        loadVolume = 0.0;
        slidingSideDoor = false;
    }
    
    /**
     * 
     */
    public void printDetails()
    {
        super.printDetails();
        System.out.println("Volume:");
        if(slidingSideDoor)
        {
            System.out.println("Air conditioning/Climate Control: Yes");
        }
        else{
            System.out.println("Air conditioning/Climate Control: No");
        }
    }
    
    public void readData(Scanner scanner)
    {
          super.readData(scanner);
          loadVolume = Double.parseDouble(scanner.next().trim());
          slidingSideDoor = Boolean.parseBoolean(scanner.next().trim());
    }
}

