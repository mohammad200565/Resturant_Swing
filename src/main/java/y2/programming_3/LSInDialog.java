package y2.programming_3;

import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.imageio.*;
import java.awt.image.BufferedImage;  

public class LSInDialog {
    
    static MyPanel  Log = new MyPanel(30),
                    Sign = new MyPanel(30), 
                    Change = new MyPanel(30),
                    LogEm = new MyPanel(30), 
                    AddMeal = new MyPanel(30);
    
    static void LogInDialog() {
        Log.removeAll() ;
        Log.revalidate() ;
        Log.repaint() ;
        Log.setBounds(350, 215, 600, 420);
        Log.setBackground(Color.DARK_GRAY);
        Log.setLayout(null);

        JLabel UserName = new JLabel("User name:") ;
        UserName.setFont(new Font("" , Font.PLAIN , 17)) ;
        UserName.setForeground(Color.WHITE);
        UserName.setBounds(40 , 80 , 170 , 20);
        Log.add(UserName) ;
        
        JTextField UN = new JTextField(15) ;
        UN.setBounds(180 , 80 , 350 , 30);
        Log.add(UN) ;
        
        JLabel Password = new JLabel("Password:") ;
        Password.setFont(new Font("" , Font.PLAIN , 17)) ;
        Password.setForeground(Color.WHITE);
        Password.setBounds(40 , 150 , 170 , 20);
        Log.add(Password);
        
        JPasswordField PS = new JPasswordField() ;
        PS.setBounds(180 , 150 , 350 , 30);
        Log.add(PS);
        
        MyButton Bok = new MyButton("Log in", 0);
        Bok.setBackground(Color.WHITE);
        Bok.label.setForeground(Color.BLACK);
        Bok.setBounds(240 , 300 , 80 , 30);
        Log.add(Bok) ;
        
        Bok.addActionListener( e-> {
            String accountName = UN.getText();
            String PASSWORD = String.valueOf(PS.getPassword());
            boolean ok = false;
            ArrayList<User> users = GetAllUsernames.getUsers();
            for(User u:users) {
                if(accountName.equals(u.name) && PASSWORD.equals(u.getPassword())) {
                    ok = true;
                    break;
                }
            }
            if(ok) {
                Programming_3.user = new User(accountName);
                Programming_3.setFalse();
                SidePanel.Refresh();
                HomePage.Refresh();
                HomePage.frame.setVisible(true);
            }
            else {
                Notification not = new Notification("Invalid username or password.", Log.getWidth(), 50);
                Log.add(not);
                not.visible();
            }
        });
        
        MyButton Sn = new MyButton("Sign in" , 0) ;
        Sn.setBounds(24 , 360 , 67 , 20) ;
        Sn.label.setForeground(Color.WHITE);
        Sn.setForeground(Color.DARK_GRAY) ;
        Sn.label.setFont(new Font("" , Font.BOLD , 13)) ;
        Sn.setBackground(new Color(0 , 0 , 0 , 0));
        Sn.addActionListener(e->{
            Log.setVisible(false);
            SignInDialog() ;
            Sign.setVisible(true);
        });
        
        MyButton Snm = new MyButton("Log in as employee" , 0) ;
        Snm.setBounds(20 , 380 , 140 , 20) ;
        Snm.label.setForeground(Color.WHITE);
        Snm.setForeground(Color.DARK_GRAY) ;
        Snm.label.setFont(new Font("" , Font.BOLD , 12)) ;
        Snm.setBackground(new Color(0 , 0 , 0 , 0));
        Snm.addActionListener(e->{
            Log.setVisible(false);
            LogInEmployee() ;
            LogEm.setVisible(true);
        });
        
        Log.add(Sn);
        Log.add(Snm);
        Log.setVisible(false);
    }
    
