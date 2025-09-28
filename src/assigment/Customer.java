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
public class Customer {
    private String name;
    private String birthDate;
    private String contactNo;
    private String passportNo;
    private Ticket ticketBought;

    //constructors
    public Customer() {
    }

    public Customer(String name, String birthDate, String contactNo, String passportNo, Ticket ticketBought) {
        this.name = name;
        this.birthDate = birthDate;
        this.contactNo = contactNo;
        this.passportNo = passportNo;
        this.ticketBought = ticketBought;
    }
    
    //getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public String getPassportNo() {
        return passportNo;
    }

    public void setPassportNo(String passportNo) {
        this.passportNo = passportNo;
    }

    public Ticket getTicketBought() {
        return ticketBought;
    }

    public void setTicketBought(Ticket ticketBought) {
        this.ticketBought = ticketBought;
    }

    @Override
    public String toString(){
        return "Name : " + name + "\nBirth Date : " + birthDate + "\nContact No. : " + contactNo + "\nPassport" + passportNo;
    }
}
