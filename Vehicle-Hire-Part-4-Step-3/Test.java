import java.io.*;
import java.util.*;
public class Test
{
    String firstDate;
    String secondDate;
    public Test() throws FileNotFoundException 
    {
        ReservationSystem resSystem = new ReservationSystem();
        DateUtil date = new DateUtil();
        firstDate = "22-3-2024";
        secondDate = "25-3-2024";
        // Part1
        // Step 1 testing
         //resSystem.storeVehicle(new Vehicle("A1", "AA1", "iou*()&", "fORD"));
         //resSystem.storeVehicle(new Vehicle("A2", "AA2", "iou*()&", "fORD"));
         //resSystem.storeVehicle(new Vehicle("A3", "AA3", "iou*()&", "fORD"));
        
        //resSystem.printAllVehicles();
        
        //Step 2 & Step 3 & Step 4 testing
        
        //resSystem.readVehicleData();
        //resSystem.printAllVehicles();
        
        //part 2
        //step 1 testing
        //resSystem.readVehicleData();
        //resSystem.printAllVehicles();
        //step 4 testing
        //resSystem.readVehicleData();
        //resSystem.printAllVehicles();
        // step 5 testing
        //resSystem.readVehicleData();
        //resSystem.printAllVehicles();
        //part 3
        //step 1
        //Customer customer = new Customer();
        //customer.printDetails();
        //resSystem.storeCustomer(customer);
        //resSystem.printAllCustomers();
        //resSystem.readCustomerData();
        //resSystem.printAllCustomers();
        //step 2
        //resSystem.writeCustomerData();
        //resSystem.readCustomerData();
        //resSystem.printAllCustomers();
        //step 3
        //System.out.println(resSystem.generateCustomerID("AB-", 6))
        //resSystem.readCustomerData();
        //resSystem.printAllCustomers()
        //step 4
        //resSystem.readCustomerData();
        //resSystem.printAllCustomers()
        //step 5
        //resSystem.getVehicle("TF-67358")
        //resSystem.getCustomer("AB-939744")
        //part 4
        
        // step 1 testing
        // Date initDate = date.convertStringToDate(firstDate);
        // Date finalDate = date.convertStringToDate(secondDate);
        
        // int dayNum = date.daysBetween(initDate, finalDate);
        // System.out.println(dayNum);
        
        //step 2 testing
        
        //VehicleReservation reservation = new VehicleReservation("000023","TF-693462","AB-982450","22-3-2024",5);
        //resSystem.storeVehicleReservation(reservation);
        //resSystem.printAllVehicleReservations();
        
        //System.out.println(resSystem.generateReservationNo());
        //resSystem.getVehicleReservation("000023").printDetails();
        
        // resSystem.readCustomerData();
        // resSystem.readVehicleData();
        // resSystem.makeVehicleReservation("AB-685246","TF-63403","10-2-2025",6);
        
        // resSystem.writeVehicleReservationData("reservation_data.txt");
        // resSystem.readVehicleReservationData();
        // resSystem.printAllVehicleReservations();
        
        // step 3 testing
        
        // resSystem.storeVehicleReservation(reservation);
        // resSystem.printDiaryEntries("20-3-2024","30-3-2024");
        
        // resSystem.deleteVehicleReservation("000023");
        // resSystem.printAllVehicleReservations();
        // resSystem.printDiaryEntries("20-3-2024","30-3-2024");
        
        // resSystem.makeVehicleReservation("AB-685246","TF-63403","23-3-2024",6);
        // resSystem.makeVehicleReservation("AB-685246","TF-63403","22-3-2025",6);
        // should give false
        // resSystem.makeVehicleReservation("AB-685246","TF-63403","14-5-2025",6);
    }

    
}