package br.com.exception_personalizada.banco;

public class App {
    
    private static double valueBank;
            
    
    public static void withdraw(double value) throws InsufficientFundsException {
        if(valueBank < value) throw new InsufficientFundsException("Saldo insuficiente.");
        valueBank -= value;
    }
    
    public static void main(String[] args) {
        
        valueBank = 1000;
        
        System.out.println(valueBank);
        
        try {
            withdraw(1001);
            System.out.println(valueBank);
        } catch (InsufficientFundsException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
