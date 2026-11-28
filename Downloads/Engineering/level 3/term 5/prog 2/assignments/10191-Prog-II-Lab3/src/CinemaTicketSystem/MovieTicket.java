/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CinemaTicketSystem;

/**
 *
 * @author shery
 */
public class MovieTicket {
   private final String ticketId;
   private String movieName;
   private String customerName;
   private String seatNumber;
   private double price;
   private boolean isBooked;
   private double discountPercentage;
   
   private static final double BOOKING_FEE_RATE = 0.1; //same fee rate for all tickets
   
   public MovieTicket(String ticketId, String movieName, String customerName,String seatNumber, double price){
       this.ticketId = ticketId;
       this.movieName = movieName;
       this.customerName = customerName;
       this.seatNumber = seatNumber;
       if(price < 0){ 
           price = 0; //make sure no negative price stored
       }
       this.price = price;
       // isBooked will be false by default and discountPercentage will be 0 by default
   }
   public String getTicketId(){
       return ticketId;
   }
   public String getMovieName(){
       return movieName;
   }
   public void setMovieName(String newMovieName){
       //movie name cannot be changed once ticket is booked as it will be a different reservation 
       if(!isBooked){
           movieName = newMovieName;
       }
   }
   public String getCustomerName(){
       return customerName;
   }
   public void setCustomerName(String newCustomerName){
       //changing reservation name is harmless, even after booking
        customerName = newCustomerName;
   }
   public String getSeatNumber(){
       return seatNumber;
   }
   public void setSeatNumber(String newSeat){
       //Seat number cannot be changed once ticket is booked
       if(!isBooked){
           seatNumber = newSeat;
       }
   }
   public double getPrice(){
       return price;
   }
   public void setPrice(double newPrice){ //useful for testing
      if(newPrice >=0)
        price = newPrice;
      else 
        price = 0;
   }
   public double getDiscountPercentage(){
       return discountPercentage;
   }
   public boolean getIsBookedStatus(){
       return isBooked;
   }
   public boolean applyDiscount(double discountPercentage){
       //return true if discount is valid and was applied
       //Discount cannot be applied once ticket is booked
       if(!isBooked){
           if(discountPercentage >= 0 && discountPercentage <=100){
               this.discountPercentage = discountPercentage;
               return true;
           } 
       }
       return false;
   }
   public boolean bookTicket(){
       //return true if ticket booked successfully and false otherwise
       //cannot book an already booked ticket or a ticket with price<=0
       if(isBooked || price<=0){
           return false;
       }
       else{
           this.isBooked = true;
           return true;
       }
   }
   public boolean cancelTicket(){
       //cannot cancel ticket which has not been booked yet
       if(!isBooked){
           return false;
       }
       else{
           this.isBooked = false;
           return true;
       }
   }
   public double calculateFinalPrice(){
       //discount calculated before booking fee applied
        double priceAfterDiscount = price - price * (discountPercentage/100);
       if(isBooked){
        //fee applied
        return (priceAfterDiscount + (priceAfterDiscount*BOOKING_FEE_RATE));
       }
       else //no booking fee applied
        return priceAfterDiscount;
   }
   public void printTicketInfo(){
       double priceAfterDiscount = price - price * (discountPercentage/100);
       double bookingFee;
       String bookingStatus;
       if(isBooked){
            bookingFee = priceAfterDiscount*BOOKING_FEE_RATE;
            bookingStatus = "booked";
       }
       else{
           bookingFee = 0;
           bookingStatus = "not booked";
       }
       double finalPrice = calculateFinalPrice(); 
       System.out.printf("""
                         Ticket Id: %s
                         Movie Name: %s
                         Customer Name: %s
                         Seat Number: %s
                         Booking status: %s
                         Original Price: $%.2f
                         Discount Percentage: %.2f%%
                         Booking Fee: $%.2f
                         Final Price: $%.2f
                         """,ticketId,movieName,customerName,seatNumber,bookingStatus,price,discountPercentage,bookingFee,finalPrice);
        }
   }