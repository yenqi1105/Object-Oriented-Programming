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
public class BusinessTicket extends Ticket {
    private boolean priorityPass = true;
    private boolean freeDrinks = true;
 
 
    //constructor
    public BusinessTicket(){}
    public BusinessTicket(boolean priorityPass, boolean freeDrinks) {
        this.priorityPass = priorityPass;
        this.freeDrinks = freeDrinks;
    }
    public BusinessTicket(double unitPrice, int seatNo, boolean seatAvailability, boolean priorityPass, boolean freeDrinks) {
        super(unitPrice, seatNo, seatAvailability);
        this.priorityPass = priorityPass;
        this.freeDrinks = freeDrinks;
    }
 
 
 
    @Override
    public double calcUnitPrice(double duration) {
        double unitPrice = duration * Ticket.getFlightRate() * 3;
        this.setUnitPrice(unitPrice);
        return this.getUnitPrice();
    }
 
    @Override
    public void displayTicket(MyAir schedule, Customer customer) {
        System.out.println(" --------------------------------------------------------------- ");
        System.out.printf("|\t%-15s Business Class\t\tPriority Pass\t|", schedule.getCarrier());
        System.out.println("\n|---------------------------------------------------------------|");
        System.out.printf("|\tName: %-30s\t\t\t|", customer.getName());
        System.out.print("\n|\t\t\t\t\t\t\t\t|\n|\tFlight No: " + schedule.getFlightNo() + "\t"); 
        super.displayTicket(schedule, customer);
        System.out.println("\n|\tClass: Business Class\t\t\t\t\t|");
        System.out.printf("|\t\t\t\t\t\t\t\t|\n|\tFrom: %-15s\t To: %-21s\t|", schedule.getDeparture(), schedule.getDestination());
        System.out.printf("\n|\tDate: %-20s\t\t\t\t|", schedule.getDepartureTime());
        System.out.printf("\n|\tDuration: %-20s\t\t\t\t|", schedule.getDuration());
        System.out.printf("\n|\t\t\t\t\t\t\t\t|\n|\t\t %-20s\t\t\t\t|\n", schedule.checkGate());
        schedule.checkStaion();
        System.out.printf("|\t\t\t\t\t\t\t\t|\n|\t\t\t\t\t\t\t\t|\n| Notes: Free drinks are available\t\t\t\t|");
        System.out.println("\n --------------------------------------------------------------- ");
    }
 
    @Override
    public void displayTicket(AirAsia schedule, Customer customer) {
        System.out.println(" --------------------------------------------------------------- ");
        System.out.printf("|\t%-15s Business Class\t\tPriority Pass\t|", schedule.getCarrier());
        System.out.println("\n|---------------------------------------------------------------|");
        System.out.printf("|\tName: %-30s\t\t\t|", customer.getName());
        System.out.print("\n|\t\t\t\t\t\t\t\t|\n|\tFlight No: " + schedule.getFlightNo() + "\t"); 
        super.displayTicket(schedule, customer);
        System.out.println("\n|\tClass: Business Class\t\t\t\t\t|");
        System.out.printf("|\t\t\t\t\t\t\t\t|\n|\tFrom: %-15s\t To: %-21s\t|", schedule.getDeparture(), schedule.getDestination());
        System.out.printf("\n|\tDate: %-20s\t\t\t\t|", schedule.getDepartureTime());
        System.out.printf("\n|\tDuration: %-20s\t\t\t\t|", schedule.getDuration());
        System.out.printf("\n|\t\t %-20s\t\t\t\t|\n", schedule.checkGate());
        schedule.checkStaion();
        System.out.printf("|\t\t\t\t\t\t\t\t|\n|\t\t\t\t\t\t\t\t|\n| Notes: Free drinks are available\t\t\t\t|");
        System.out.println("\n --------------------------------------------------------------- ");
    }
 
    @Override
    public String toString() {
        return super.toString() + "\nPriority pass: " + priorityPass + "\nFree drinks: " + freeDrinks;
    }
 
 
 
    //getter and setter
    //priority pass
    public boolean isPriorityPass() {
        return priorityPass;
    }
    public void setPriorityPass(boolean priorityPass) {
        this.priorityPass = priorityPass;
    }
 
    //free drink
    public boolean isFreeDrinks() {
        return freeDrinks;
    }
    public void setFreeDrinks(boolean freeDrinks) {
        this.freeDrinks = freeDrinks;
    }
 
}


