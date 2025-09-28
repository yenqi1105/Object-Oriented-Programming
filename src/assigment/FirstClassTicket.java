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
public class FirstClassTicket extends Ticket {
    private boolean freeVipLoungeAccess = true;
    private boolean priorityPass = true;
    private boolean freeAlcoholicDrinks = true;
 
 
    //constructor
    public FirstClassTicket(){}
    public FirstClassTicket(boolean freeVipLoungeAccess, boolean priorityPass, boolean freeAlcoholicDrinks) {
        this.freeVipLoungeAccess = freeVipLoungeAccess;
        this.priorityPass = priorityPass;
        this.freeAlcoholicDrinks = freeAlcoholicDrinks;
    }
    public FirstClassTicket(double unitPrice, int seatNo, boolean seatAvailability, boolean freeVipLoungeAccess, boolean priorityPass, boolean freeAlcoholicDrinks) {
        super(unitPrice, seatNo, seatAvailability);
        this.freeVipLoungeAccess = freeVipLoungeAccess;
        this.priorityPass = priorityPass;
        this.freeAlcoholicDrinks = freeAlcoholicDrinks;
    }
 
 
 
    @Override
    public double calcUnitPrice(double duration) {
        double unitPrice = duration * Ticket.getFlightRate() * 6;
        this.setUnitPrice(unitPrice);
        return this.getUnitPrice();
    }
 
    @Override
    public void displayTicket(MyAir schedule, Customer customer) {
        System.out.println(" --------------------------------------------------------------- ");
        System.out.printf("|\t%-15s First Class\t\tPriority Pass\t|", schedule.getCarrier());
        System.out.println("\n|---------------------------------------------------------------|");
        System.out.printf("|\tName: %-30s\t\t\t|", customer.getName());
        System.out.print("\n|\t\t\t\t\t\t\t\t|\n|\tFlight No: " + schedule.getFlightNo() + "\t"); 
        super.displayTicket(schedule, customer);
        System.out.println("\n|\tClass: First Class\t\t\t\t\t|");
        System.out.printf("|\t\t\t\t\t\t\t\t|\n|\tFrom: %-15s\t To: %-21s\t|", schedule.getDeparture(), schedule.getDestination());
        System.out.printf("\n|\tDate: %-20s\t\t\t\t|", schedule.getDepartureTime());
        System.out.printf("\n|\tDuration: %-20s\t\t\t\t|", schedule.getDuration());
        System.out.printf("\n|\t\t\t\t\t\t\t\t|\n|\t\t %-20s\t\t\t\t|\n", schedule.checkGate());
        schedule.checkStaion();
        System.out.printf("|\t\t\t\t\t\t\t\t|\n|\t\t\t\t\t\t\t\t|\n| Notes: Free Access to VIP Lounge\t\t\t\t|");
        System.out.printf("\n|        Free alcoholic drinks are available\t\t\t|");
        System.out.println("\n ---------------------------------------------------------------  ");
    }
 
 
    @Override
    public void displayTicket(AirAsia schedule, Customer customer) {
        System.out.println(" --------------------------------------------------------------- ");
        System.out.printf("|\t%-15s First Class\t\tPriority Pass\t|", schedule.getCarrier());
        System.out.println("\n|---------------------------------------------------------------|");
        System.out.printf("|\tName: %-30s\t\t\t|", customer.getName());
        System.out.print("\n|\t\t\t\t\t\t\t\t|\n|\tFlight No: " + schedule.getFlightNo() + "\t"); 
        super.displayTicket(schedule, customer);
        System.out.println("\n|\tClass: First Class\t\t\t\t\t|");
        System.out.printf("|\t\t\t\t\t\t\t\t|\n|\tFrom: %-15s\t To: %-21s\t|", schedule.getDeparture(), schedule.getDestination());
        System.out.printf("\n|\tDate: %-20s\t\t\t\t|", schedule.getDepartureTime());
        System.out.printf("\n|\tDuration: %-20s\t\t\t\t|", schedule.getDuration());
        System.out.printf("\n|\t\t\t\t\t\t\t\t|\n|\t\t %-20s\t\t\t\t|\n", schedule.checkGate());
        schedule.checkStaion();
        System.out.printf("|\t\t\t\t\t\t\t\t|\n|\t\t\t\t\t\t\t\t|\n| Notes: Free Access to VIP Lounge\t\t\t\t|");
        System.out.printf("\n|        Free alcoholic drinks are available\t\t\t|");
        System.out.println("\n --------------------------------------------------------------- ");
    }
 
    @Override
    public String toString() {
        return super.toString() + "\nFree VIP lounge access: " + freeVipLoungeAccess + "\nPriority pass: " + priorityPass + "\nFree alcoholic drinks: " + freeAlcoholicDrinks;
    }
 
    
    
    
    
    //getter and setter
    //free vip lounge access
    public boolean isFreeVipLoungeAccess() {
        return freeVipLoungeAccess;
    }
    public void setFreeVipLoungeAccess(boolean freeVipLoungeAccess) {
        this.freeVipLoungeAccess = freeVipLoungeAccess;
    }
 
    //priority pass
    public boolean isPriorityPass() {
        return priorityPass;
    }
    public void setPriorityPass(boolean priorityPass) {
        this.priorityPass = priorityPass;
    }
 
    //free alcohol drink
    public boolean isFreeAlcoholicDrinks() {
        return freeAlcoholicDrinks;
    }
    public void setFreeAlcoholicDrinks(boolean freeAlcoholicDrinks) {
        this.freeAlcoholicDrinks = freeAlcoholicDrinks;
    }
}


