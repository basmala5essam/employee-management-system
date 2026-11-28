/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DigitalWallet;

/**
 *
 * @author shery
 */
public class DigitalWallet {
    private String walletId;
    private String ownerName;
    private double balance;
    private int transactionCount;
    
    public DigitalWallet(String walletId, String ownerName, double balance){
        this.walletId = walletId;
        this.ownerName = ownerName;
        if(balance<0){
            balance = 0; //make sure no negative balance is stored
        }
        this.balance = balance; 
        //transaction count is 0 by default
    }
    public String getWalletId(){
        return walletId;
    }
    public String getOwnerName(){
        return ownerName;
    }
    public void setOwnerName(String newName){
        if(newName!=null && !newName.isBlank()){
            ownerName = newName;
        }
    }
    public double getBalance(){
        return balance;
    }
    public int getTransactionCount(){
        return transactionCount;
    }
    public boolean deposit(double depositAmount){
        //returns true if deposit is successful and false otherwise
        //deposit has to be more than 0
        if(depositAmount>0){
            balance += depositAmount;
            transactionCount++;
            return true;
        }
        return false;
    }
    public boolean withdraw (double withdrawAmount){
        //return true if withdrawal successful and false otherwise
        //can only withdraw amount more than 0 and not more than current balance
        if(withdrawAmount>0 && withdrawAmount <= balance){
            balance -= withdrawAmount;
            transactionCount++;
            return true;
        }
        return false;
    }
    public boolean transfer(DigitalWallet receiver,double transferAmount){
        //reciever cannot be null
        //sender and receiver must not be the same wallet
        //transaction amount should be more than 0
        
        if(receiver!=null && receiver!=this && transferAmount>0){
            //sender must have large enough balance
            double totalCostForTransfer = transferAmount + calculateTransactionFee(transferAmount);
            if(balance>= totalCostForTransfer){
                this.withdraw(totalCostForTransfer);
                receiver.deposit(transferAmount);
                //withdraw and deposit methods will increment transaction count for both accounts
                return true;
            }
        }
        return false;
    }
    private double calculateTransactionFee(double amount){
        if(amount<500){
            return 5;
        }
        else if(amount<1000){
            return 10;
        }
        else return 15;
    }
    //method to print transaction fee (used in testing)
    public static void printTransactionFee(DigitalWallet senderWallet,DigitalWallet receiverWallet, double amountToTransfer){
        double balanceBeforeTransfer = senderWallet.getBalance();
        senderWallet.transfer(receiverWallet, amountToTransfer);
        double balanceAfterTransfer = senderWallet.getBalance();
        double fee = (balanceBeforeTransfer - balanceAfterTransfer) - amountToTransfer;
        System.out.printf("Transaction cost for $%.2f: $%.2f\n",amountToTransfer,fee);
    }
    public void printAccountInfo(){
        System.out.printf("""
                          Wallet ID: %s
                          Owner Name: %s
                          Balance: $%.2f
                          Transaction Count: %d
                          """,walletId,ownerName,balance,transactionCount);
    }
}
