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
public class AirAsia extends Schedule implements Policy{
    private String flightNo; 
    private String carrier;
    private String modelNo;
    private String destination;
    private String departure;
    private String departureTime;
    private String duration;
    private String gate;
    private String[] station;
    private Ticket[] tickets = new Ticket[100];
 
    //constructor
    public AirAsia(){}
    public AirAsia( String flightNo, String carrier, String modelNo, String destination, String departure, String departureTime, String duration, Ticket[] tickets, String gate, String[] station){
        this.flightNo = flightNo;
        this.carrier = carrier;
        this.modelNo = modelNo;
        this.destination = destination;
        this.departure = departure;
        this.departureTime = departureTime;
        this.duration = duration;
        this.gate = gate;
        this.station = station.clone();
        System.arraycopy(tickets, 0, this.tickets, 0, 100);        
    }
 
 
    
 
    public void printLabel(){
     System.out.println( "|Flight No|" + "|       Carrier      |" + "|  Model No  |" + "|     Destination     |" + "|    Departure    |" + "|          Time          |" + "|   Duration  |"
     +"\n" + "==================================================================================================================================");  
    }
    public String printSchedule(){
        return "| " + flightNo + "  ||   " + carrier +"       ||"+ modelNo + " ||" + destination +" ||" + departure +"   ||"+ departureTime +"  ||"+ duration + "      |\n";
    }
 
 
 
 
 
    @Override
    public void setFlighRate() {
        for(int i = 0; i < 100; i++){
            tickets[1].setFlightRate(100);
        }
        
        
    }
 
 
    
    @Override
    public String checkGate() {
 
        return gate;
    }
    @Override
    public void checkStaion() {
        
 
        for(int i = 0; i < station.length; i++){
            if(station[i] == null){
                break;
            }
            System.out.println("|\t " + station[i] + "\t\t\t\t|");
                 
        }
    }
        
        
    
    //getter and setter
    //flight no
    public String getFlightNo(){
        return flightNo;
    }
    public void setFlightNo(String flightNo){
        this.flightNo = flightNo;
    }
 
    //carrier
    public String getCarrier(){
        return carrier;
    }
    public void setCarrier(String carrier){
        this.carrier = carrier;
    }
 
    //model no
    public String getModelNo(){
        return modelNo;
    }
    public void setModelNo(String modelNo){
        this.modelNo = modelNo;
    }
 
    //destination
    public String getDestination(){
        return destination;
    }
    public void setDestination(String destination){
        this.destination = destination;
    }
 
    //departure
    public String getDeparture(){
        return departure;
    }
    public void setDeparture(String departure){
        this.departure = departure;
    }
 
    //departure time
    public String getDepartureTime(){
        return departureTime;
    }
    public void setDepartureTime(String departureTime){
        this.departureTime = departureTime;
    }
 
    //duration
    public String getDuration(){
        return duration;
    }
    public void setDuration(String duration){
        this.duration = duration;
    }
 
    //gate
    public String getGate(){
        return gate;
    }
    public void setGate(String gate){
        this.gate = gate;
    }
 
    //ticket
    public Ticket[] getTicket(){
        return tickets;
    }
    public void setTicket(Ticket[] tickets){
        System.arraycopy(tickets, 0, this.tickets, 0, 100);
    }
}


