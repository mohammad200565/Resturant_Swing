package y2.programming_3;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;

public class ContactUsPage {
    static MyPanel frame = new MyPanel() ;
    static void Refresh () {
        frame.removeAll() ;
        frame.revalidate();
        frame.repaint();
        frame.add(Welcoming.PutWelcoming()) ;
        frame.setBounds(200 , 0 , 1270 , 870) ;
        
        MyPanel Dialog = new MyPanel(30);
        Dialog.setBounds(400 , 250 , 500 , 300);
        Dialog.setBackground(Color.DARK_GRAY);
        Dialog.setLayout(null) ;

        JLabel Wael = new JLabel("Wael Zaiback: 00963984058198"); 
        Wael.setFont(new Font("" , Font.BOLD , 18));
        Wael.setForeground(Color.WHITE);
        Wael.setBounds(50 , 160 , 400 , 40);
        Dialog.add(Wael);

        JLabel Homsi = new JLabel("Mohammad Alhomsi: 00963935038135") ;
        Homsi.setFont(new Font("" , Font.BOLD , 18));
        Homsi.setForeground(Color.WHITE);
        Homsi.setBounds(50 , 100 , 400 , 40);
        Dialog.add(Homsi) ;

        JLabel Haboosh = new JLabel("Mohammad Haboosh: 00963943885435") ;
        Haboosh.setBounds(50 , 40 , 400 , 40);
        Haboosh.setFont(new Font("" , Font.BOLD , 18));
        Haboosh.setForeground(Color.WHITE);
        Dialog.add(Haboosh) ;

        Dialog.setVisible(true);
        frame.add(Dialog) ;
        frame.setVisible(false);
    }
}
