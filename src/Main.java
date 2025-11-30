import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        List<String> historico = new ArrayList<>();
        Menu menu = new Menu(sc, historico);
        while (true) {
            boolean continuar = menu.exibirMenu();

            if (!continuar) {
                break;
            }
        }
        System.out.println("Gerando arquivo de histórico...");
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        FileWriter writer = new FileWriter("");
        writer.write(gson.toJson(historico));
        writer.close();
        System.out.println("Arquivo JSON gerado com sucesso! Programa finalizado.");
        sc.close();
    }
}