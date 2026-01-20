package y2.programming_3;

import java.awt.*;
import java.io.*;
import javax.swing.*;

class InquiryPanel {
    
    static MyPanel Inquiry() {
        MyPanel panel = new MyPanel(30) ;
        panel.setBounds(350, 300, 600, 250);
        panel.setBackground(Color.DARK_GRAY);
        panel.setLayout(null);
        
        JTextField Order = new JTextField() ;
        Order.setBounds(150 , 80 , 300 , 40) ;
        panel.add(Order);
        
        MyButton button = new MyButton("Inquiry" , 0) ;
        button.setBounds(250 , 150 , 80 , 40) ;
        button.label.setForeground(Color.WHITE);
        button.setForeground(Color.DARK_GRAY) ;
        button.label.setFont(new Font("" , Font.BOLD , 22)) ;
        button.setBackground(new Color(0 , 0 , 0 , 0));
        
        button.addActionListener(e->{
            Notification not = new Notification("Bkalk ke lbke");
            String S = Order.getText();
            Order.setText("");
            int OrderNumber = -1;
            boolean ok = false;
            try {
                OrderNumber = Integer.parseInt(S);
                if ( OrderNumber > Programming_3.user.cnt || OrderNumber <= 0 ) {
                    not = new Notification("There is no order with number ");
                    not.visible();
                }
                else ok = true;
            }
            catch ( Exception ex ) {
                not = new Notification("You need to enter integer value");
                InquiryPage.frame.add(not,3);
            }
            if ( ok ) {
                try {
                    Reader R = new FileReader("Customers\\"+Programming_3.user.name+"\\" + OrderNumber + ".txt") ;
                    BufferedReader Re = new BufferedReader(R);
                    S = Re.readLine() ;
                    if ( S.equals("New") ) not = new Notification("Your order is not being prepared yet.");
                    else if ( S.equals("BeingPrepared") )  not = new Notification("Your order is being prepared.");
                    else if ( S.equals("Finished") )  not = new Notification("Your order is finished and on way to you.");
                    else not = new Notification("Your order is canceled.");
                    Re.close() ;
                }
                catch ( Exception ex ) {} 
            }
            InquiryPage.frame.add(not);
            not.visible();
        });
        panel.add(button) ;
        
        return panel ;
    }
}

public class InquiryPage {
    static MyPanel frame = new MyPanel() ;
    static void Refresh () {
        frame.removeAll() ;
        frame.revalidate();
        frame.repaint();
        frame.setBounds(200 , 0 , 1270 , 870) ;
        frame.setBackground(null);
        frame.add(Welcoming.PutUserName()) ;
        frame.add(Welcoming.PutInquiry()) ;
        
        frame.add(InquiryPanel.Inquiry()) ;
        frame.setVisible(false) ;
    }
}
