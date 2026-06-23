package Nível_2_Médio_Roster_de_Jogo_de_Luta;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;




public class Main {

    public static void main(String[] args) {

        ArrayList<Personagem> personagens = new ArrayList<>();

        try {

            BufferedReader br = new BufferedReader(
                    new FileReader("src/personagens_db.csv"));

            String linha;

            while ((linha = br.readLine()) != null) {

                String[] dados = linha.split(";");

                String tipo = dados[0];
                String nome = dados[1];
                int forcaBase = Integer.parseInt(dados[2]);

                if (tipo.equals("L")) {

                    String arteMarcial = dados[3];

                    personagens.add(
                            new LutadorCorpoACorpo(
                                    nome,
                                    forcaBase,
                                    arteMarcial));

                } else if (tipo.equals("A")) {

                    String armaPrincipal = dados[3];

                    personagens.add(
                            new Atirador(
                                    nome,
                                    forcaBase,
                                    armaPrincipal));
                }
            }

            br.close();

            System.out.println("=== PERSONAGENS CARREGADOS ===");

            for (Personagem p : personagens) {
                System.out.println(p);
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }
}