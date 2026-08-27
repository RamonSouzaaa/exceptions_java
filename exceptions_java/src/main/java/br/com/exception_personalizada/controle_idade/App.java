package br.com.exception_personalizada.controle_idade;

public class App {
    
    public static String checkAge(int age) {
        if(age <= 0) throw new InvalidAgeException("Idade inválida.");
        if(age >= 18) {
            return "Adulto";
        } else {
            return "Criança";
        }
    }
    
    public static void main(String[] args) {
        System.out.println(checkAge(-1));
    }
}
