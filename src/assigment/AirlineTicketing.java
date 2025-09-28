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
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
 
public class AirlineTicketing {
 
    
    
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            int flightChosen = 0, availableTicket = 0, ticketNum = 0;
            int seatTempF = 0;
            int seatTempB = 0;
            int seatTempE = 0;
            boolean continueInput = true;
            boolean validName = false;
            boolean validContactNo = false;
            boolean validBirthDate = false;
            boolean validPassportNo = false;
            String classChosen, any = "";
            ArrayList<String> classChosenArr = new ArrayList<>();
            ArrayList<Integer> ticketNumArr = new ArrayList<>();
            ArrayList<Integer> flightChosenArr = new ArrayList<>();
            ArrayList<Customer> customer = new ArrayList<>();
            Customer tempCust = new Customer();
            
 
            MyAir[] my = new MyAir[5];
            AirAsia[] air = new AirAsia[5];
            
            Ticket[][] ticketArr = new Ticket[10][100];
    
    
            
            for (int j = 0; j < 10; j++) {
                for (int i = 0; i < ticketArr[j].length; i++) {
                    if (i < 20) {
                        ticketArr[j][i] = new FirstClassTicket();
                        ticketArr[j][i].setSeatNo(i + 1);
                    } else if (i < 50) {
                        ticketArr[j][i] = new BusinessTicket();
                        ticketArr[j][i].setSeatNo(i + 1);
                    } else {
                        ticketArr[j][i] = new EconomyTicket();
                        ticketArr[j][i].setSeatNo(i + 1);
                    }
                }
            }
    
            for(int x = 0; x < 100; x++){
                ticketArr[0][x].calcUnitPrice(15);
                ticketArr[1][x].calcUnitPrice(6);
                ticketArr[2][x].calcUnitPrice(8);
                ticketArr[3][x].calcUnitPrice(5);
                ticketArr[4][x].calcUnitPrice(4);
                ticketArr[5][x].calcUnitPrice(9);
                ticketArr[6][x].calcUnitPrice(13);
                ticketArr[7][x].calcUnitPrice(21);
                ticketArr[8][x].calcUnitPrice(7);
                ticketArr[9][x].calcUnitPrice(3);
            }
            
    
            
            air[0] = new AirAsia("123451", "AirAsia   ", "Boeing 737 ", "UK, London          ", "Malaysia, KLIA", "2021-01-01-13-00-00-00", "15 hour", ticketArr[0], "Gate 1", new String[] {"13:00  (KUL --> AUH)  15:45", "18:20  (AUH --> DUB)  22:00", "22:30  (DUB --> LGW)  4:25"});       
            air[1] = new AirAsia("123452", "AirAsia   ", "Boeing 727 ", "China, Shanghai     ", "Malaysia, KLIA", "2021-02-01-13-00-00-00", " 6 hour", ticketArr[1], "Gate 4", new String[] {null});
            my[0] = new MyAir   ("123456", "MY Airline", "Boeing 737 ", "Japan, Tokyo        ", "Malaysia, KLIA", "2021-03-01-13-00-00-00", " 8 hour", ticketArr[2], "Gate 1", new String[] {"13:00  (KUL --> SIN)  14:30", "15:00  (SIN --> NRT)  21:30"});
            my[1] = new MyAir   ("123457", "MY Airline", "Boeing 737 ", "Taiwan, Taipei      ", "Malaysia, KLIA", "2021-04-01-13-00-00-00", " 5 hour", ticketArr[3], "Gate 5", new String[] {null});
            my[2] = new MyAir   ("123458", "MY Airline", "Airbus A320", "Hong Kong, Macau    ", "Malaysia, KLIA", "2021-05-01-13-00-00-00", " 4 hour", ticketArr[4], "Gate 3", new String[] {null});
            air[2] = new AirAsia("123453", "AirAsia   ", "Airbus A320", "Australia, Mellbourn", "Malaysia, KLIA", "2021-06-01-13-00-00-00", " 9 hour", ticketArr[5], "Gate 3", new String[] {"13:00  (KUL --> SIN)  14:20", "16:00  (SIN --> SYD)  20:15", "21:00  (DUB --> LGW)  22:15"});
            air[3] = new AirAsia("123454", "AirAsia   ", "Airbus A320", "German, Berlin      ", "Malaysia, KLIA", "2021-07-01-13-00-00-00", "13 hour", ticketArr[6], "Gate 7", new String[] {"13:00  (KUL --> SIN)  14:30", "15:00  (SIN --> ZRH)  18:20", "21:40  (DUB --> LGW)  02:15"});
            my[3] = new MyAir   ("123459", "MY Airline", "Boeing 737 ", "US, New York        ", "Malaysia, KLIA", "2021-08-01-13-00-00-00", "21 hour", ticketArr[7], "Gate 2", new String[] {"13:00  (KUL --> DOH)  21:15", "02:10  (DOH --> JFK)  10:25"});
            air[4] = new AirAsia("123455", "AirAsia   ", "Airbus A320", "Korea, Seoul        ", "Malaysia, KLIA", "2021-09-01-13-00-00-00", " 7 hour", ticketArr[8], "Gate 4", new String[] {"13:00  (KUL --> NRT)  16:30", "17:00  (NRT --> ICN)  20:30"});
            my[4] = new MyAir   ("123460", "MY Airline", "Boeing 727 ", "Vietnam, Ho Chi Minh", "Malaysia, KLIA", "2021-10-01-13-00-00-00", " 3 hour", ticketArr[9], "Gate 7", new String[] {null});
    
