package Nível_3_Díficil_Sistema_de_Credenciamento_de_Hackathon;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class Main {



        public static void main(String[] args) {
            System.out.println("Diretório atual:");
            System.out.println(System.getProperty("user.dir"));

            try {

                BufferedReader br =
                        new BufferedReader(
                                new FileReader("src/inscricoes_brutas.txt"));

                BufferedWriter aprovados =
                        new BufferedWriter(
                                new FileWriter("aprovados_hackathon.txt"));

                BufferedWriter pendencias =
                        new BufferedWriter(
                                new FileWriter("pendencias_inscricao.txt"));

                String linha;

                while ((linha = br.readLine()) != null) {

                    try {

                        String[] dados = linha.split(";");

                        if (dados.length < 5) {
                            throw new Exception("Dados incompletos");
                        }

                        String tipo = dados[0];
                        String nome = dados[1];
                        int idade = Integer.parseInt(dados[2]);
                        String matricula = dados[3];

                        Participante participante;

                        if (tipo.equals("D")) {

                            participante =
                                    new Desenvolvedor(
                                            nome,
                                            idade,
                                            matricula,
                                            dados[4]);

                        } else if (tipo.equals("G")) {

                            participante =
                                    new Designer(
                                            nome,
                                            idade,
                                            matricula,
                                            dados[4]);

                        } else {
                            throw new Exception("Tipo inválido");
                        }

                        aprovados.write(participante.toString());
                        aprovados.newLine();

                    } catch (Exception e) {

                        pendencias.write(linha);
                        pendencias.newLine();
                    }
                }

                br.close();
                aprovados.close();
                pendencias.close();

                System.out.println("Processamento concluído!");

            } catch (IOException e) {

                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

