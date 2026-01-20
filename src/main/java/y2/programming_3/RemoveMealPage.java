package y2.programming_3;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;

public class RemoveMealPage {
    static MyPanel frame = new MyPanel() ;
    static void Refresh () {
        frame.removeAll() ;
        frame.revalidate();
        frame.repaint();
        frame.setBounds(200 , 0 , 1270 , 870) ;

        JLabel label = new JLabel("Choose the type of the meal you want to remove.") ;
        label.setFont(new Font("" , Font.PLAIN , 26));
        label.setForeground(Color.DARK_GRAY);
        label.setBounds(410 , 140 , 600 , 100);
        frame.add(label);
        
        MyButton mainMenu = new MyButton("Main menu");
        MyButton Drink = new MyButton("Drink");
        MyButton Dessert = new MyButton("Dessert");
        
        mainMenu.setBounds(360 , 360 , 140 , 40);
        mainMenu.setBackground(Color.DARK_GRAY);
        mainMenu.label.setForeground(Color.WHITE);
        frame.add(mainMenu); 
        mainMenu.addActionListener(e->{
            frame.setVisible(false);
            MainMenuPage.Refresh();
            MainMenuPage.frame.setVisible(true);
        });
        
        Drink.setBounds(580 , 360 , 140 , 40);
        Drink.setBackground(Color.DARK_GRAY);
        Drink.label.setForeground(Color.WHITE);
        frame.add(Drink); 
        Drink.addActionListener(e->{
            frame.setVisible(false);
            DrinksPage.Refresh();
            DrinksPage.frame.setVisible(true);
        });
        
        Dessert.setBounds(800 , 360 , 140 , 40);
        Dessert.setBackground(Color.DARK_GRAY);
        Dessert.label.setForeground(Color.WHITE);
        frame.add(Dessert) ;
        Dessert.addActionListener(e->{
            frame.setVisible(false);
            DessertsPage.Refresh();
            DessertsPage.frame.setVisible(true);
        });
        frame.setVisible(false);
    }
}
