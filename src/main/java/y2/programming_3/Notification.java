package y2.programming_3;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class Notification extends JPanel{
    int y = -80;

    Notification(String s) {
        this(s,1000,50);
        setLocation(150,y);
    }

    Notification(String s, int width, int height) {
        setLayout(null);
        setBounds(0, y, width, height);
        setBackground(new Color(255,0,0));
        JLabel jl = new JLabel(s);
        jl.setFont(new Font("", Font.BOLD, 27));
        jl.setForeground(new Color(255,255,255));
        jl.setSize(width,height);
        jl.setVerticalAlignment(JButton.CENTER);
        jl.setHorizontalAlignment(JButton.CENTER);
        add(jl);
    }
    void visible() {
        Thread cur = new NotificationThread();
        cur.start();
    }
    class NotificationThread extends Thread {
        @Override
        public synchronized void run () {
            ActionListener first = new ActionListener() {
                public void actionPerformed(ActionEvent arg0) {
                    setLocation(getX(), y);
                    y+=3;
                }
            };
            ActionListener last = new ActionListener() {
                public void actionPerformed(ActionEvent arg0) {
                    setLocation(getX(), y);
                    y-=3;
                }
            };
            Timer timer = new Timer(1, first);
            timer.start();
            while(true) {
                if(y >= 0) {
                    timer.stop();
                    break;
                }
                else {
                    // do not erase the next line because it is important
                    System.out.print("");
                }
            }
            try {
                sleep(1500);
            } catch (Exception e) {}
            timer = new Timer(1, last);
            timer.start();
            while(true) {
            if(y <= -80) {
                    timer.stop();
                    break;
                }
                else {
                    // do not erase the next line because it is important
                    System.out.print("");
                }
            }
        }
    }
}

