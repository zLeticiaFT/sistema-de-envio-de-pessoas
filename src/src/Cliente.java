package src;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.Color;
import java.awt.Font;
import java.awt.Cursor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

public class Cliente extends JFrame {
	
    private static final String HOST = "127.0.0.1";
    private static final int PORTA = 54321;

    private JTextField txtNome;
    private JTextField txtIdade;
    private JTextArea txtRetorno;
    private JButton btnEnviar;

    public Cliente() {
    	
        setTitle("Cliente - Envio de Pessoa");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painelPrincipal = new JPanel();
        painelPrincipal.setLayout(null);
        painelPrincipal.setBackground(new Color(240, 240, 245));

        JLabel lblNome = new JLabel("Nome");
        lblNome.setBounds(20, 20, 100, 25);
        lblNome.setFont(new Font("Arial", Font.PLAIN, 14));
        painelPrincipal.add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(20, 50, 590, 30);
        txtNome.setFont(new Font("Arial", Font.PLAIN, 14));
        painelPrincipal.add(txtNome);

        JLabel lblIdade = new JLabel("Idade");
        lblIdade.setBounds(20, 90, 100, 25);
        lblIdade.setFont(new Font("Arial", Font.PLAIN, 14));
        painelPrincipal.add(lblIdade);

        txtIdade = new JTextField();
        txtIdade.setBounds(20, 120, 590, 30);
        txtIdade.setFont(new Font("Arial", Font.PLAIN, 14));
        painelPrincipal.add(txtIdade);

        JLabel lblRetorno = new JLabel("Retorno do Servidor");
        lblRetorno.setBounds(20, 160, 200, 25);
        lblRetorno.setFont(new Font("Arial", Font.PLAIN, 14));
        painelPrincipal.add(lblRetorno);

        txtRetorno = new JTextArea();
        txtRetorno.setFont(new Font("Arial", Font.PLAIN, 13));
        txtRetorno.setEditable(false);
        txtRetorno.setLineWrap(true);
        txtRetorno.setWrapStyleWord(true);
        txtRetorno.setBackground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(txtRetorno);
        scrollPane.setBounds(20, 190, 590, 140);
        painelPrincipal.add(scrollPane);

        btnEnviar = new JButton("Enviar");
        btnEnviar.setBounds(500, 350, 110, 35);
        btnEnviar.setFont(new Font("Arial", Font.BOLD, 14));
        btnEnviar.setBackground(new Color(0, 120, 215));
        btnEnviar.setForeground(Color.WHITE);
        btnEnviar.setFocusPainted(false);
        btnEnviar.setBorderPainted(false);
        btnEnviar.setOpaque(true);
        btnEnviar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnEnviar.addActionListener(new ActionListener() {
        	
            public void actionPerformed(ActionEvent e) {
            	
                enviarPessoa();
            }
        });
        
        painelPrincipal.add(btnEnviar);

        add(painelPrincipal);
    }

    private void enviarPessoa() {
    	
        String nome = txtNome.getText().trim();
        String idadeStr = txtIdade.getText().trim();

        if (nome.isEmpty()) {
        	
            JOptionPane.showMessageDialog(this, 
                "Por favor, informe o nome!", 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
            
            txtNome.requestFocus();
            
            return;
        }

        if (idadeStr.isEmpty()) {
        	
            JOptionPane.showMessageDialog(this, 
                "Por favor, informe a idade!", 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
            
            txtIdade.requestFocus();
            
            return;
        }

        int idade;
        
        try {
        	
            idade = Integer.parseInt(idadeStr);
            
            if (idade < 0 || idade > 150) {
            	
                throw new NumberFormatException();
                
            }
            
        } catch (NumberFormatException ex) {
        	
            JOptionPane.showMessageDialog(this, 
                "Por favor, informe uma idade válida (0-150)!", 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
            
            txtIdade.requestFocus();
            
            return;
        }

        btnEnviar.setEnabled(false);
        txtRetorno.setText("Conectando ao servidor...\n");

        final String nomeFinal = nome;
        final int idadeFinal = idade;

        Thread thread = new Thread(new Runnable() {
        	
            public void run() {
            	
                Socket socket = null;
                ObjectOutputStream out = null;
                ObjectInputStream in = null;
                
                try {
                	
                    socket = new Socket(HOST, PORTA);
                    out = new ObjectOutputStream(socket.getOutputStream());
                    in = new ObjectInputStream(socket.getInputStream());
                    
                    Pessoa pessoa = new Pessoa(nomeFinal, idadeFinal);
                    out.writeObject(pessoa);
                    out.flush();

                    SwingUtilities.invokeLater(new Runnable() {
                    	
                        public void run() {
                        	
                            txtRetorno.append("Dados enviados ao servidor...\n");
                        }
                    });

                    String resposta = (String) in.readObject();
                    
                    final String respostaFinal = resposta;
                    
                    SwingUtilities.invokeLater(new Runnable() {
                    	
                        public void run() {
                            txtRetorno.append(respostaFinal);
                            btnEnviar.setEnabled(true);
                            
                        }
                        
                    });

                } catch (UnknownHostException ex) {
                	
                    SwingUtilities.invokeLater(new Runnable() {
                    	
                        public void run() {
                        	
                            txtRetorno.setText("Erro: Host não encontrado!");
                            btnEnviar.setEnabled(true);
                            
                        }
                    
                    });
                    
                } catch (IOException ex) {
                	
                    final String mensagemErro = ex.getMessage();
                    
                    SwingUtilities.invokeLater(new Runnable() {
                    	
                        public void run() {
                        	
                            txtRetorno.setText("Erro de conexão!\n\nCertifique-se de que:\n1. O Servidor está rodando\n2. A porta 12345 está liberada\n\nDetalhes: " + mensagemErro);
                            
                            btnEnviar.setEnabled(true);
                            
                        }
                        
                    });
                    
                } catch (ClassNotFoundException ex) {
                	
                    SwingUtilities.invokeLater(new Runnable() {
                    	
                        public void run() {
                        	
                            txtRetorno.setText("Erro ao receber resposta do servidor!");
                            btnEnviar.setEnabled(true);
                            
                        }
                        
                    });
                    
                } finally {
                	
                    try {
                    	
                        if (in != null) in.close();
                        
                        if (out != null) out.close();
                        
                        if (socket != null) socket.close();
                        
                    } catch (IOException e) {
                    	
                        e.printStackTrace();
                    }
                }
            }
        });
        
        thread.start();
        
    }

    public static void main(String[] args) {
    	
        SwingUtilities.invokeLater(new Runnable() {
        	
            public void run() {
            	
                try {
                	
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                    
                } catch (Exception e) {
                	
                    e.printStackTrace();
                    
                }
                
                Cliente frame = new Cliente();
                
                frame.setVisible(true);
                
            }
        });
    }
}