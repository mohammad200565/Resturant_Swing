package y2.programming_3;

import java.awt.*;
import javax.swing.*;

class NewOrderButtons {
    static MyButton Bn , Bi , Bo;
    static JButton NewOrder() {
        Bn = new MyButton("New order") ;
        Bn.label.setForeground(Color.WHITE);
        Bn.setForeground(Color.WHITE) ;
        Bn.label.setFont(new Font("" , Font.BOLD , 16)) ;
        Bn.setBackground(Color.DARK_GRAY);
        Bn.setBounds(500 , 350 , 200 , 40);
        if ( Programming_3.user.name.equals("") ) Bn.setEnabled(false);
        
        Bn.addActionListener(e->{
            SidePanel.isNewOrderPressed = true ;
            Customer.o = new Order();
            SidePanel.Refresh();
            JOptionPane.showMessageDialog(null, "Your order number is " + String.valueOf(Programming_3.user.cnt+1) , "Order number" , 1);
            Bn.setEnabled(false);
            Bn.setBackground(Color.GRAY) ;
            Bo.setBackground(Color.DARK_GRAY);
            Bi.setBackground(Color.DARK_GRAY);
            Bi.setEnabled(true);
            Bo.setEnabled(true);
        });
        
        return Bn ;
    }
    
    static JButton InsideRest() {
        Bi = new MyButton("Inside restaurant");
        Bi.label.setForeground(Color.WHITE);
        Bi.setForeground(Color.WHITE);
        Bi.label.setFont(new Font("" , Font.BOLD , 16));
        Bi.setBackground(Color.GRAY);
        Bi.setBounds(350 , 450 , 200 , 40);
        Bi.setEnabled(false);
        
        Bi.addActionListener(e->{
            Customer.o.place = "Inside Restaurant";
            Programming_3.setFalse() ;
            HomePage.Refresh();
            SidePanel.Refresh();
            HomePage.frame.setVisible(true);
        });
        
        return Bi ;
    }
    
    static JButton OutsideRest() {
        Bo = new MyButton("Outside restaurant");
        Bo.label.setForeground(Color.WHITE);
        Bo.setForeground(Color.WHITE);
        Bo.label.setFont(new Font("" , Font.BOLD , 16));
        Bo.setBackground(Color.GRAY);
        Bo.setBounds(650 , 450 , 200 , 40);
        Bo.setFocusable(false);
        Bo.setEnabled(false);
        
        Bo.addActionListener(e->{
            String S = JOptionPane.showInputDialog(null, "Pleas enter your address", "Outside order", 3);
            if ( S != null && S.length() > 0 ) {
                Customer.o.place = S;
                Programming_3.setFalse() ;
                HomePage.Refresh();
                SidePanel.Refresh();
                HomePage.frame.setVisible(true);
            }
        });
        
        return Bo;
    }
}

public class NewOrderPage {
    static MyPanel frame = new MyPanel() ;
    static void Refresh () {
        frame.removeAll() ;
        frame.revalidate();
        frame.repaint();
        frame.setBounds(200 , 0 , 1270 , 870) ;
        frame.add(Welcoming.PutOrdering()) ;
        frame.add(Welcoming.PutUserName()) ;
        
        
        frame.add(NewOrderButtons.NewOrder());
        frame.add(NewOrderButtons.InsideRest());
        frame.add(NewOrderButtons.OutsideRest());
        
        frame.setVisible(false) ;
    }
}
