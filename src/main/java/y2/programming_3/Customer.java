package y2.programming_3;

import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.io.Writer;
import java.util.Date;

import javax.swing.*;

class CustomerButtons {
    
    static JButton PutConfirmOrderButton() {
        MyButton button = new MyButton("Confirm order");
        button.setBackground(Color.DARK_GRAY);
        button.setBounds(520 , 500 , 200 , 40);
        button.label.setForeground(Color.WHITE);
        if((SidePanel.isNewOrderPressed || SidePanel.isEditOrderPressed) && !Customer.o.place.equals("") && Customer.o.total != 0) button.setEnabled(true);
        else button.setEnabled(false);
        
        button.addActionListener(e->{
            if(SidePanel.isNewOrderPressed) Programming_3.user.cnt++;
            try {
                Reader Re = new FileReader("Customers\\" + Programming_3.user.name + "\\profile.txt");
                BufferedReader R = new BufferedReader(Re);
                String s = "";
                s += R.readLine() + "\n" + R.readLine() + "\n" + Programming_3.user.cnt + "\n";
                R.close();
                Writer Wr = new FileWriter("Customers\\" + Programming_3.user.name + "\\profile.txt");
                Wr.append(s);
                Wr.close();
                Customer.o.date = new Date();
                Customer.o.save();
            }
            catch (Exception ex) {}
            SidePanel.isNewOrderPressed = false;
            SidePanel.isEditOrderPressed = false;
            Customer.o = new Order();
            Programming_3.setFalse() ;
            SidePanel.Refresh();
            HomePage.Refresh();
            HomePage.frame.setVisible(true) ;
        });
        
        return button ;
    }
    
    static JButton GettingTip() {
        MyButton button = new MyButton("If you want to add a tip");
        button.setBackground(Color.DARK_GRAY);
        button.setBounds(490 , 440 , 260 , 40);
        button.label.setForeground(Color.WHITE);
        
        button.addActionListener(e->{
            String S = JOptionPane.showInputDialog(null, "Pleas enter the tip amount", "Tip", 3);
            int num = 0 ;
            while ( true ) {
                if ( S == null ) break ;
                try {
                    num = Integer.parseInt(S) ;
                }
                catch ( Exception Ex ) {
                    JOptionPane.showMessageDialog(null, "Please enter integer value", "", 0);
                    S = JOptionPane.showInputDialog(null, "Please enter the tip amount", "Tip", 3);
                    continue ;
                }
                break ;
            }
            if ( S != null && num > 0 ) {
                Customer.o.total -= Customer.o.tip;
                Customer.o.tip = num;
                Customer.o.total += Customer.o.tip;
            }
            HomePage.Refresh();
            HomePage.frame.setVisible(true);
        });
        
        return button ;
    }
}

public class Customer {
    
    static MyPanel frame = new MyPanel();
    static Order o = new Order();
    static void Refresh() {
        frame.removeAll();
        frame.revalidate();
        frame.repaint();
        frame.setBounds(0 , 0 , 1270 , 870) ;
        frame.add(Welcoming.PutWelcoming()) ;
        frame.add(Welcoming.PutUserName()) ;
        frame.add(Fatora.fatora) ;
        
        if(SidePanel.isNewOrderPressed || SidePanel.isEditOrderPressed) {
            frame.add(Welcoming.PutDonePhrase()) ;
            frame.add(CustomerButtons.PutConfirmOrderButton()) ;
            frame.add(CustomerButtons.GettingTip()) ;
            Fatora.Refresh();
            Fatora.fatora.setVisible(true);
        }
        else {
            frame.add(Welcoming.putWhatToDoPhrase()) ;
        }
        
        
        frame.setVisible(false);
    }
}
