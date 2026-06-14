package App2;
import javax.swing.*;
import java.awt.*;

public class CadastroDialog extends JDialog {

    private JTextField nomeField;
    private JTextField emailField;
    private JTextField tipoField;
    private JPasswordField senhaField;
    private boolean confirmado;

    public CadastroDialog(JFrame parent){

        super(parent,"Cadastrar Usuário",true);

        setSize(300,250);
        setLayout(new GridLayout(5,2));

        add(new JLabel("Nome"));
        nomeField = new JTextField();
        add(nomeField);

        add(new JLabel("Email"));
        emailField = new JTextField();
        add(emailField);

        add(new JLabel("Senha"));
        senhaField = new JPasswordField();
        add(senhaField);

        add(new JLabel("Tipo"));
        tipoField = new JTextField();
        add(tipoField);

        JButton confirmar = new JButton("Cadastrar");

        confirmar.addActionListener(e -> {
            confirmado = true;
            dispose();
        });

        add(confirmar);
        setLocationRelativeTo(parent);
    }
    public String getNome(){
        return nomeField.getText();
    }

    public String getEmail(){
        return emailField.getText();
    }

    public String getSenha(){
        char[] traduzido= senhaField.getPassword();
        return new String(traduzido);
    }

    public String getTipo(){
        return tipoField.getText();
    }

    public boolean foiConfirmado(){
        return confirmado;
    }
}