            System.out.println("\t\t\t\t      Welcome to TAR Airline Ticketing System\n");
            //Print schedule table
            do {
                System.out.println("\t\t\t\t\t\tSchedule table\n");
                air[0].printLabel();
                for(AirAsia a : air){
                    System.out.print(a.printSchedule());
                }
                for(MyAir b : my){
                    System.out.print(b.printSchedule());
                }
                System.out.println("");
    
                //Prompt the customer to enter the flight number
                do {
                    flightChosen = 0;
                    try {
                        System.out.println("\nWhich flight would you like to choose?");
                        System.out.print("Please enter the Flight No: ");
                        flightChosen = scanner.nextInt();
                        continueInput = false;
                    }
                    catch (InputMismatchException ex){
                        System.out.println("Invalid Input: Please enter an Integer Flight No!!");
                        scanner.nextLine();
                    }
                    if (((flightChosen < 123450) || (flightChosen > 123460)) && flightChosen != 0) {
                        System.out.println("Please enter the correct Flight No!!");
                    }
                }while (continueInput || (flightChosen < 123450) || (flightChosen > 123460));
                scanner.nextLine();
                flightChosenArr.add(flightChosen);
    
                System.out.println("\n\n  Seat Available for Flight No, " + flightChosen);
                System.out.println("========================================");
                System.out.println("First Class   : " + (seatTempF = showSeatAvailablility(ticketArr[flightChosen - 123451], 'F')) + "/20");
                System.out.println("Business Class: " + (seatTempB = showSeatAvailablility(ticketArr[flightChosen - 123451], 'B')) + "/30");
                System.out.println("Economy Class : " + (seatTempE = showSeatAvailablility(ticketArr[flightChosen - 123451], 'E')) + "/50");
                System.out.println("");
    
                //Prompt the customer to choose the class
                do {
                    System.out.println("\nWhich ticket class would you like to choose? \n('E/e' for economy class, 'B/b' for business class, 'F/f' for first class)");
                    System.out.print("Class: ");
                    classChosen = scanner.nextLine();
                    classChosen = classChosen.toUpperCase();
                    continueInput = false;
                    if ((!(classChosen.equals("E"))) && (!(classChosen.equals("B"))) && (!(classChosen.equals("F"))) )
                        System.out.println("Please enter E/B/F !!!");
                    else if ((classChosen.equals("E") && seatTempE ==0) || (classChosen.equals("B") && seatTempB ==0) || (classChosen.equals("F") && seatTempF ==0)){
                        System.out.println("Please choose a class that is not full!!!");
                        continueInput = true;
                    }
                } while( ((!(classChosen.equals("E"))) && (!(classChosen.equals("B"))) && (!(classChosen.equals("F")))) || continueInput );
                classChosenArr.add(classChosen);
                
                if (classChosen.equals("F")) 
                    availableTicket = showSeatAvailablility(ticketArr[flightChosen - 123451],'F');
                else if (classChosen.equals("B"))
                    availableTicket = showSeatAvailablility(ticketArr[flightChosen - 123451],'B');
                else 
                    availableTicket = showSeatAvailablility(ticketArr[flightChosen - 123451],'E');
    
                //Customer input number of tickets
                continueInput = true;
                do {
                    ticketNum = 0;
                    try {
                        System.out.println("\nHow many tickets would you like to choose?");
                        System.out.print("Number of tickets: ");
                        ticketNum = scanner.nextInt();
                        continueInput = false;
                    }
                    catch (InputMismatchException ex){
                        System.out.println("Invalid Input: Please enter an Integer !!");
                        scanner.nextLine();
                    }
                    if (((ticketNum < 1) || (ticketNum > availableTicket)) && ticketNum != 0) {
                        System.out.println("Please enter the number within the number of available seats!!");
                    }
                }while (continueInput || (ticketNum < 1) || (ticketNum > availableTicket));
                scanner.nextLine();
                ticketNumArr.add(ticketNum);
    
                //Prompt the customer to enter customer detailed information for each ticket
                for (int j = 0; j < ticketNum; j++) {
                    customer.add(enterCustomerInfo(j+1, validName, validContactNo, validBirthDate, validPassportNo, classChosen, ticketArr[flightChosen - 123451], tempCust));
                }
    
                //Ask the customer whether got anymore tickets to buy
                System.out.print("\nAnymore ticket to buy? ('Y/y' for yes, any key for no)");
                any = scanner.nextLine();
                any = any.toUpperCase();
                if (any.equals("Y")) {
                    System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                }
            }while(any.equals("Y"));
            
