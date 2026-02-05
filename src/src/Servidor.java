package src;

import java.io.*;
import java.net.*;

public class Servidor {
    private static final int PORTA = 54321;

    public static void main(String[] args) {
        System.out.println("=== Servidor de Recepção de Pessoas ===");
        System.out.println("Servidor iniciado na porta " + PORTA);
        System.out.println("Aguardando conexões...\n");

        try (ServerSocket serverSocket = new ServerSocket(PORTA)) {
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Cliente conectado: " + clientSocket.getInetAddress());
                
                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Erro no servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }

    static class ClientHandler implements Runnable {
        private Socket clientSocket;

        public ClientHandler(Socket socket) {
            this.clientSocket = socket;
        }

        @Override
        public void run() {
            try (
                ObjectInputStream in = new ObjectInputStream(clientSocket.getInputStream());
                ObjectOutputStream out = new ObjectOutputStream(clientSocket.getOutputStream())
            ) {
                // Recebe o objeto Pessoa
                Pessoa pessoa = (Pessoa) in.readObject();
                
                System.out.println("─────────────────────────────────");
                System.out.println("Objeto recebido do cliente:");
                System.out.println("Nome: " + pessoa.getNome());
                System.out.println("Idade: " + pessoa.getIdade());
                System.out.println("─────────────────────────────────\n");

                // Envia confirmação de volta ao cliente
                String confirmacao = "\nDados recebidos corretamente!";
                out.writeObject(confirmacao);
                out.flush();

            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Erro ao processar cliente: " + e.getMessage());
                e.printStackTrace();
            } finally {
                try {
                    clientSocket.close();
                } catch (IOException e) {
                    System.err.println("Erro ao fechar socket: " + e.getMessage());
                }
            }
        }
    }
}
