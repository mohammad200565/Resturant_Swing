package y2.programming_3;

import java.awt.*;
import java.io.*;
import java.awt.image.BufferedImage;  
import javax.swing.*;
import javax.imageio.*;

class ParentMain_Menu {
    String ImagePath , Ingredients , Name;
    int Price;
    ImageIcon img;
    
    ParentMain_Menu ( String ImagePath , String Ingredients , String MainMenuName , int Price ) {
        this.ImagePath = ImagePath;
        this.Ingredients = Ingredients;
        this.Name = MainMenuName;
        this.Price = Price;
        img = new ImageIcon(ImagePath);
        int x = img.getIconWidth();
        int y = img.getIconHeight();
        Image Img = img.getImage().getScaledInstance( 180*x/y , 180 , Image.SCALE_DEFAULT ) ;
        img = new ImageIcon(Img);
    }
    
    Panel PutMain_Menu () {
        
        Panel P = new Panel() ;
        P.setSize(900 , 200);
        P.setLayout(null);
        
        String newing = ""; int cnt = 1 ;
        for(int i=0;i<Ingredients.length();i++) {
            if(Ingredients.charAt(i) == ' ') {
                if(cnt%2 == 0) newing += "<br>";
                cnt++;
            }
            newing += Ingredients.charAt(i);
        }
        String S = "<html>" + Name + "<br>Ingredients:<br>" + newing + "<br> Price: " + Price + "<html>";
        JLabel label = new JLabel(S);
        label.setFont(new Font("" , Font.BOLD , 16));
        label.setVerticalTextPosition(JLabel.CENTER);
        label.setHorizontalTextPosition(JLabel.RIGHT);
        label.setBounds(290, 0, 600 , 200);
        P.add(label);

        JLabel Pimg = new JLabel("", 0);
        Pimg.setBackground(null);
        Pimg.setIcon(img);
        Pimg.setBounds(20,10,250,180);
        P.add(Pimg);
        if(Programming_3.user.isEmployee) {
            MyButton select = new MyButton("Delete");
            select.setBackground(Color.DARK_GRAY);
            select.label.setForeground(Color.WHITE);
            select.setBounds(700 , 60 , 90 , 40);
            select.addActionListener(e -> {
                MainMenuPage.removeMain_Menu(Name);
                MainMenuPage.Refresh();
                MainMenuPage.frame.setVisible(true);
            });
            P.add(select);
    
            // MyButton unselect = new MyButton("Un Choose");
            // unselect.setBounds(690 , 110 , 110 , 40);
            // unselect.addActionListener(e -> {
            //     Customer.o.removeMeal(Name);
            //     MainMenuPage.Refresh();
            //     MainMenuPage.frame.setVisible(true);
            // });
            // P.add(unselect);
        }
        else {
            MyButton select = new MyButton("Choose");
            select.setBackground(Color.DARK_GRAY);
            select.setBounds(700 , 60 , 90 , 40);
            select.addActionListener(e -> {
                int num = 0;
                boolean ok = false ;
                while ( ok == false ) {
                    String str = JOptionPane.showInputDialog(null , "Pleas Enter the quantity you want to order.") ;
                    if ( str == null ) break;
                    try {
                        num = Integer.parseInt(str) ;
                        if ( num < 0 ) {
                            JOptionPane.showMessageDialog(null, "You can't enter negative values" , "Miss infromation" , 0);
                            continue ;
                        }
                        ok = true ;
                    }
                    catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "You have to enter integer value", "Miss information", 0);
                        ok = false ;
                    }
    
                }
                Customer.o.addMeal(new Orders(Name, num, Price));
                Fatora.Refresh();
                Fatora.fatora.setVisible(true);
            });
            P.add(select);
    
            MyButton unselect = new MyButton("Un Choose");
            unselect.setBackground(Color.DARK_GRAY);
            unselect.setBounds(690 , 110 , 110 , 40);
            unselect.addActionListener(e -> {
                Customer.o.removeMeal(Name);
                Fatora.Refresh();
                Fatora.fatora.setVisible(true);
            });
            P.add(unselect);
        }

        return P ;
    }


}

public class MainMenuPage {
    static MyPanel frame = new MyPanel();
    static String path = "MainMenu\\Meals.txt";
    static void Refresh() {
        frame.removeAll() ;
        frame.revalidate();
        frame.repaint();
        frame.setBounds(200 , 0 , 1270 , 870);
        
        if(!Programming_3.user.isEmployee) {
            Fatora.Refresh();
            Fatora.fatora.setVisible(true);
            frame.add(Fatora.fatora) ;
        }

        JPanel P1 = new JPanel() ;
        P1.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        P1.setBackground(Color.WHITE);
        MyScroll SP = new MyScroll(P1);
        SP.getViewport().setBackground(frame.getBackground());
        SP.setHorizontalScrollBarPolicy(MyScroll.HORIZONTAL_SCROLLBAR_NEVER);
        SP.setVerticalScrollBarPolicy(MyScroll.VERTICAL_SCROLLBAR_AS_NEEDED);
        int cnt = 0;
        try { 
            Reader re = new FileReader(path);
            BufferedReader r = new BufferedReader(re);
            String r1,r2,r3,r4;
            while((r1 = r.readLine()) != null) {
                cnt++;
                r2 = r.readLine();
                r3 = r.readLine();
                r4 = r.readLine();
                int p = Integer.parseInt(r4);
                ParentMain_Menu d = new ParentMain_Menu(r2, r3, r1, p);
                P1.add(d.PutMain_Menu());
            }
            r.close();
        }
        catch ( Exception ex ) {}
        P1.setPreferredSize(new Dimension(900 , Math.max(870, cnt*210 + 20)));
        frame.add(SP) ;
        frame.setVisible(false);
    }
    static void addMain_Menu(String Name, String Ingredients, int Price) {
        String ImagePath = Name;
        if(!(new File("Photos/cur.jpg")).exists()) {
            ImagePath = "null";
        }
        else {
            try {
                File to = new File("Photos/" + ImagePath + ".jpg");
                File from = new File("Photos/cur.jpg");
                BufferedImage image = ImageIO.read(from);
                ImageIO.write(image, "jpg", to);
                from.delete();
            }
            catch (Exception ex) {}
        }
        try{
            FileWriter w = new FileWriter(path,true);
            w.append(Name + "\n");
            w.append("Photos/" + ImagePath + ".jpg\n");
            w.append(Ingredients + "\n");
            w.append(Price + "\n");
            w.close();
        }catch(Exception ee) {}
    }
        
    static void removeMain_Menu(String MealName) {
        try{
            Reader rr = new FileReader(path);
            BufferedReader r = new BufferedReader(rr);
            FileWriter wr = new FileWriter("garbage.txt");
            while(true) {
                String s1 = r.readLine();
                String s2 = r.readLine();
                String s3 = r.readLine();
                String s4 = r.readLine();
                if(s3 == null) break;
                if(!s1.equals(MealName)) {
                   wr.write(s1 + "\n"); 
                   wr.write(s2 + "\n"); 
                   wr.write(s3 + "\n"); 
                   wr.write(s4 + "\n"); 
                }
                else {
                    // if(!s2.equals("Photos/null.jpg")) {
                    //     File file = new File(s2);
                    //     file.delete();
                    // }
                }
            }
            wr.close();
            rr = new FileReader("garbage.txt");
            r = new BufferedReader(rr);
            wr = new FileWriter(path);
            while(true) {
                String s = r.readLine();
                if(s == null) break;
                wr.write(s + "\n");
            }
            wr.close();
            r.close();
        }catch(Exception ee) {}
    }
}