            //confirmation after customer enters all the information, ask which one is wrong 
            String confirm = "";
            int numChange = 0;
            do {
                System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                System.out.println("\n---- Confirmation ----\nPlease check if the customer information is correct.");
                for (int i = 0;i < customer.size(); i++) {
                    System.out.println("\nTicket " + (i+1));
                    System.out.println("Name           : " + customer.get(i).getName());
                    System.out.println("BirthDate      : " + customer.get(i).getBirthDate());
                    System.out.println("Contact Number : " + customer.get(i).getContactNo());
                    System.out.println("Passport Number: " + customer.get(i).getPassportNo());
                }
                System.out.print("\nIs the information correct? ('Y/y' for yes, any key for no)");
                confirm = scanner.nextLine();
                confirm = confirm.toUpperCase();
                if (!(confirm.equals("Y"))) {
                    continueInput = true;
                    do {
                        try {
                            System.out.print("\nWhich ticket do you want to change? (eg: 1, 0 to quit) \nTicket number: ");
                            numChange = scanner.nextInt();
                            continueInput = false;
                        }
                        catch (InputMismatchException ex){
                            System.out.println("Invalid Input: Please enter an Integer !!");
                            scanner.nextLine();
                        }
                        if (numChange > customer.size()) {
                            System.out.println("You only have " + customer.size() + " tickets!!!");
                        } else if (numChange < 0) {
                            System.out.println("Please enter a positive value!!!");
                        }
                    } while(continueInput == true || numChange > customer.size() || numChange < 0);
                    scanner.nextLine();
                    //Update or change information
                    int index = 0, totalTicket = 0;
                    for (int i = 0; i < ticketNumArr.size(); i++) {
                        totalTicket += ticketNumArr.get(i);
                        if (numChange < totalTicket) {
                            index = i;
                            break;
                        }
                    }
                    if (numChange == 0) {
                        confirm = "N";
                    } else {
                        customer.set(numChange-1, enterCustomerInfo(numChange, validName, validContactNo, validBirthDate, validPassportNo, classChosenArr.get(index), ticketArr[flightChosen - 123451], tempCust));
                    }
                }
            } while(!(confirm.equals("Y")));
            
