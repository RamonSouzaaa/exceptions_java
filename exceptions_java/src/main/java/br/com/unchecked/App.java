package br.com.unchecked;

public class App {
    
    public static double division(int a, int b) {
        if(b == 0) throw new IllegalArgumentException("Parâmetro incorreto.");
        return (a / b);
    }
    
    public static void main(String[] args) {
        System.out.println(division(10, 0));
    }
}
