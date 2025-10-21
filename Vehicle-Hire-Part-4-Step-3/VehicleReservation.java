import java.util.*;
/**
 * Write a description of class VehicleReservation here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VehicleReservation
{
    // instance variables - replace the example below with your own
    private String reservationNo;
    private String vehID;
    private String customerID;
    private Date startDate;
    private int noOfDays;
    private DateUtil dateUtil;
    /**
     * Constructor for objects of class VehicleReservation
     */
    public VehicleReservation(String initResNo, String initVehID, String initCustID, String initStartDate, int initNoOfDays)
    {
         this.reservationNo = initResNo;
         this.vehID = initVehID;
         this.customerID = initCustID;
         this.startDate = dateUtil.convertStringToDate(initStartDate);
         this.noOfDays = initNoOfDays;
    }
    
    public VehicleReservation()
    {
        
    }

    /**
     * accessor for reservation number
     */
    public String getReservationNo()
    {
        return reservationNo;
    }
    
    /**
     *  accessor for vehicle ID
     */
    public String getVehID()
    {
        return vehID;
    }
    
    /**
     * accessor for customerID
     */
    public String getCustomerID()
    {
        return customerID;
    }
    
    /**
     * accessor for startDate
     */
    public Date getStartDate()
    {
        return startDate;
    }
    
    /**
     * accessor for noOfDays
     */
    public int getNoOfDays()
    {
        return noOfDays;
    }
    
    public void printDetails()
    {
        System.out.println("Reservation Number: " + reservationNo + " Vehicle ID: " + vehID);
        System.out.println("Customer ID: " + customerID + " Starting Date" + dateUtil.convertDateToShortString(startDate));
        System.out.println("Length of Reservation: " + Integer.toString(noOfDays) + " days.");
    }
    
    public String getStringStartDate()
    {
        return dateUtil.convertDateToShortString(startDate);
    }
    
    public void readData(Scanner scanner)
    {
        reservationNo = scanner.next().trim();
        vehID = scanner.next().trim();
        customerID = scanner.next().trim();
        startDate = dateUtil.convertStringToDate(scanner.next().trim());
        noOfDays = Integer.parseInt(scanner.next().trim());
    }
    
    
}