    static void SignInDialog() {
        Sign.removeAll() ;
        Sign.revalidate() ;
        Sign.repaint() ;
        Sign.setBounds(350, 215, 600, 420);
        Sign.setBackground(Color.DARK_GRAY);
        Sign.setLayout(null);

        JLabel UserName = new JLabel("User name:") ;
        UserName.setFont(new Font("" , Font.PLAIN , 17)) ;
        UserName.setForeground(Color.WHITE);
        UserName.setBounds(40 , 80 , 170 , 20);
        Sign.add(UserName);
        
        JTextField UN = new JTextField(15) ;
        UN.setBounds(180 , 80 , 350 , 30);
        Sign.add(UN) ;
        
        JLabel Password = new JLabel("Password:") ;
        Password.setFont(new Font("" , Font.PLAIN , 17)) ;
        Password.setForeground(Color.WHITE);
        Password.setBounds(40 , 150 , 170 , 20);
        Sign.add(Password);
        
        JPasswordField PS = new JPasswordField() ;
        PS.setBounds(180 , 150 , 350 , 30);
        Sign.add(PS);
        
        JLabel conPassword = new JLabel("Confirm Password:");
        conPassword.setFont(new Font("" , Font.PLAIN , 15));
        conPassword.setForeground(Color.WHITE);
        conPassword.setBounds(40 , 220 , 170 , 20);
        Sign.add(conPassword);
        JPasswordField CPS = new JPasswordField();
        CPS.setBounds(180 , 220 , 350 , 30);        
        Sign.add(CPS);
        
        MyButton Bok = new MyButton("Sign in", 0);
        Bok.setBackground(Color.WHITE);
        Bok.label.setForeground(Color.BLACK);
        Bok.setBounds(240 , 300 , 80 , 30);
        Sign.add(Bok) ;
        
        Bok.addActionListener( e-> {
            String accountName = UN.getText();           
            String PASSWORD = String.valueOf(PS.getPassword());
            String ConPASSWORD = String.valueOf(CPS.getPassword());
            if(accountName.equals("")) {
                Notification not = new Notification("User name can't be empty", Sign.getWidth(), 50);
                Sign.add(not);
                not.visible();
            }
            else if(ConPASSWORD.equals("") || PASSWORD.equals("")) {
                Notification not = new Notification("Password can't be empty", Sign.getWidth(), 50);
                Sign.add(not);
                not.visible();
            }
            else {
                boolean ok = true;
                try {
                    Reader r = new FileReader("Users.txt");
                    BufferedReader R = new BufferedReader(r);
                    while(true) {
                        String us1 = R.readLine();
                        if(us1 == null) break;
                        if(accountName.equalsIgnoreCase(us1)) {
                            ok = false;
                            break;
                        }
                        us1 = R.readLine();
                    }
                    R.close();
                }
                catch (Exception ex) {}
                if(ok) {
                    if(PASSWORD.equals(ConPASSWORD)) {
                        try{
                            File f = new File("Customers/"+accountName);
                            f.mkdirs();
                            Programming_3.user.name = accountName;
                            Programming_3.user.setPassword(PASSWORD);
                            Programming_3.user.save();
                            FileWriter w = new FileWriter("Users.txt",true);
                            w.append(accountName);
                            w.append("\n");
                            w.append(User.decode(PASSWORD));
                            w.append("\n");
                            w.close();
                        }
                        catch (Exception eee) {}
                        Programming_3.setFalse();
                        SidePanel.Refresh();
                        HomePage.Refresh();
                        HomePage.frame.setVisible(true);
                    }
                    else {
                        Notification not = new Notification("The provided passwords do not match", Sign.getWidth(), 50);
                        Sign.add(not);
                        not.visible();
                    }
                }
                else {
                    Notification not = new Notification("Username already exists", Sign.getWidth(), 50);
                    Sign.add(not);
                    not.visible();
                }
            }
        });
        
        MyButton Ln = new MyButton("Log in" , 0) ;
        Ln.setBounds(24 , 360 , 67 , 20) ;
        Ln.label.setForeground(Color.WHITE);
        Ln.setForeground(Color.DARK_GRAY) ;
        Ln.label.setFont(new Font("" , Font.BOLD , 13)) ;
        Ln.setBackground(new Color(0 , 0 , 0 , 0));
        Ln.addActionListener(e->{
            Sign.setVisible(false);
            LogInDialog() ;
            Log.setVisible(true);
        });
        
        MyButton Snm = new MyButton("Log in as employee" , 0) ;
        Snm.setBounds(20 , 380 , 140 , 20) ;
        Snm.label.setForeground(Color.WHITE);
        Snm.setForeground(Color.DARK_GRAY) ;
        Snm.label.setFont(new Font("" , Font.BOLD , 13)) ;
        Snm.setBackground(new Color(0 , 0 , 0 , 0));
        Snm.addActionListener(e->{
            Sign.setVisible(false);
            LogInEmployee() ;
            LogEm.setVisible(true);
        });
        
        Sign.add(Ln) ;
        Sign.setVisible(false);
    }

