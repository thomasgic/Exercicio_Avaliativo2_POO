package dados;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CatalogoDoadores {
    private List<Doador> doadores;

    public CatalogoDoadores(){
        doadores = new ArrayList<>();
    }

    public void lerArquivos(){
        Path path = Paths.get("recursos","doadores.csv");
        try (BufferedReader br = Files.newBufferedReader(path, Charset.forName("UTF8"))) {
            String linha = null;
            br.readLine(); //remove a primeira linha;
            while ((linha = br.readLine()) != null) {
                // separador: ;
                Scanner sc = new Scanner(linha).useDelimiter(";");
                String nome;
                String email;
                nome = sc.next();
                email = sc.next();
                System.out.println("DEBUG:" + nome + " - " + email);
            }
        }
        catch (IOException e) {
            System.err.format("Erro de E/S: %s%n", e);
        }

    }
}
