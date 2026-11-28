/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package OOPLAB3;
import CinemaTicketSystem.*;
import DigitalWallet.*;
import DeliveryOrderSystem.*;
/**
 *
 * @author shery
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Testing ticket system:
        System.out.println("****************TICKET SYSTEM TEST****************");
        System.out.println("Test case 1: Normal ticket");
        MovieTicket normalTicket = new MovieTicket("A1","the dark knight","Shery Ihab","3",5);
        normalTicket.printTicketInfo();
        
        System.out.println("\nTest case 2: Negative price ticket");
        MovieTicket negativePriceTicket = new MovieTicket("A2","the dark knight","Shery Ihab","5",-5);
        //should store it as zero and booking the ticket should not work
        negativePriceTicket.printTicketInfo();
        //try booking
        negativePriceTicket.bookTicket();
        negativePriceTicket.printTicketInfo();
        
        
        System.out.println("\nTest case 3: zero price ticket");
        MovieTicket zeroPriceTicket= new MovieTicket("A3","the dark knight","Shery Ihab","3",0);
        zeroPriceTicket.printTicketInfo();
        
        System.out.println("\nTest case 4: ticket with valid discount");
        normalTicket.applyDiscount(20);
        normalTicket.printTicketInfo();
        
        System.out.println("\nTest case 5: ticket with invalid discount");
        normalTicket.applyDiscount(130);
        normalTicket.printTicketInfo();
        normalTicket.applyDiscount(10);
        
        System.out.println("\nTest case 6: successful booking");
        normalTicket.bookTicket();
        normalTicket.printTicketInfo();
        
        System.out.println("\nTest case 7: repeated booking");
        normalTicket.bookTicket();
        //nothing should change
        
        System.out.println("\nTest case 8: change seats while booked");
        //seat should not be changed
        normalTicket.setSeatNumber("C3");
        normalTicket.printTicketInfo();
        
        System.out.println("\nTest case 9: cancel booking");
        normalTicket.cancelTicket();
        normalTicket.printTicketInfo();
        
        System.out.println("\nTest case 10: change seat after cancellation");
        normalTicket.setSeatNumber("C3");
        normalTicket.printTicketInfo();
        
        System.out.println("\nTest case 11: final price calculation");
        normalTicket.calculateFinalPrice();
        //final price with booking:
        normalTicket.bookTicket();
        normalTicket.calculateFinalPrice();
        normalTicket.printTicketInfo();
        
        //testing Digital wallet:
        System.out.println("\n****************DIGITAL WALLET TEST****************");
        //(String walletId, String ownerName, double balance)
        DigitalWallet testWallet = new DigitalWallet("ID1","Shery Ihab",1000);
        testWallet.printAccountInfo();
        
        //manually count successful transactions for testWallet during testing to compare later 
        int count= testWallet.getTransactionCount();
        
        System.out.println("\nTest case 1 : Valid deposit");
        testWallet.deposit(100);
        testWallet.printAccountInfo();
        count++;
        
        System.out.println("\nTest case 2 : Invalid deposit");
        testWallet.deposit(-100);
        testWallet.printAccountInfo();
        
        System.out.println("\nTest case 3 : Valid withdrawal");
        testWallet.withdraw(200);
        testWallet.printAccountInfo();
        count++;
        
        System.out.println("\nTest case 4 : Invalid withdrawal (insufficient balance)");
        testWallet.withdraw(1200);
        testWallet.printAccountInfo();
        
        System.out.println("\nTest case 5 : Successful transfer");
        //create receiver wallet
        DigitalWallet testWalletReceiver = new DigitalWallet("ID2","receiver Name",2000);
        testWallet.transfer(testWalletReceiver, 300);
        count++;
        testWallet.printAccountInfo();
        testWalletReceiver.printAccountInfo();
        
        System.out.println("\nTest case 6 : Unsuccessful transfer");
        testWallet.transfer(testWalletReceiver,30000);
        testWallet.printAccountInfo();
        testWalletReceiver.printAccountInfo();
        
        System.out.println("\nTest case 7 : Transfer to null");
        testWallet.transfer(null, 100);
        testWallet.printAccountInfo();
        
        System.out.println("\nTest case 8 : Transfer to same wallet");
        testWallet.transfer(testWallet, 100);
        testWallet.printAccountInfo();
        
        System.out.println("\nTest case 9 : Transaction-fee boundary values");
        testWallet.deposit(50000);
        DigitalWallet.printTransactionFee(testWallet,testWalletReceiver,499.99);
        DigitalWallet.printTransactionFee(testWallet,testWalletReceiver,500);
        DigitalWallet.printTransactionFee(testWallet,testWalletReceiver,999.99);
        DigitalWallet.printTransactionFee(testWallet,testWalletReceiver,1000);
        
        //testing Delivery Order:
        System.out.println("\n****************DELIVERY ORDER TEST****************");
        //(String orderId, String customerName, String deliveryAddress, int itemCount, double subtotal)
        DeliveryOrder cashOrder = new DeliveryOrder("order_1","Shery Ihab","Alexandria",3,600);
        
        System.out.println("Test case 1: Cash order");
        cashOrder.printOrderDetails();
        
        System.out.println("\nTest case 2: Wallet order with null wallet");
        //should print a warning and switch to cash
        DeliveryOrder nullWalletOrder = new DeliveryOrder("order_2","Shery Ihab","Alexandria",1,100,null);
        nullWalletOrder.printOrderDetails();
        
        System.out.println("\nTest case 3: Invalid order information");
        //should be rejected with an exception
        try{
            new DeliveryOrder("order_3","","Alexandria",1,100);
        }catch(IllegalArgumentException e){
            System.out.println("blank customer name: wrong");
        }
        //negative subtotal should be stored as zero
        DeliveryOrder negativeOrder = new DeliveryOrder("order_4","Shery Ihab","Alexandria",1,-50);
        negativeOrder.printOrderDetails();
        
        System.out.println("\nTest case 4: Delivery cost boundary values");
        DeliveryOrder.getDeliveryCost("Shery Ihab","Alexandria",499.99);
        DeliveryOrder.getDeliveryCost("Shery Ihab","Alexandria",500);
        DeliveryOrder.getDeliveryCost("Shery Ihab","Alexandria",999.99);
        DeliveryOrder.getDeliveryCost("Shery Ihab","Alexandria",1000);
        
        System.out.println("\nTest case 5: Deliver unpaid order");
        //should not be delivered
        cashOrder.deliverOrder();
        cashOrder.printOrderDetails();
        
        System.out.println("\nTest case 6: Cash payment and repeated payment");
        cashOrder.payForOrder();
        //second payment should fail
        cashOrder.payForOrder();
        
        System.out.println("\nTest case 7: Delivery and repeated delivery");
        cashOrder.deliverOrder();
        //second delivery should fail
        cashOrder.deliverOrder();
        
        System.out.println("\nTest case 8: Wallet payment with enough money");
        //total is 500 + 30 = 530
        DigitalWallet orderWallet = new DigitalWallet("order_wallet","Some owner",2000);
        DeliveryOrder walletOrder = new DeliveryOrder("order_5","Shery Ihab","Alexandria",2,500,orderWallet);
        orderWallet.printAccountInfo();
        walletOrder.payForOrder();
        walletOrder.printOrderDetails();
        
        System.out.println("\nTest case 9: Wallet payment with insufficient money");
        //wallet has 100 but total is 530, so nothing should change
        DigitalWallet poorWallet = new DigitalWallet("poor_wallet","Some owner",100);
        DeliveryOrder poorOrder = new DeliveryOrder("order_6","Shery Ihab","Alexandria",2,500,poorWallet);
        poorOrder.payForOrder();
        poorOrder.printOrderDetails();
    }
}
