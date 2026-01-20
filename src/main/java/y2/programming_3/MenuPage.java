package y2.programming_3;

import java.awt.*;
import javax.swing.*;


class Buttons {    
    static JButton Put_MainMenu () {      
        ImageIcon img = new ImageIcon("Photos\\Plate.jpg");
        img.getImage().getScaledInstance(300, 200, 0);
        MyButton button = new MyButton("Main Menu");
        button.setBounds(590,300,300,200);
        button.setBackground(new Color(0,0,0,0));
        button.setIcon(img);
        button.setForeground(Color.WHITE);

        button.addActionListener(e->{
            MainMenuPage.frame.setVisible(true);
            MenuPage.frame.setVisible(false);
        });
        
        return button;
    }
    
    static JButton Put_Drinks() {
        ImageIcon img = new ImageIcon("Photos\\Plate.jpg");
        img.getImage().getScaledInstance(300, 200, 0);
        MyButton button = new MyButton("Drinks");
        button.setBounds(250,300,300,200);
        button.setBackground(new Color(0,0,0,0));
        button.setIcon(img);
        button.setForeground(Color.WHITE);

        button.addActionListener(e->{
            DrinksPage.frame.setVisible(true);
            MenuPage.frame.setVisible(false) ;
        });
        
        return button ;
    }
    
    static JButton Put_Deserts() {
        ImageIcon img = new ImageIcon("Photos\\Plate.jpg");
        img.getImage().getScaledInstance(300, 200, 0);
        MyButton button = new MyButton("Deserts");
        button.setBounds(930,300,300,200);
        button.setBackground(new Color(0,0,0,0));
        button.setIcon(img);
        button.setForeground(Color.WHITE);

        button.addActionListener(e->{
            DessertsPage.frame.setVisible(true);
            MenuPage.frame.setVisible(false);
        });
        
        return button;
    }
    
    
    
    
}

public class MenuPage {
    static MyPanel frame = new MyPanel() ;
    MenuPage() {
        frame = new MyPanel();
        frame.setBounds(200 , 0 , 1270 , 870) ;
        
        frame.add(Welcoming.PutWelcoming()) ;
        frame.add(Welcoming.PutOrdering()) ;
        frame.add(Buttons.Put_MainMenu()) ;
        frame.add(Buttons.Put_Drinks()) ;
        frame.add(Buttons.Put_Deserts()) ;
        frame.finalCode();
    }
}