    static void ChangePasswordDialog(boolean isCustomer) {
        Change.removeAll() ;
        Change.revalidate() ;
        Change.repaint() ;
        Change.setBounds(350, 215, 600, 420);
        Change.setBackground(Color.DARK_GRAY);
        Change.setLayout(null);
        
        JLabel UserName = new JLabel("Old password:") ;
        UserName.setFont(new Font("" , Font.PLAIN , 17)) ;
        UserName.setForeground(Color.WHITE);
        UserName.setBounds(40 , 80 , 170 , 20);
        JPasswordField UN = new JPasswordField(15) ;
        UN.setBounds(180 , 80 , 350 , 30);
        Change.add(UN) ;
        Change.add(UserName) ;
        
        JLabel Password = new JLabel("New password:") ;
        Password.setFont(new Font("" , Font.PLAIN , 17)) ;
        Password.setForeground(Color.WHITE);
        Password.setBounds(40 , 150 , 170 , 20);
        JPasswordField PS = new JPasswordField() ;
        PS.setBounds(180 , 150 , 350 , 30);
        Change.add(PS);
        Change.add(Password);
        
        JLabel conPassword = new JLabel("Confirm Password:");
        conPassword.setFont(new Font("" , Font.PLAIN , 15));
        conPassword.setForeground(Color.WHITE);
        conPassword.setBounds(40 , 220 , 170 , 20);
        JPasswordField CPS = new JPasswordField();
        CPS.setBounds(180 , 220 , 350 , 30);        
        Change.add(CPS);
        Change.add(conPassword);
        
        MyButton Bok = new MyButton("Change password", 0) ;
        Bok.setBackground(Color.WHITE);
        Bok.label.setForeground(Color.BLACK);
        Bok.setBounds(190 , 300 , 180 , 30);
        Change.add(Bok);
        
        Bok.addActionListener( e-> {
            String realOldPassword = "";
            try {
                if(isCustomer == false) {
                    FileReader fileReader = new FileReader("password.txt");
                    int data = fileReader.read();
                    while (data != -1) {
                        realOldPassword += (char)data;
                        data = fileReader.read();
                    }
                    realOldPassword = User.encode(realOldPassword);
                    fileReader.close();
                }
                else {
                    realOldPassword = Programming_3.user.getPassword();
                }
            } catch (Exception eee) {}
            String OldPassword = String.valueOf(UN.getPassword());           
            String NewPassword = String.valueOf(PS.getPassword());
            String ConPASSWORD = String.valueOf(CPS.getPassword());
            if(OldPassword.equals("")) {
                Notification not = new Notification("Old password can't be empty", Change.getWidth(), 50);
                Change.add(not);
                not.visible();
            }
            else if(ConPASSWORD.equals("") || NewPassword.equals("")) {
                Notification not = new Notification("New password can't be empty", Change.getWidth(), 50);
                Change.add(not);
                not.visible();
            }
            else if (!ConPASSWORD.equals(NewPassword)) {
                Notification not = new Notification("The provided passwords do not match", Change.getWidth(), 50);
                Change.add(not);
                not.visible();
            }
            else if (!realOldPassword.equals(OldPassword)) {
                Notification not = new Notification("Old password is wrong", Change.getWidth(), 50);
                Change.add(not);
                not.visible();
            }
            else {
                FileWriter fileWriter;
                try {
                    if (isCustomer == false) {
                        fileWriter = new FileWriter("password.txt");
                        fileWriter.write(User.decode(NewPassword));
                        fileWriter.close();
                    }
                    else {
                        Programming_3.user.setPassword(NewPassword);
                        Programming_3.user.save();

                        fileWriter = new FileWriter("garbage.txt");
                        FileReader r = new FileReader("Users.txt");
                        BufferedReader fr = new BufferedReader(r);
                        while(true) {
                            String Us = fr.readLine();
                            String pass = fr.readLine();
                            if(Us == null) break;
                            if(Us.equals(Programming_3.user.name)) {
                                pass = User.decode(NewPassword);
                            }
                            fileWriter.write(Us + "\n");
                            fileWriter.write(pass + "\n");
                        }
                        fileWriter.close();
                        r.close();
                        r = new FileReader("garbage.txt");
                        fileWriter = new FileWriter("Users.txt");
                        int ch = r.read();
                        while(ch != -1) {
                            fileWriter.write((char)ch);
                            ch = r.read();
                        }
                        fileWriter.close();
                        r.close();
                    }
                } catch (IOException ex) {}
                Notification not = new Notification("Password changed successfuly", Change.getWidth(), 50);
                UN.setText("");
                PS.setText("");
                CPS.setText("");
                not.setBackground(Color.GREEN);
                Change.add(not);
                not.visible();
            }
        });
        Change.setVisible(true);
    }
    