            //Payment
            double total = 0, paid;
            System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
            System.out.println("---- Payment ----");
            for (int i = 0; i < customer.size(); i++) {
                total += customer.get(i).getTicketBought().getUnitPrice();
            }
            System.out.printf("\nTotal amount: RM%.2f", total);
            continueInput = true;
            do {
                paid = 0;
                try {
                    System.out.printf("\nAmount paid: RM");
                    paid = scanner.nextDouble();
                    continueInput = false;
                }
                catch (InputMismatchException ex){
                    System.out.println("Invalid Input: Please enter a decimal number !!");
                    scanner.nextLine();
                }
                if ((paid <= 0) || (paid < total)) {
                    System.out.println("Please enter a number larger than the total amount!!");
                }
            }while (continueInput || (paid <= 0) || (paid < total));
            scanner.nextLine();
            System.out.printf("Changes: RM%.2f\n", paid - total);
            
            //Print and display the tickets bought by the customer
            System.out.println("\n\n---- Ticket(s) Bought ----\n");
            displayTickets(air, customer, flightChosenArr, ticketNumArr);
            displayTickets(my, customer, flightChosenArr, ticketNumArr);
            scanner.close();
        }
        
        //This method is to show customer how many seat available for each category
        public static int showSeatAvailablility(Ticket[] ticket, char a){
            int seatTemp = 0;
            int e;
    
            if (a == 'F'){
                e = 20;
                for(int i = 0; i <e; i++){
                    if(ticket[i].isSeatAvailability() == true){
                        seatTemp++;
                    }
                }
                return seatTemp;
            }
    
            else if (a =='B'){
                e = 50;
                for(int i = 20; i <e; i++){
                    if(ticket[i].isSeatAvailability() == true){
                        seatTemp++;
                    }
                }
                return seatTemp;
            }
    
            else if(a == 'E'){
                e = 100;
                for(int i = 50; i <e; i++){
                    if(ticket[i].isSeatAvailability() == true){
                        seatTemp++;
                    }
                }
                return seatTemp;
            }
    
            else {
             return 0;
            }
        }
    
        
        //This method is used to display the tickets bought by the customer
        public static void displayTickets(MyAir[] schedule, ArrayList<Customer> customer, ArrayList<Integer> flightChosenArr, ArrayList<Integer> ticketNumArr) {
            Ticket ticket = new Ticket();
            MyAir sched = new MyAir();
            int count = 0;
            
            for (int i = 0; i < flightChosenArr.size(); i++) {
                if(flightChosenArr.get(i) == 123456 || flightChosenArr.get(i) == 123457 || flightChosenArr.get(i) == 123458 
                || flightChosenArr.get(i) == 123459 || flightChosenArr.get(i) == 123460){
                    sched = schedule[flightChosenArr.get(i) - 123456];
                    int num = ticketNumArr.get(i);
 
                    for (int j = 0; j < num; j++) {
                        ticket = customer.get(count).getTicketBought();
                        ticket.displayTicket(sched, customer.get(count));
                        System.out.println("");
                        if (count < customer.size()) {
                            count++;
                        }
                    }
   
                    
                }
            }
        }
 
 
        public static void displayTickets(AirAsia[] schedule, ArrayList<Customer> customer, ArrayList<Integer> flightChosenArr, ArrayList<Integer> ticketNumArr) {
            Ticket ticket = new Ticket();
            AirAsia sched = new AirAsia();
            int count = 0;
            
            for (int i = 0; i < flightChosenArr.size(); i++) {
                if(flightChosenArr.get(i) == 123451 || flightChosenArr.get(i) == 123452 || flightChosenArr.get(i) == 123453 
                || flightChosenArr.get(i) == 123454 || flightChosenArr.get(i) == 123455){
                    sched = schedule[flightChosenArr.get(i) - 123451];
                    int num = ticketNumArr.get(i);
 
                    for (int j = 0; j < num; j++) {
                        ticket = customer.get(count).getTicketBought();
                        ticket.displayTicket(sched, customer.get(count));
                        System.out.println("");
                        if (count < customer.size()) {
                            count++;
                        }
                    }
   
                    
                }
            }
        }
        
        //This method is used to prompt the customer to enter the information and check the information entered
        public static Customer enterCustomerInfo(int num, boolean validName, boolean validContactNo, boolean validBirthDate, boolean validPassportNo, String classChosen, Ticket[] ticketArr, Customer tempCust) {
            Scanner scanner = new Scanner(System.in);
            String name = null, birthDate = null, contactNo = null, passportNo = null;
            System.out.println("\n\n---- Please fill in your personal information for ticket " + num +" ----");
    
            // To check the validity of name
             while(validName == false){
                System.out.print("\nName : ");
                name = scanner.nextLine();
    
                for(int i = 0 ; i < name.length() ; i++){
                    if((!Character.isLetter(name.charAt(i))) && (name.charAt(i) != ' ')){
                        System.out.println("** Please enter letter only **");
                        validName = false;
                        break;
                    }
                    else{
                        name = name.toUpperCase();
                        validName = true;
                    }
                }
                
            }
    
                    // to check the validity of birth date
            String dateIn = "";
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu");
                do {
                    try {
                        System.out.print("Birth Date (in dd/mm/yyyy form)* :");
                        dateIn = scanner.nextLine();
                        formatter.parse(dateIn);
                        validBirthDate = true;
                    } 
                    catch (java.time.format.DateTimeParseException ex) {
                        System.out.println("\n** Please enter the birth date in the correct form!! **");
                    }
                } while(validBirthDate == false);
            birthDate = dateIn;
    
            // to check the validity of contact no
            while(validContactNo == false){
                System.out.print("Contact Number (in xxxxxxxxxx form): ");
                contactNo = scanner.nextLine();
    
                for(int i = 0 ; i < contactNo.length() ; i++){
                    if(!Character.isDigit(contactNo.charAt(i))){
                        System.out.println("\n** Please enter digit only!! **");
                        validContactNo = false;
                        break;
                    }
                    else{
                        validContactNo = true;
                    }
                }
            }
    
            // to check the validity of passport no
            while(validPassportNo == false){
                System.out.print("Passport Number : ");
                passportNo = scanner.nextLine();
    
                for(int i = 0 ; i < passportNo.length() ; i++){
                    if((!Character.isLetter(passportNo.charAt(i))) && (!Character.isDigit(passportNo.charAt(i)))){
                        System.out.println("\n** Please enter letter and digit only!! **");
                        validPassportNo = false;
                        break;
                    }
                    else{
                        passportNo = passportNo.toUpperCase();
                        validPassportNo = true;
                    }
                }      
            }
    
            Ticket tempTicket = new Ticket();
            if (classChosen.equals("F")) {
                for (int x = 0; x < 20; x++) {
                    if (ticketArr[x].isSeatAvailability() == true){
                        tempTicket = ticketArr[x];
                        ticketArr[x].setSeatAvailability(false);
                        break;
                    }
                }
            } else if (classChosen.equals("B")) {
                for (int x = 20; x < 50; x++) {
                    if (ticketArr[x].isSeatAvailability() == true){
                        tempTicket = ticketArr[x];
                        ticketArr[x].setSeatAvailability(false);
                        break;
                    }
                }
            } else {
                for (int x = 50; x < 100; x++) {
                    if (ticketArr[x].isSeatAvailability() == true){
                        tempTicket = ticketArr[x];
                        ticketArr[x].setSeatAvailability(false);
                        break;
                    }
                }
            }
            
            tempCust = new Customer(name, birthDate, contactNo, passportNo, tempTicket);
            
            return tempCust;
            
        }
    
    }

