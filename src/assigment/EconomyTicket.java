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
public class EconomyTicket extends Ticket {
    private boolean freeSnacks = true;
 
 
    //constructor
    public EconomyTicket(){}
    public EconomyTicket(boolean freeSnacks) {
        this.freeSnacks = freeSnacks;
    }
    public EconomyTicket(double unitPrice, int seatNo, boolean setAvailability, boolean freeSnacks) {
        super(unitPrice, seatNo, setAvailability);
        this.freeSnacks = freeSnacks;
    }
 
 
 
 
    @Override
    public void displayTicket(MyAir schedule, Customer customer) {
        System.out.println(" --------------------------------------------------------------- ");
        System.out.printf("|\t%-15s Economy Class\t\t\t\t|", schedule.getCarrier());
        System.out.println("\n|---------------------------------------------------------------|");
        System.out.printf("|\tName: %-30s\t\t\t|", customer.getName());
        System.out.print("\n|\t\t\t\t\t\t\t\t|\n|\tFlight No: " + schedule.getFlightNo() + "\t"); 
        super.displayTicket(schedule, customer);
        System.out.println("\n|\tClass: Economy Class\t\t\t\t\t|");
        System.out.printf("|\t\t\t\t\t\t\t\t|\n|\tFrom: %-15s\t To: %-21s\t|", schedule.getDeparture(), schedule.getDestination());
        System.out.printf("\n|\tDate: %-20s\t\t\t\t|", schedule.getDepartureTime());
        System.out.printf("\n|\tDuration: %-20s\t\t\t\t|", schedule.getDuration());
        System.out.printf("\n|\t\t\t\t\t\t\t\t|\n|\t\t %-20s\t\t\t\t|\n", schedule.checkGate());
        schedule.checkStaion();
        System.out.printf("|\t\t\t\t\t\t\t\t|\n|\t\t\t\t\t\t\t\t|\n| Notes: Free snacks are available\t\t\t\t|");
        System.out.println("\n --------------------------------------------------------------- ");
    }
 
    @Override
    public void displayTicket(AirAsia schedule, Customer customer) {
        System.out.println(" --------------------------------------------------------------- ");
        System.out.printf("|\t%-15s Economy Class\t\t\t\t|", schedule.getCarrier());
        System.out.println("\n|---------------------------------------------------------------|");
        System.out.printf("|\tName: %-30s\t\t\t|", customer.getName());
        System.out.print("\n|\t\t\t\t\t\t\t\t|\n|\tFlight No: " + schedule.getFlightNo() + "\t"); 
        super.displayTicket(schedule, customer);
        System.out.println("\n|\tClass: Economy Class\t\t\t\t\t|");
        System.out.printf("|\t\t\t\t\t\t\t\t|\n|\tFrom: %-15s\t To: %-21s\t|", schedule.getDeparture(), schedule.getDestination());
        System.out.printf("\n|\tDate: %-20s\t\t\t\t|", schedule.getDepartureTime());
        System.out.printf("\n|\tDuration: %-20s\t\t\t\t|", schedule.getDuration());
        System.out.printf("\n|\t\t %-20s\t\t\t\t|\n", schedule.checkGate());
        schedule.checkStaion();
        System.out.printf("|\t\t\t\t\t\t\t\t|\n|\t\t\t\t\t\t\t\t|\n| Notes: Free snacks are available\t\t\t\t|");
        System.out.println("\n --------------------------------------------------------------- ");
    }
 
    @Override
    public double calcUnitPrice(double duration) {
        double unitPrice = duration * Ticket.getFlightRate();
        this.setUnitPrice(unitPrice);
        return this.getUnitPrice(); 
    }
 
    @Override
    public String toString() {
        return super.toString() + "\nFree snacks: " + freeSnacks; 
    }
 
 
 
    //getter and setter
    //free snack boolean
    public boolean isFreeSnacks() {
        return freeSnacks;
    }
    public void setFreeSnacks(boolean freeSnacks) {
        this.freeSnacks = freeSnacks;
    }
}


