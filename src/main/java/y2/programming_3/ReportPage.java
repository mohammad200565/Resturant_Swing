package y2.programming_3;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class ReportPage {
    static MyPanel frame = new MyPanel() ;
    static String mostMeal = "meow";
    static int count = -1;
    static void Refresh () {
        count = -1;
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");    
        String date = formatter.format(new Date());
        frame.removeAll() ;
        frame.revalidate();
        frame.repaint();
        frame.setBounds(200 , 0 , 1270 , 870);
        JPanel meals = DisplayMeals("Meals:", GetAllMeals.getMeals());
        meals.setLocation(10, 0);
        frame.add(meals);
        JPanel drinks = DisplayMeals("Drinks:", GetAllMeals.getDrinks());
        drinks.setLocation(370, 0);
        frame.add(drinks);
        JPanel Desserts = DisplayMeals("Desserts:", GetAllMeals.getDesserts());
        Desserts.setLocation(730, 0);
        frame.add(Desserts);
        int s = 0;
        ArrayList<User> A = GetAllUsernames.getUsers();
        User daim = new User();
        int cnt = 0;
        for(User user:A) {
            if(cnt < user.cnt) {
                daim = user;
                cnt = user.cnt;
            }
            for(int i=1;i<=user.cnt;i++) {
                Order o = new Order();
                o.Scan(user.name, i);
                if(formatter.format(o.date).equals(date) && o.state.equals("Finished") )
                    s += o.total;
            }
        }
        JPanel panel = new JPanel();
        panel.setBackground(Color.GRAY);
        panel.setBounds(10,650,400,150);
        panel.setLayout(new GridLayout(3,1));
        MyLabel totalIncome = new MyLabel("daily income:   " + s);
        MyLabel customer = new MyLabel("most frequent customer:   " + daim.name);
        MyLabel meal = new MyLabel("most meal ordered:   " + mostMeal);
        panel.add(totalIncome);
        panel.add(meal);
        panel.add(customer);
        frame.add(panel);
        frame.setVisible(false);
    }
    static JPanel DisplayMeals(String str, ArrayList<String> A) {
        JPanel P = new JPanel();
        P.setLayout(new GridLayout(A.size() + 1,2));
        P.setSize(new Dimension(350 , 600));

        MyLabel label1 = new MyLabel(str);
        MyLabel label2 = new MyLabel("Quantity");
        P.add(label1);
        P.add(label2);

        for(String name:A) {
            MyLabel label = new MyLabel(name);
            int num = Employee.count(name);
            MyLabel quant = new MyLabel("" + num);
            if(num > count) {
                count = num;
                mostMeal = name;
            }
            P.add(label);
            P.add(quant);
        }
        P.setBackground(Color.GRAY);
        return P;
    }
}
