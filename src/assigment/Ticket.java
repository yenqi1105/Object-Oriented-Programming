/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package assigment;

/**
 *
 * @author Lim Yen Qi
 */
public class Ticket {
    private static double flightRate = 200;
    private double unitPrice;
    private int seatNo;
    private boolean seatAvailability = true;
 
    //constructors
    public Ticket(){}
    public Ticket(double unitPrice, int seatNo, boolean seatAvailability) {
        this.unitPrice = unitPrice;
        this.seatNo = seatNo;
        this.seatAvailability = seatAvailability;
    }
 
 
 
    //method to calculate the unit price of the ticket
    public double calcUnitPrice(double duration) {
        this.unitPrice = duration * Ticket.flightRate;
        return this.unitPrice;
    }
    
    //method to display the ticket
    public void displayTicket(MyAir schedule, Customer customer) {
        System.out.printf("Seat No: %3d\t\t\t|", this.seatNo);
    }
 
    public void displayTicket(AirAsia schedule, Customer customer) {
        System.out.printf("Seat No: %3d\t\t\t|", this.seatNo);
    }
    
    @Override
    public String toString() {
        return "Seat number: " + seatNo + "\nUnit Price: RM" + unitPrice;
    }
    
 
 
 
 
 
    //getters and setters
    //flight rate
    public static double getFlightRate() {
        return flightRate;
    }
    public static void setFlightRate(double flightRate) {
        Ticket.flightRate = flightRate;
    }
 
    //unit price
    public double getUnitPrice() {
        return unitPrice;
    }
    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }
 
    //seat no
    public int getSeatNo() {
        return seatNo;
    }
    public void setSeatNo(int seatNo) {
        this.seatNo = seatNo;
    }
 
    //seat availability
    public boolean isSeatAvailability() {
        return seatAvailability;
    }
    public void setSeatAvailability(boolean seatAvailability) {
        this.seatAvailability = seatAvailability;
    }
    
 
}


