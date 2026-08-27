package br.com.checked;

import java.io.File;
import java.io.IOException;

public class App {
    
    /*Usar throws IOException delega o uso do try/catch para a próxima função/metódo que chamar*/
    public static void createFile(String directory, String nameFile) throws IOException {
        File arquivo = new File(directory + "/" + nameFile);
        arquivo.createNewFile();
        System.out.println("Arquivo criado com sucesso!");
    }
    
    public static void main(String[] args) {
        
        try {
            //createFile(new File(".").getPath(), "arquivo.txt");/*Sucesso*/
            createFile(new File("/abc").getPath(), "arquivo.txt");/*Falha*/
        } catch(IOException ex) {
            System.out.println(ex.getMessage());
        }
        
    }
}
