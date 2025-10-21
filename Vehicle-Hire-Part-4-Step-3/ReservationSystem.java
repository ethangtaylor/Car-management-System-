import java.util.*;
import java.io.*;
import java.awt.*;
import java.util.List;
/**
 * Write a description of class ReservationSystem here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ReservationSystem
{
    // instance variables - replace the example below with your own
    //private ArrayList<Vehicle> vehicleList;
    //private ArrayList<Customer> customerList; 
    private Map<String,Vehicle> vehicleMap;
    private Map<String,Customer> customerMap;
    private Map<String,VehicleReservation> reserveMap;
    private HashSet<String> IdList;
    private String storedFilePath;
    private String activeReservationNo;
    private Diary diary;
    private DateUtil dateUtil;
    /**
     * Constructor for objects of class ReservationSystem
     */
    public ReservationSystem()
    {
        vehicleMap = new HashMap<String,Vehicle>();
        customerMap = new HashMap<String,Customer>();
        reserveMap = new HashMap<String,VehicleReservation>();
        IdList = new HashSet<String>();
        storedFilePath = null;
        diary = new Diary();
        this.readCurrentReservationNo();
    }

    /**
     *
     */
    public void storeVehicle(Vehicle newVehicle)
    {
        vehicleMap.put(newVehicle.getVehID(),newVehicle);
    }
    
    /**
     *
     */
    public void storeCustomer(Customer newCustomer)
    {
        if(newCustomer.getCustomerID().equals("unknown"))
        {
            newCustomer.setCustomerID(generateCustomerID("AB-",6));
            System.out.println(newCustomer.getCustomerID());
        }
        customerMap.put(newCustomer.getCustomerID(),newCustomer);
    }
 
    /**
     * Returns Group
     */
    public void printAllVehicles()
    {
        for( Vehicle vehicle : vehicleMap.values())
            vehicle.printDetails();
    }
    /**
     * Returns Group
     */
    public void printAllVehicleReservations()
    {
        for( VehicleReservation vehicleReservation : reserveMap.values())
            vehicleReservation.printDetails();
    }
    
    /**
     * Returns Group
     */
    public void printAllCustomers()
    {
        for( Customer customer : customerMap.values())
            customer.printDetails();
    }
   
    /**
     *
     */
    public void readVehicleData()
    {
        String typeOfData = "";
        Frame frame = null;
        FileDialog fileSelector = new FileDialog(frame,"Open", FileDialog.LOAD);
        fileSelector.setVisible(true);
        String fullFilePath = fileSelector.getDirectory() + fileSelector.getFile();
        try
        {
            File file = new File(fullFilePath);
            Scanner scanner = new Scanner(file);
            scanner.useDelimiter("\n");
            while(scanner.hasNext())
            {
                String lineOfText = scanner.next().trim();
                if (lineOfText.startsWith("["))
                {
                    System.out.println("reassign");
                    typeOfData = lineOfText.trim();
                    System.out.println(typeOfData);
                }
                else if (!lineOfText.isEmpty() && !lineOfText.startsWith("//") )
                {
                    Scanner textScanner = new Scanner(lineOfText);
                    textScanner.useDelimiter(",");
                    if (typeOfData.equals("[Car data]"))
                    {
                        System.out.println("Car");
                        Car aCar = new Car();
                        aCar.readData(textScanner);
                        this.storeVehicle(aCar);
                    }
                    else if(typeOfData.equals("[van data]"))
                    {
                        System.out.println("Van");
                       Van aVan = new Van();
                       aVan.readData(textScanner);
                       this.storeVehicle(aVan); 
                    }
                    else if(typeOfData.equals("[Truck data]"))
                    {
                        System.out.println("Truck");
                       Truck aTruck = new Truck();
                       aTruck.readData(textScanner);
                       this.storeVehicle(aTruck); 
                    }
                    
                }
               
            }
            scanner.close();
        }
        catch(FileNotFoundException e)
        {
            System.err.println("FileNotFoundException" + e.getMessage());
        }
    }
    
    public void readCustomerData()
    {
        Frame frame = null;
        FileDialog fileSelector = new FileDialog(frame,"Open", FileDialog.LOAD);
        fileSelector.setVisible(true);
        String fullFilePath = fileSelector.getDirectory() + fileSelector.getFile();
        try
        {
            File file = new File(fullFilePath);
            Scanner scanner = new Scanner(file);
            scanner.useDelimiter("\n");
            while(scanner.hasNext())
            {
                String lineOfText = scanner.next().trim();
                if (!lineOfText.isEmpty() && !lineOfText.startsWith("//"))
                {
                    Scanner textScanner = new Scanner(lineOfText);
                    textScanner.useDelimiter(",");
                    Customer aCustomer = new Customer();
                    aCustomer.readData(textScanner);
                    this.storeCustomer(aCustomer);
                }
               
            }
            scanner.close();
            this.writeCustomerData(file.getName());
        }
        catch(FileNotFoundException e)
        {
            System.err.println("FileNotFoundException" + e.getMessage());
        }
    }
   
    public void writeCustomerData(String fileName)
    throws FileNotFoundException
    {
        PrintWriter pWriter = new PrintWriter(fileName);
        for(Customer customer : customerMap.values())
        {
            String lineOfOutput = customer.getCustomerID() + ", " + customer.getSurname() + ", " + customer.getFirstName() + ", " + customer.getOtherInitials() + ", " + customer.getTitle();
            pWriter.println(lineOfOutput);
        }
        pWriter.close();
    }
    public void readIdData()
    {
        Frame frame = null;
        FileDialog fileSelector = new FileDialog(frame,"Open", FileDialog.LOAD);
        fileSelector.setVisible(true);
        String fullFilePath = fileSelector.getDirectory() + fileSelector.getFile();
        try
        {
            File file = new File(fullFilePath);
            Scanner scanner = new Scanner(file);
            scanner.useDelimiter("\n");
            while(scanner.hasNext())
            {
                String lineOfText = scanner.next().trim();
                if (!lineOfText.isEmpty())
                {
                    IdList.add(lineOfText);
                }
            }
            scanner.close();
        }
        catch(FileNotFoundException e)
        {
            System.err.println("FileNotFoundException" + e.getMessage());
        }
    }
    public void writeIdData(File idFile, String custID) throws FileNotFoundException
    {
        PrintWriter idWriter = new PrintWriter(new FileOutputStream(idFile.getName(),true));
        idWriter.println(custID);
        idWriter.close();
    }
    public String getFilePath()
    {
        Frame frame = null;
        FileDialog fileSelector = new FileDialog(frame,"Open", FileDialog.LOAD);
        fileSelector.setVisible(true);
        String fullFilePath = fileSelector.getDirectory() + fileSelector.getFile();
        return fullFilePath;
    }
    public String generateCustomerID(String prefix,int num)
    {
        Random random = new Random();
        String numString = "";
        String finalString = "";
        while(IdList.contains(finalString) || finalString.isEmpty())
        {
            for (int i = 0; i < num; i++)
            {
                int digit = random.nextInt(10);
                numString += Integer.toString(digit);
            }
            finalString = prefix + numString;
        }
        IdList.add(finalString);
        if(storedFilePath == null)
        {
            storedFilePath = getFilePath();
        }
        File file = new File(storedFilePath);
        try
        {
            this.writeIdData(file,finalString);
            return finalString;
        }catch(FileNotFoundException e){
            System.err.println("FileNotFoundException" + e.getMessage());
        }
        return finalString;
    }
    
    public Vehicle getVehicle(String VehicleIdentification)
    {
        return vehicleMap.get(VehicleIdentification);
    }
    
    public Customer getCustomer(String CustomerIdentification)
    {
        return customerMap.get(CustomerIdentification);
    }
    
    public VehicleReservation getVehicleReservation(String ReservationNo)
    {
        return reserveMap.get(ReservationNo);
    }
    
    public void storeVehicleReservation(VehicleReservation reservation)
    {
        diary.addReservation(reservation);
        reserveMap.put(reservation.getReservationNo(), reservation);
    }
    
    public void readCurrentReservationNo()
    {
        String reserveNoLocation = getFilePath();
        File reserveFile = new File(reserveNoLocation);
        try
        {
            Scanner noScanner = new Scanner(reserveFile);
            activeReservationNo = noScanner.next().trim();
        }
        catch(FileNotFoundException e){
            System.err.println("FileNotFoundException" + e.getMessage());
        }
    }
    
    public String generateReservationNo()
    {
        int tempNumber = Integer.parseInt(activeReservationNo);
        tempNumber += 1;
        activeReservationNo = Integer.toString(tempNumber);
        while (activeReservationNo.length() <= 5)
        {
            activeReservationNo = "0" + activeReservationNo;
        }
        return activeReservationNo;
    }
    
    public boolean makeVehicleReservation(String customerID, String vehID, String startDate, int noOfDays)
    {
        if(customerMap.containsKey(customerID) && vehicleMap.containsKey(vehID) && noOfDays > 0)
        {
            Date date = dateUtil.convertStringToDate(startDate);
            for(int i =0 ; i<=noOfDays;i++)
            {
                date = dateUtil.incrementDate(date,i);
                if(diary.getReservations(date) != null)
                {
                    for(VehicleReservation reserve : diary.getReservations(date))
                    {
                        if (reserve.getVehID().equals(vehID))
                        {
                            return false;
                        }
                    }
                }
            }
            String tempReservationNo = this.generateReservationNo();
            VehicleReservation aVehicleReservation = new VehicleReservation(tempReservationNo,vehID,customerID,startDate,noOfDays);
            this.storeVehicleReservation(aVehicleReservation);
            return true;
        }else{
            return false;
        }
    }
    
    public void writeVehicleReservationData (String fileName)
    throws FileNotFoundException
    {
        PrintWriter vWriter = new PrintWriter(fileName);
        for(VehicleReservation reserve : reserveMap.values())
        {
            String lineOfOutput = reserve.getReservationNo() + ", " + reserve.getVehID() + ", " + reserve.getCustomerID() + ", " + reserve.getStringStartDate() + ", " + reserve.getNoOfDays();
            vWriter.println(lineOfOutput);
        }
        vWriter.close();
    }
    
    public void readVehicleReservationData()
    {
        Frame frame = null;
        FileDialog fileSelector = new FileDialog(frame,"Open", FileDialog.LOAD);
        fileSelector.setVisible(true);
        String fullFilePath = fileSelector.getDirectory() + fileSelector.getFile();
        try
        {
            File file = new File(fullFilePath);
            Scanner scanner = new Scanner(file);
            scanner.useDelimiter("\n");
            while(scanner.hasNext())
            {
                String lineOfText = scanner.next().trim();
                if (!lineOfText.isEmpty() && !lineOfText.startsWith("//"))
                {
                    Scanner textScanner = new Scanner(lineOfText);
                    textScanner.useDelimiter(" ");
                    VehicleReservation aReservation = new VehicleReservation();
                    aReservation.readData(textScanner);
                    this.storeVehicleReservation(aReservation);
                }
            }
            scanner.close();
        }
        catch(FileNotFoundException e)
        {
            System.err.println("FileNotFoundException" + e.getMessage());
        }
    } 
    
    public void deleteVehicleReservation(String resNo)
    {
        diary.deleteReservation(reserveMap.get(resNo));
        reserveMap.remove(resNo);
    }
    
    public void printDiaryEntries(String startDate ,String endDate)
    {
        
        diary.printEntries(dateUtil.convertStringToDate(startDate),dateUtil.convertStringToDate(endDate));
    }
}