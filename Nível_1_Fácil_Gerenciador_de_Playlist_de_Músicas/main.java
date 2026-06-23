package Nível_1_Fácil_Gerenciador_de_Playlist_de_Músicas;// Java_2_File_e_Buffered
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


     class Main {

        public static void main(String[] args) {

            Musica m1 = new Musica("Shape of You", "Ed Sheeran",2017);
            Musica m2 = new Musica("Chicago", "Michael Jackson",2014);
            Musica m3 = new Musica("As It Was", "Harry Styles", 2022);

            try {
                BufferedWriter bw = new BufferedWriter(
                        new FileWriter("minha_playlist.txt"));

                bw.write(m1.toString());
                bw.newLine();

                bw.write(m2.toString());
                bw.newLine();

                bw.write(m3.toString());
                bw.newLine();

                bw.close();

                System.out.println("Playlist salva com sucesso!\n");

            } catch (IOException e) {
                System.out.println("Erro ao gravar o arquivo: " + e.getMessage());
            }

            System.out.println("Músicas da playlist:");

            try {
                BufferedReader br = new BufferedReader(
                        new FileReader("minha_playlist.txt"));

                String linha;

                while ((linha = br.readLine()) != null) {
                    System.out.println(linha);
                }

                br.close();

            } catch (IOException e) {
                System.out.println("Erro ao ler o arquivo: " + e.getMessage());
            }
        }
    }

