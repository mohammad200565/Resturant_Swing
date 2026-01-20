package y2.programming_3;

import java.awt.Color;
import java.awt.Font;
import java.io.BufferedReader;
import java.io.FileReader;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import static y2.programming_3.NewOrderButtons.Bi;
import static y2.programming_3.NewOrderButtons.Bo;

class EditOrderPanel {
    static MyPanel EditOrder() {
        MyPanel panel = new MyPanel(30) ;
        panel.setBounds(350, 300, 600, 250);
        panel.setBackground(Color.DARK_GRAY);
        panel.setLayout(null);
        
        JTextField Order = new JTextField() ;
        Order.setBounds(150 , 30 , 300 , 40) ;
        panel.add(Order) ;
        
        MyButton Edit = new MyButton("Edit" , 0);
        Edit.setBounds(260 , 150 , 80 , 40) ;
        Edit.label.setForeground(Color.WHITE);
        Edit.setForeground(Color.DARK_GRAY) ;
        Edit.label.setFont(new Font("" , Font.BOLD , 24)) ;
        Edit.setBackground(new Color(0 , 0 , 0 , 0));
        
        Edit.addActionListener(e->{
            String S = Order.getText();
            int num = 0 ; boolean ok = false ;
            try {
                num = Integer.parseInt(S) ;
                if ( num > Programming_3.user.cnt || num <= 0 ) {
                    Notification not = new Notification("There is no order with number " + String.valueOf(num));
                    EditOrderPage.frame.add(not);
                    not.visible();
                }
                ok = true;
            }
            catch ( Exception ex ) {
                Notification not = new Notification("You need to enter integer value" + String.valueOf(num));
                EditOrderPage.frame.add(not);
                not.visible();
            }
            
            if ( ok ) {
                String Folder = "Customers\\" + Programming_3.user.name + "\\" + String.valueOf(num) ;
                BufferedReader R ;
                String det = null ;
                try { 
                    R = new BufferedReader(new FileReader(Folder+".txt")); 
                    det = R.readLine();
                }
                catch ( Exception ex ) {}
                
                if ( det.equals("BeingPrepared") ) {
                    Notification not = new Notification("Sorry, the order is already being prepared.");
                    EditOrderPage.frame.add(not);
                    not.visible();
                } 
                else if ( det.equals("Finished") ) {
                    Notification not = new Notification("Sorry, the order is finished and on way to you.");
                    EditOrderPage.frame.add(not);
                    not.visible();
                }
                else if ( det.equals("Canceled") ) {
                    Notification not = new Notification("the order is already canceled.");
                    EditOrderPage.frame.add(not);
                    not.visible();
                }
                else {
                    Bi.setBackground(Color.WHITE);
                    Bo.setBackground(Color.WHITE);
                    Bi.setEnabled(true);
                    Bo.setEnabled(true);
                    Customer.o.Scan(Programming_3.user.name, num);
                } 
                Order.setText("");
            }
        });
        panel.add(Edit) ;
        
        return panel ;
    }
    
    static JButton InsideRest() {
        Bi = new MyButton("Inside restaurant") ;
        Bi.label.setForeground(Color.DARK_GRAY);
        Bi.setForeground(Color.DARK_GRAY) ;
        Bi.label.setFont(new Font("" , Font.BOLD , 16)) ;
        Bi.setBackground(Color.GRAY);
        Bi.setBounds(400 , 500 , 200 , 40);
        Bi.setFocusable(false) ;
        Bi.setEnabled(false);
        
        Bi.addActionListener(e->{
            SidePanel.isEditOrderPressed = true ;
            Customer.o.place = "Inside Restaurant";
            Programming_3.setFalse() ;
            HomePage.Refresh();
            SidePanel.Refresh();
            HomePage.frame.setVisible(true);
        });
        
        return Bi ;
    }
    
    static JButton OutsideRest() {
        Bo = new MyButton("Outside restaurant") ;
        Bo.label.setForeground(Color.DARK_GRAY);
        Bo.setForeground(Color.DARK_GRAY) ;
        Bo.label.setFont(new Font("" , Font.BOLD , 16)) ;
        Bo.setBackground(Color.GRAY);
        Bo.setBounds(700 , 500 , 200 , 40);
        Bo.setFocusable(false) ;
        Bo.setEnabled(false);
        
        Bo.addActionListener(e->{
            String S = JOptionPane.showInputDialog(null, "Pleas enter your address", "Outside order", 3);
            if ( S != null && S.length() > 0 ) {
                SidePanel.isEditOrderPressed = true ;
                Customer.o.place = S;
                Programming_3.setFalse() ;
                HomePage.Refresh();
                SidePanel.Refresh();
                HomePage.frame.setVisible(true);
            }
        });
        
        return Bo ;
    }
}

public class EditOrderPage {
    static MyPanel frame = new MyPanel() ;
    static void Refresh () {
        frame.removeAll() ;
        frame.revalidate();
        frame.repaint();
        frame.setBounds(200 , 0 , 1270 , 870);
        frame.add(Welcoming.PutUserName()) ;
        frame.add(Welcoming.PutEditOrder()) ;
        
        frame.add(EditOrderPanel.InsideRest()) ;
        frame.add(EditOrderPanel.OutsideRest()) ;
        frame.add(EditOrderPanel.EditOrder()) ;
        
        frame.setVisible(false) ;
    }
}
