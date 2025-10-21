import java.util.*;
/**
 * Write a description of class Car here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Car extends Vehicle
{
    // instance variables - replace the example below with your own
    private int noOfDoors;
    private int noOfSeats;
    private String bodyType;

    /**
     * Constructor for objects of class Car
     */
    public Car()
    {
        // initialise instance variables
        noOfDoors = 0;
        noOfSeats = 0;
        bodyType = null;
    }

    /**
     * 
     */
    public void printDetails()
    {
        super.printDetails();
        System.out.println("Number Of Doors: " + noOfDoors);
        System.out.println("Number Of Seats: " + noOfSeats);
    }
    
    public void readData(Scanner scanner)
    {
          super.readData(scanner);
          bodyType = scanner.next().trim();
          noOfDoors = Integer.parseInt(scanner.next().trim());
          noOfSeats = Integer.parseInt(scanner.next().trim());
    }
}