    static void LogInEmployee () {
        LogEm.removeAll() ;
        LogEm.revalidate() ;
        LogEm.repaint() ;
        LogEm.setBounds(350, 215, 600, 420);
        LogEm.setBackground(Color.DARK_GRAY);
        LogEm.setLayout(null);

        JLabel Password = new JLabel("Password:") ;
        Password.setFont(new Font("" , Font.PLAIN , 17)) ;
        Password.setForeground(Color.WHITE);
        Password.setBounds(40 , 150 , 170 , 20);
        LogEm.add(Password);
        
        JPasswordField PS = new JPasswordField() ;
        PS.setBounds(180 , 150 , 350 , 30);
        LogEm.add(PS);
        
        MyButton Bok = new MyButton("Log in", 0);
        Bok.setBackground(Color.WHITE);
        Bok.label.setForeground(Color.BLACK);
        Bok.setBounds(240 , 300 , 80 , 30);
        LogEm.add(Bok) ;
        
        Bok.addActionListener( e-> {
            String password = String.valueOf(PS.getPassword());
            try {
                FileReader fileReader = new FileReader("password.txt");
                String realPW = "";
                int data = fileReader.read();
                while (data != -1) {
                    realPW += (char)data;
                    data = fileReader.read();
                }
                realPW = User.encode(realPW);
                if (realPW.equals(password)) {
                    Programming_3.user.name = "Employee";
                    Programming_3.user.isEmployee = true;
                    Programming_3.setFalse();
                    SidePanel.Refresh();
                    HomePage.Refresh();
                    HomePage.frame.setVisible(true);
                } 
                else {
                    Notification not = new Notification("Incorrect Password", LogEm.getWidth(), 50);
                    LogEm.add(not);
                    not.visible();
                }
                fileReader.close();
            } catch (Exception ex) {} 
        });
        
        MyButton Sn = new MyButton("Sign in" , 0) ;
        Sn.setBounds(20 , 380 , 64 , 20) ;
        Sn.label.setForeground(Color.WHITE);
        Sn.setForeground(Color.DARK_GRAY) ;
        Sn.label.setFont(new Font("" , Font.BOLD , 13)) ;
        Sn.setBackground(new Color(0 , 0 , 0 , 0));
        Sn.addActionListener(e->{
            LogEm.setVisible(false);
            SignInDialog() ;
            Sign.setVisible(true);
        });
        
        MyButton Snm = new MyButton("Log in" , 0) ;
        Snm.setBounds(20 , 360 , 64 , 20) ;
        Snm.label.setForeground(Color.WHITE);
        Snm.setForeground(Color.DARK_GRAY) ;
        Snm.label.setFont(new Font("" , Font.BOLD , 13)) ;
        Snm.setBackground(new Color(0 , 0 , 0 , 0));
        Snm.addActionListener(e->{
            LogEm.setVisible(false);
            LogInDialog() ;
            Log.setVisible(true);
        });
        
        LogEm.add(Sn);
        LogEm.add(Snm);
        LogEm.setVisible(false);
    }
    
    
    static void AddMealToMenu(int mealType) {
        AddMeal.removeAll() ;
        AddMeal.revalidate() ;
        AddMeal.repaint() ;
        AddMeal.setBounds(350, 215, 600, 420);
        AddMeal.setBackground(Color.DARK_GRAY);
        AddMeal.setLayout(null);
        //Dialog.add(Close(Dialog.getWidth(), Dialog));
        
        JLabel MealName = new JLabel("Meal name:") ;
        MealName.setFont(new Font("" , Font.PLAIN , 17)) ;
        MealName.setForeground(Color.WHITE);
        MealName.setBounds(40 , 80 , 170 , 20);
        JTextField MealNameText = new JTextField(15) ;
        MealNameText.setBounds(180 , 80 , 350 , 30);
        AddMeal.add(MealName); AddMeal.add(MealNameText);
        
        JLabel Price = new JLabel("Price:");
        Price.setFont(new Font("" , Font.PLAIN , 17));
        Price.setForeground(Color.WHITE);
        Price.setBounds(40 , 130 , 170 , 20);
        JTextField PriceText = new JTextField(15);
        PriceText.setBounds(180 , 130 , 350 , 30);
        AddMeal.add(Price) ; AddMeal.add(PriceText) ;
        
        JLabel Ingredients = new JLabel("Ingredients:") ;
        Ingredients.setFont(new Font("" , Font.PLAIN , 17)) ;
        Ingredients.setForeground(Color.WHITE);
        Ingredients.setBounds(40 , 180 , 170 , 20);
        JTextField IngredientsText = new JTextField(15) ;
        IngredientsText.setBounds(180 , 180 , 350 , 30);
        if ( mealType == 0 ) {AddMeal.add(Ingredients) ; AddMeal.add(IngredientsText) ;}
        
        MyButton upload = new MyButton("Upload Image") ;
        upload.setBounds(220 , 260 , 150 , 30);
        upload.setBackground(Color.WHITE);
        upload.label.setForeground(Color.DARK_GRAY);
        AddMeal.add(upload);
        upload.addActionListener(e->{
            JFileChooser Fch = new JFileChooser();
            int res = Fch.showOpenDialog(upload);
            if(res == JFileChooser.APPROVE_OPTION) {
                try {
                    File file = Fch.getSelectedFile();
                    BufferedImage image = ImageIO.read(file);  
                    ImageIO.write(image, "jpg", new File("Photos/cur.jpg"));
                }
                catch (Exception ex) {}
            }
        });

        MyButton Bok = new MyButton("Add Meal") ;
        Bok.setBounds(220 , 300 , 150 , 30);
        Bok.setBackground(Color.WHITE);
        Bok.label.setForeground(Color.DARK_GRAY);
        AddMeal.add(Bok);

        Bok.addActionListener(e->{
            int MealPrice;
            try {
                MealPrice = Integer.parseInt(PriceText.getText()) ;
                if ( mealType == 0 ) {
                    MainMenuPage.addMain_Menu(MealNameText.getText(), IngredientsText.getText(), MealPrice);
                }
                else if ( mealType == 1 ) {
                    DrinksPage.addDrink(MealNameText.getText(), MealPrice);
                }
                else {
                    DessertsPage.addDessert(MealNameText.getText(), MealPrice);
                }
                Notification not = new Notification("Meal added succesfully", AddMeal.getWidth(),50);
                not.setBackground(Color.green);
                AddMeal.add(not);
                not.visible();
                MealNameText.setText("");
                PriceText.setText("");
                IngredientsText.setText("");
            }
            catch ( Exception ex ) {
                Notification not = new Notification("Price must be integer", AddMeal.getWidth(),50);
                AddMeal.add(not);
                not.visible();
            }
        });
        AddMeal.setVisible(true);
    }
}