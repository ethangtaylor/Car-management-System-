import java.util.*;
/**
 * Write a description of class Truck here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Truck extends Commercial
{
    // instance variables - replace the example below with your own
    private ArrayList<String> attributes;

    /**
     * Constructor for objects of class Truck
     */
    public Truck()
    {
        this.attributes = new ArrayList<String>();
    }
    /**
     * 
     */
    public void printDetails()
    {
        super.printDetails();
        for (String attribute : this.attributes)
        {
            System.out.println(attribute);
        }
    }
    
    public void readData(Scanner scanner)
    {
          super.readData(scanner);
          while (scanner.hasNext())
          {
              this.attributes.add(scanner.next().trim());
          }
    }
}
