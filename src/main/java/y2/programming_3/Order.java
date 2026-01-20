package y2.programming_3;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.swing.*;
import java.awt.*;

public class Order {
    String Name, state, place;
    int tip = 0, total = 0, ID;
    ArrayList<Orders> meals = new ArrayList<Orders>();
    Date date;
    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");    
    Order() {
        Name = Programming_3.user.name;
        state = "New";
        place = "";
        ID = Programming_3.user.cnt + 1;
        date = new Date();
    }

    void Scan(String Name, int Id) {
        ID = Id;
        this.Name = Name;
        meals = new ArrayList<Orders>();
        File file = new File("Customers/" + Name + "/" + ID + ".txt");
        if(!file.exists()) {
            return;
        }
        try {
            FileReader rr = new FileReader(file);
            BufferedReader R = new BufferedReader(rr);
            state = R.readLine();
            place = R.readLine();
            String s = R.readLine();
            int NumOfMeals = Integer.parseInt(s);
            for(int j=1;j<=NumOfMeals;j++) {
                Orders o = new Orders();
                o.Name = R.readLine();
                s = R.readLine();
                o.quantity = Integer.parseInt(s);
                s = R.readLine();
                o.price = Integer.parseInt(s);
                meals.add(o);
            }
            s = R.readLine();
            tip = Integer.parseInt(s);
            s = R.readLine();
            total = Integer.parseInt(s);
            s = R.readLine();
            date = formatter.parse(s);
            R.close();
        }
        catch (Exception ex) {}
    }

    void addMeal(Orders o){
        total += o.price*o.quantity;
        for(Orders cur:meals) {
            if(cur.Name.equals(o.Name)) {
                o.quantity += cur.quantity;
                meals.remove(cur);
                break;
            }
        }
        meals.add(o);
    }

    void removeMeal(String Name){
        for(Orders o:meals) {
            if(Name.equals(o.Name)) {
                meals.remove(o);
                total -= o.price*o.quantity;
                break;
            }
        }
    }

    Panel DisplayOrder(int ww, int height) {
        int h = 30, w = 60;
        int width = ww-w;
        Panel P = new Panel();
        P.setBounds(0,0,width+w,height);
        P.setLayout(null);
        Color first, fontColor = Color.WHITE;
        if ( state.equals("New") ){
            P.setBackground(Color.GRAY);
            first = Color.DARK_GRAY;
        }
        else {
            P.setBackground(Color.DARK_GRAY);
            first = Color.GRAY;
        }
        JLabel JNAME = new JLabel("  Name:");
        JNAME.setBounds(0,0,w,h);
        JNAME.setForeground(fontColor);
        P.add(JNAME);
        MyLabel JName = new MyLabel(Name);
        JName.setBounds(w,0,width,h);
        P.add(JName);
        JPanel P1 = new JPanel();
        P1.setBounds(0,0,width+w,h);
        P1.setBackground(first);
        P.add(P1);

        JLabel JID = new JLabel("  ID:");
        JID.setBounds(0,h,w,h);
        JID.setForeground(fontColor);
        P.add(JID);
        MyLabel JId = new MyLabel("" + ID);
        JId.setBounds(w,h,width,h);
        P.add(JId);
        
        JLabel JSTATE = new JLabel("  State:");
        JSTATE.setBounds(0,2*h,w,h);
        JSTATE.setForeground(fontColor);
        P.add(JSTATE);
        MyLabel Jstate = new MyLabel(state);
        Jstate.setBounds(w,2*h,width,h);
        P.add(Jstate);
        JPanel P2 = new JPanel();
        P2.setBounds(0,2*h,width+w,h);
        P2.setBackground(first);
        P.add(P2);
        
        JLabel JDIS = new JLabel("  Place:");
        JDIS.setBounds(0,3*h,w+20,h);
        JDIS.setForeground(fontColor);
        P.add(JDIS);
        MyLabel JDis = new MyLabel(place);
        JDis.setBounds(w,3*h,width,h);
        P.add(JDis);

        String strMeals = "<html>";
        String strPrice = "<html>";

        for(Orders o:meals) {
            strMeals += o.Name + "  " + o.quantity +  "<br>";
            strPrice += o.price + " SP<br>";
        }

        JLabel JMEALS = new JLabel("  Meals:");
        JMEALS.setBounds(0,4*h,width,h);
        JMEALS.setForeground(fontColor);
        P.add(JMEALS);
        JLabel Jmeals = new JLabel(strMeals);
        Jmeals.setVerticalAlignment(JLabel.NORTH);
        Jmeals.setBounds(5,5*h,width,height - 7*h);
        Jmeals.setForeground(fontColor);
        P.add(Jmeals);
        JLabel JPrices = new JLabel(strPrice);
        JPrices.setVerticalAlignment(JLabel.NORTH);
        JPrices.setBounds(width,5*h,w,height - 7*h);
        JPrices.setForeground(fontColor);
        P.add(JPrices);
        JPanel P4 = new JPanel();
        P4.setBounds(0,4*h,width+w,height - 7*h);
        P4.setBackground(first);
        P.add(P4);

        JLabel JTIP = new JLabel("  Tip:");
        JTIP.setBounds(0,height-3*h,w,h);
        JTIP.setForeground(fontColor);
        P.add(JTIP);
        MyLabel Jtip = new MyLabel("" + tip);
        Jtip.setBounds(w,height-3*h,width,h);
        P.add(Jtip);

        JLabel JPRICE = new JLabel("  Price:");
        JPRICE.setBounds(0,height-2*h,w,h);
        JPRICE.setForeground(fontColor);
        P.add(JPRICE);
        MyLabel JPrice = new MyLabel("" + total);
        JPrice.setBounds(w,height-2*h,width,h);
        P.add(JPrice);
        JPanel P3 = new JPanel();
        P3.setBounds(0,height-2*h,width+w,h);
        P3.setBackground(first);
        P.add(P3);

        JLabel JDATE = new JLabel("  Date:");
        JDATE.setBounds(0,height-h,w,h);
        JDATE.setForeground(fontColor);
        P.add(JDATE);
        MyLabel JDate = new MyLabel("" + formatter.format(date));
        JDate.setBounds(w,height-h,width,h);
        P.add(JDate);

        P.setVisible(true);
        return P;
    }

    void save() {
        try {
            FileWriter file = new FileWriter("Customers/" + Name + "/" + ID + ".txt");
            file.write(state + "\n");
            file.write(place + "\n");
            file.write(meals.size() + "\n");
            for(Orders o:meals) {
                file.write(o.Name + "\n");
                file.write(o.quantity + "\n");
                file.write(o.price + "\n");
            }
            file.write(tip + "\n");
            file.write(total + "\n");
            file.write(formatter.format(date) + "\n");
            file.close();
        }
        catch (Exception ex) {}
    }
    
}

class Orders {
    String Name;
    int quantity;
    int price;

    Orders() {}

    Orders (String Name , int quantity, int price) {
        this.Name = Name ;
        this.quantity = quantity ;
        this.price = price;
    }
}
