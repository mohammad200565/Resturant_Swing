package y2.programming_3;

import java.awt.*;
import javax.swing.JLabel;

public class AddMealPage {
    static MyPanel frame = new MyPanel() ;
    static void Refresh () {
        frame.removeAll() ;
        frame.revalidate();
        frame.repaint();
        frame.setBounds(200 , 0 , 1270 , 870) ;
        
        JLabel label = new JLabel("Choose the type of the meal you want to add.") ;
        label.setFont(new Font("" , Font.PLAIN , 26));
        label.setForeground(Color.DARK_GRAY);
        label.setBounds(410 , 40 , 600 , 100);
        frame.add(label) ;
        
        MyButton mainMenu = new MyButton("Main menu") ;
        MyButton Drink = new MyButton("Drink") ;
        MyButton Dessert = new MyButton("Dessert") ;
        
        mainMenu.setBounds(360 , 160 , 140 , 40);
        mainMenu.setBackground(Color.DARK_GRAY);
        mainMenu.label.setForeground(Color.WHITE);
        mainMenu.addActionListener(e->{
            mainMenu.setBackground(Color.GRAY);
            Drink.setBackground(Color.GRAY);
            Dessert.setBackground(Color.GRAY) ;
            mainMenu.setEnabled(false) ;
            Drink.setEnabled(false) ;
            Dessert.setEnabled(false) ;
            LSInDialog.AddMealToMenu(0);
            frame.add(LSInDialog.AddMeal) ;
            frame.revalidate();
            frame.repaint() ;
        });
        
        Drink.setBounds(580 , 160 , 140 , 40);
        Drink.setBackground(Color.DARK_GRAY);
        Drink.label.setForeground(Color.WHITE);
        Drink.addActionListener(e->{
            mainMenu.setBackground(Color.GRAY);
            Drink.setBackground(Color.GRAY);
            Dessert.setBackground(Color.GRAY) ;
            mainMenu.setEnabled(false) ;
            Drink.setEnabled(false) ;
            Dessert.setEnabled(false) ;
            LSInDialog.AddMealToMenu(1);
            frame.add(LSInDialog.AddMeal) ;
            frame.revalidate();
            frame.repaint() ;
        });
        
        Dessert.setBounds(800 , 160 , 140 , 40);
        Dessert.setBackground(Color.DARK_GRAY);
        Dessert.label.setForeground(Color.WHITE);
        Dessert.addActionListener(e->{
            mainMenu.setBackground(Color.GRAY);
            Drink.setBackground(Color.GRAY);
            Dessert.setBackground(Color.GRAY) ;
            mainMenu.setEnabled(false) ;
            Drink.setEnabled(false) ;
            Dessert.setEnabled(false) ;
            LSInDialog.AddMealToMenu(2);
            frame.add(LSInDialog.AddMeal) ;
            frame.revalidate();
            frame.repaint() ;
        });
        
        frame.add(mainMenu) ; frame.add(Drink) ; frame.add(Dessert) ;
        frame.setVisible(false);
    }
}
