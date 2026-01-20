package y2.programming_3;

import java.awt.*;
import java.util.ArrayList;

import javax.swing.*;

class UsersSidePanel {
    static MyPanel panel = new MyPanel() ;
    static MyPanel mainPanel = new MyPanel() ;
    static void Refresh() {
        panel.removeAll();
        panel.revalidate();
        panel.repaint();
        panel.setLayout(null);
        ArrayList<User> users = GetAllUsernames.getUsers();
        panel.setBounds(10,20,300 , Math.max(users.size()*50, 830));
        
        JPanel P = new JPanel();
        P.setPreferredSize(new Dimension(300 , 830));
        P.setLayout(null);
        P.setBackground(Color.GRAY);
        MyScroll SP = new MyScroll(P);
        SP.getViewport().setBackground(panel.getBackground());
        SP.setBounds(0,0,300,830);
        panel.add(SP);
        
        int y = 0;
        for(User user:users) {
            MyButton button = new MyButton(user.name, 0);
            button.setBackground(null);
            button.label.setForeground(Color.WHITE);
            button.setForeground(new Color(0,0,0,0));
            DisplayOrdersOfAccount(user);
            button.setBounds(0,y,300,50);
            button.addActionListener(e->{
                DisplayOrdersOfAccount(user);
            });
            P.add(button);
            y += 50;
        }

        panel.setVisible(true) ;
    }

    static void DisplayOrdersOfAccount(User user) {
        mainPanel.removeAll();
        mainPanel.revalidate();
        mainPanel.repaint();
        if(Programming_3.user.isEmployee) mainPanel.setBounds(400, 20, 660, 830);
        else mainPanel.setBounds(150, 20, 970, 830);
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setLayout(null);

        JPanel P = new JPanel();
        P.setBackground(mainPanel.getBackground());
        if(Programming_3.user.isEmployee) P.setPreferredSize(new Dimension(660 , Math.max(((user.cnt+1)/2)*470+20,830)));
        else P.setPreferredSize(new Dimension(970 , Math.max(((user.cnt+2)/3)*470+20,830)));
        P.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        MyScroll SP = new MyScroll(P);
        SP.getViewport().setBackground(mainPanel.getBackground());
        if(Programming_3.user.isEmployee) SP.setBounds(0,0,660,830);
        else SP.setBounds(0,0,970,830);
        mainPanel.add(SP);

        mainPanel.setFont(new Font("", Font.BOLD, 16));
        for ( int i = 1; i<=user.cnt; i++) {
            Panel total = new Panel();
            total.setLayout(null);
            total.setPreferredSize(new Dimension(300,460));
            Order o = new Order();
            o.Scan(user.name, i);
            Panel dis = o.DisplayOrder(300, 400);
            MyButton change;
            if(Programming_3.user.isEmployee) {
                change = new MyButton("Change State");
                change.setBackground(Color.DARK_GRAY);
                if(o.state.equals("Canceled")) {
                    change.setEnabled(false);
                    change.setBackground(Color.GRAY);
                }
            }
            else {
                change = new MyButton("Cancel");
                change.setBackground(Color.DARK_GRAY);
                change.label.setForeground(Color.WHITE);
                if(!o.state.equals("New")) {
                    change.setEnabled(false);
                    change.setBackground(Color.GRAY);
                }
            }
            change.setBounds(70,410,160,40);
            change.addActionListener(e->{
                if(Programming_3.user.isEmployee) {
                    String options[] = {"Finished", "BeingPrepared", "Canceled"};
                    var newState = JOptionPane.showOptionDialog(mainPanel, "Choose the new state", "Changing state", 0, 3, null, options, options[0]);
                    if ( newState != JOptionPane.CLOSED_OPTION ) {
                        o.state = options[newState];
                        o.save();
                    }
                }
                else {
                    o.state = "Canceled";
                    o.save();
                }
                DisplayOrdersPage.Refresh();
                DisplayOrdersPage.frame.setVisible(true);
            });
            total.add(dis);
            total.add(change);
            P.add(total);
        }
    }
}

public class DisplayOrdersPage {
    static MyPanel frame = new MyPanel() ;
    static void Refresh () {
        frame.removeAll() ;
        frame.revalidate();
        frame.repaint();
        frame.setBounds(200 , 0 , 1270 , 870) ;

        frame.add(UsersSidePanel.mainPanel);
        if(Programming_3.user.isEmployee) {
            UsersSidePanel.Refresh();
            frame.add(UsersSidePanel.panel);
        }
        else {
            UsersSidePanel.DisplayOrdersOfAccount(Programming_3.user);
        }
        // add the orders panels here Hommosi :)
        
        frame.setVisible(false) ;
    }
}
