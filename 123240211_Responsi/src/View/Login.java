/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;
import Controller.ControllerUser;
import javax.swing.*; import java.awt.*;
/**
 *
 * @author Lab Informatika
 */
public class LoginView extends JFrame{
    private JTextField txtUsername = JTextField(15);
    private JPasswordField txtJPassword = new JPasswordField(15);
    private JLabel lblStatus = new JLabel(" ");
    
    public LoginView(){
        setTitle("Selamat Datang");
        setSize(350, 230); setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets=new Insets(5,5,5,5);
        g.fill=GridBagConstraints.HORIZONTAL;
        JLabel title=new JLabel("Login Sistem",SwingConstants.CENTER);
        title.setFont(new Font("Arial",Font.BOLD,16));
        g.gridx=0;g.gridy=0;g.gridwidth=2; add(title,g);
        g.gridwidth=1;
        g.gridx=0;g.gridy=1; add(new JLabel("Username:"),g);
        g.gridx=1; add(txtUsername,g);
        g.gridx=0;g.gridy=2; add(new JLabel("Password:"),g);
        g.gridx=1; add(txtJPassword,g);
        JButton btnLogin=new JButton("Login");
        g.gridx=0;g.gridy=3;g.gridwidth=2; add(btnLogin,g);
        lblStatus.setForeground(Color.RED);
        g.gridy=4; add(lblStatus,g);
        btnLogin.addActionListener(e -> {
            String u=txtUsername.getText().trim();
            String p=new String(txtJPassword.getPassword()).trim();
            if(u.isEmpty()||p.isEmpty()){
            lblStatus.setText("Tidak Boleh Kosong"); return;
        }
        try{
            String logged = ControllerUser.login(u,p);
            if(logged!=null){
                new MenuView(logged).setVisible(true); dispose();
            }else {
                lblStatus.setText("Username/Password salah");
                txtJPassword.setText("");
            }
        }   catch(Exception ex){
            lblStatus.setText("Error: "+ex.getMessage());
        }
        }
        
    }
    
}
