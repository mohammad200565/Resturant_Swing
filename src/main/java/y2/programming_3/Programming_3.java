package y2.programming_3;

import java.awt.Color;
import java.awt.Font;
import java.io.File;
import javax.swing.*;

class Welcoming {

    static JLabel PutWelcoming() {
        JLabel Welcoming_Text = new JLabel("<html>Welcom to Sa7ten retaurant<html>") ;
        Welcoming_Text.setFont(new Font("Serif" , Font.ITALIC , 39));
        Welcoming_Text.setVerticalTextPosition(JLabel.CENTER);
        Welcoming_Text.setHorizontalTextPosition(JLabel.CENTER);
        Welcoming_Text.setBounds(420 , 100 , 460 , 80);

        return Welcoming_Text ;
    }
    
    static JLabel PutOrdering() {
        JLabel Welcoming_Text = new JLabel("<html>What do you want to order?<html>") ;
        Welcoming_Text.setFont(new Font("Serif" , Font.ITALIC , 30)) ;
        Welcoming_Text.setVerticalTextPosition(JLabel.CENTER);
        Welcoming_Text.setHorizontalTextPosition(JLabel.CENTER);
        Welcoming_Text.setBounds(430 , 200 , 500 , 80);
        
        return Welcoming_Text ;
    }
    
    static JLabel putWhatToDoPhrase() {
        JLabel whatToDoPhrase = new JLabel("<html>Choose what do you want to do from the list.<html>") ;
        whatToDoPhrase.setFont(new Font("Serif" , Font.ITALIC , 30)) ;
        whatToDoPhrase.setVerticalTextPosition(JLabel.CENTER);
        whatToDoPhrase.setHorizontalTextPosition(JLabel.CENTER);
        whatToDoPhrase.setBounds(370 , 200 , 600 , 80);
        
        return whatToDoPhrase ;
    }
    
    static JLabel PutDonePhrase() {
        JLabel DonePhrase = new JLabel("<html>When you finish your order.<br>Please, press the button below.<html>") ;
        DonePhrase.setFont(new Font("Serif" , Font.ITALIC , 30)) ;
        DonePhrase.setVerticalTextPosition(JLabel.CENTER);
        DonePhrase.setHorizontalTextPosition(JLabel.CENTER);
        DonePhrase.setBounds(440 , 200 , 500 , 80);
        
        return DonePhrase ;
    }
    
    static JLabel PutUserName () {        
        JLabel UserName = new JLabel ( Programming_3.user.name ) ;
        UserName.setFont ( new Font("" , Font.BOLD , 20)) ;
        UserName.setBounds(20 , 20 , 300 , 30);

        return UserName;
    }
    
    static JLabel PutInquiry() {
        JLabel Inquiry_Text = new JLabel("<html>Enter the number of the order<br> you want to inquiry about.<html>") ;
        Inquiry_Text.setFont(new Font("" , Font.ITALIC , 30)) ;
        Inquiry_Text.setVerticalTextPosition(JLabel.CENTER);
        Inquiry_Text.setHorizontalTextPosition(JLabel.CENTER);
        Inquiry_Text.setBounds(450 , 200 , 500 , 80);
        
        return Inquiry_Text ;
    }
    
    static JLabel PutEditOrder() {
        JLabel editOrderText = new JLabel("<html>Enter the number of the order<br> you want to Edit.<html>") ;
        editOrderText.setFont(new Font("" , Font.ITALIC , 30)) ;
        editOrderText.setVerticalTextPosition(JLabel.CENTER);
        editOrderText.setHorizontalTextPosition(JLabel.CENTER);
        editOrderText.setBounds(450 , 200 , 500 , 80);
        
        return editOrderText ;
    }
    
    static JLabel PutCancelOrder() {
        JLabel cancelText = new JLabel("<html>Enter the number of the order<br> you want to Cancel.<html>") ;
        cancelText.setFont(new Font("" , Font.ITALIC , 30)) ;
        cancelText.setVerticalTextPosition(JLabel.CENTER);
        cancelText.setHorizontalTextPosition(JLabel.CENTER);
        cancelText.setBounds(450 , 200 , 500 , 80);
        
        return cancelText ;
    }
}

class SidePanelButtons {
    
    static MyButton Home () {
        MyButton HomeButton = new MyButton("Home" , 0) ;
        HomeButton.setBounds(50 , 120 , 80 , 40) ;
        HomeButton.label.setForeground(Color.WHITE);
        HomeButton.setForeground(Color.DARK_GRAY) ;
        HomeButton.label.setFont(new Font("" , Font.BOLD , 24)) ;
        HomeButton.setBackground(new Color(0 , 0 , 0 , 0));
        HomeButton.addActionListener(e->{
            Programming_3.setFalse();
            HomePage.Refresh();
            HomePage.frame.setVisible(true);
        });
        return HomeButton ;
    }
    
    static MyButton ContactUs () {
        MyButton CU = new MyButton("Contact us" , 0) ;
        CU.setBounds(40 , 800 , 100 , 40) ;
        CU.label.setForeground(Color.WHITE);
        CU.setForeground(Color.DARK_GRAY) ;
        CU.label.setFont(new Font("" , Font.BOLD , 18)) ;
        CU.setBackground(new Color(0 , 0 , 0 , 0));
        
        CU.addActionListener( e -> {
            Programming_3.setFalse() ;
            ContactUsPage.Refresh();
            ContactUsPage.frame.setVisible(true);
        });
        
        return CU ;
    }
    
    static MyButton LogOut () {
        MyButton Lg = new MyButton("Log out" , 0) ;
        Lg.setBounds(40 , 750 , 100 , 40) ;
        Lg.label.setForeground(Color.WHITE);
        Lg.setForeground(Color.DARK_GRAY) ;
        Lg.label.setFont(new Font("" , Font.BOLD , 18)) ;
        Lg.setBackground(new Color(0 , 0 , 0 , 0));
        
        Lg.addActionListener( e -> {
            Programming_3.user = new User() ;
            Programming_3.setFalse();
            HomePage.Refresh();
            SidePanel.Refresh();
            HomePage.frame.setVisible(true);
        });
        
        return Lg ;
    }
    
    static MyButton ChangePassword() {
        MyButton CPW = new MyButton("Change password" , 0) ;
        CPW.setBounds(25 , 700 , 130 , 40) ;
        CPW.label.setForeground(Color.WHITE);
        CPW.setForeground(Color.DARK_GRAY) ;
        CPW.label.setFont(new Font("" , Font.BOLD , 13)) ;
        CPW.setBackground(new Color(0 , 0 , 0 , 0));
        
        CPW.addActionListener( e -> {
            Programming_3.setFalse(); 
            ChangePasswordPage.Refresh() ;
            ChangePasswordPage.frame.setVisible(true) ;
        });
        
        return CPW ;
    }
    
    static MyButton NewOrder () {
        MyButton No = new MyButton("New order" , 0) ;
        No.setBounds(35 , 220 , 110 , 40) ;
        No.label.setForeground(Color.WHITE);
        No.setForeground(Color.DARK_GRAY) ;
        // No.label.setFont(new Font("" , Font.BOLD , 22)) ;
        No.setBackground(new Color(0 , 0 , 0 , 0));
        
        if ( Programming_3.user.name.equals("") ) {
            No.setEnabled(false);
            No.label.setForeground(Color.LIGHT_GRAY);
        }
        
        No.addActionListener(e->{
            Programming_3.setFalse() ;
            NewOrderPage.Refresh();
            NewOrderPage.frame.setVisible(true);
        });
        
        return No ;
    }
    
    static MyButton EditOrder () {
        MyButton Eo = new MyButton("Edit order" , 0) ;
        Eo.setBounds(32 , 320 , 120 , 40) ;
        Eo.label.setForeground(Color.WHITE);
        Eo.setForeground(Color.DARK_GRAY) ;
        // Eo.label.setFont(new Font("" , Font.BOLD , 22)) ;
        Eo.setBackground(new Color(0 , 0 , 0 , 0));
        
        if ( Programming_3.user.name.equals("") ) {
            Eo.setEnabled(false);
            Eo.label.setForeground(Color.LIGHT_GRAY);
        }
        
        Eo.addActionListener(e->{
            Programming_3.setFalse();
            EditOrderPage.Refresh();
            EditOrderPage.frame.setVisible(true);
        });
        
        return Eo ;
    }
    
    
    static MyButton Inquiry () {
        MyButton Iq = new MyButton("Inquiry" , 0) ;
        Iq.setBounds(40 , 520 , 100 , 40) ;
        Iq.label.setForeground(Color.WHITE);
        Iq.setForeground(Color.DARK_GRAY) ;
        // Iq.label.setFont(new Font("" , Font.BOLD , 22)) ;
        Iq.setBackground(new Color(0 , 0 , 0 , 0));
        
        if ( Programming_3.user.name.equals("") ) {
            Iq.setEnabled(false);
            Iq.label.setForeground(Color.LIGHT_GRAY);
        }
        
        Iq.addActionListener(e->{
            Programming_3.setFalse();
            InquiryPage.Refresh();
            InquiryPage.frame.setVisible(true);
        });
        
        return Iq ;
    }
    
    static MyButton ShowHistory() {
        MyButton Sh = new MyButton("Show history" , 0) ;
        Sh.setBounds(25 , 420 , 140 , 40);
        Sh.label.setForeground(Color.WHITE);
        Sh.setForeground(Color.DARK_GRAY) ;
        // Sh.label.setFont(new Font("" , Font.BOLD , 22)) ;
        Sh.setBackground(new Color(0 , 0 , 0 , 0));
        
        if ( Programming_3.user.name.equals("") ) {
            Sh.setEnabled(false);
            Sh.label.setForeground(Color.LIGHT_GRAY);
        }
        
        Sh.addActionListener(e->{
            Programming_3.setFalse();
            DisplayOrdersPage.Refresh() ;
            DisplayOrdersPage.frame.setVisible(true);
        });
        
        return Sh ;
    }
    
    static MyButton MainMenu() {
        MyButton Mm = new MyButton("Main menu" , 0) ;
        Mm.setBounds(30 , 220 , 120 , 40) ;
        Mm.label.setForeground(Color.WHITE);
        Mm.setForeground(Color.DARK_GRAY) ;
        //Mm.label.setFont(new Font("" , Font.BOLD , 20)) ;
        Mm.setBackground(new Color(0 , 0 , 0 , 0));
        
        if ( Customer.o.place.equals("") ) {
            Mm.setEnabled(false);
            Mm.label.setForeground(Color.GRAY);
        }
        
        Mm.addActionListener(e->{
            Programming_3.setFalse();
            MainMenuPage.Refresh() ;
            MainMenuPage.frame.setVisible(true) ;
        });
        
        return Mm ;
    }
    
    static MyButton Drinks() {
        MyButton Dr = new MyButton("Drinks" , 0) ;
        Dr.setBounds(30 , 320 , 120 , 40) ;
        Dr.label.setForeground(Color.WHITE);
        Dr.setForeground(Color.DARK_GRAY) ;
        Dr.setBackground(new Color(0 , 0 , 0 , 0));
        
        if ( Customer.o.place.equals("") ) {
            Dr.setEnabled(false);
            Dr.label.setForeground(Color.GRAY);
        }
        
        Dr.addActionListener(e->{
            Programming_3.setFalse();
            DrinksPage.Refresh() ;
            DrinksPage.frame.setVisible(true) ;
        });
        
        return Dr ;
    }
    
    static MyButton Desserts() {
        MyButton De = new MyButton("Desserts" , 0) ;
        De.setBounds(30 , 420 , 120 , 40) ;
        De.label.setForeground(Color.WHITE) ;
        De.setForeground(Color.DARK_GRAY) ;
        De.setBackground(new Color(0 , 0 , 0 , 0));
        
        if ( Customer.o.place.equals("") ) {
            De.setEnabled(false);
            De.label.setForeground(Color.GRAY);
        }
        
        De.addActionListener(e->{
            Programming_3.setFalse();
            DessertsPage.Refresh() ;
            DessertsPage.frame.setVisible(true) ;
        });
        
        return De ;
    }
    
    static MyButton CancelOrder() {
        MyButton De = new MyButton("Cancel Order" , 0) ;
        De.setBounds(30 , 520 , 120 , 40) ;
        De.label.setForeground(Color.WHITE) ;
        De.setForeground(Color.DARK_GRAY) ;
        De.setBackground(new Color(0 , 0 , 0 , 0));
        
        if ( Customer.o.place.equals("") ) {
            De.setEnabled(false);
            De.label.setForeground(Color.GRAY);
        }
        
        De.addActionListener(e->{
            SidePanel.isNewOrderPressed = false ;
            SidePanel.isEditOrderPressed = false ;
            Customer.o = new Order();
            Programming_3.setFalse();
            SidePanel.Refresh();
            HomePage.Refresh();
            HomePage.frame.setVisible(true) ;
        });
        
        return De ;
    }
    
    static MyButton DispalyOrders () {
        MyButton Do = new MyButton("Dispaly Orders" , 0) ;
        Do.setBounds(20 , 220 , 150 , 40) ;
        Do.label.setForeground(Color.WHITE);
        Do.setForeground(Color.DARK_GRAY) ;
        Do.setBackground(new Color(0 , 0 , 0 , 0));
        
        Do.addActionListener(e->{
            Programming_3.setFalse() ;
            DisplayOrdersPage.Refresh();
            DisplayOrdersPage.frame.setVisible(true);
        });
        
        return Do ;
    }
    
    static MyButton Report () {
        MyButton Gr = new MyButton("Report" , 0) ;
        Gr.setBounds(50 , 520 , 80 , 40) ;
        Gr.label.setForeground(Color.WHITE);
        Gr.setForeground(Color.DARK_GRAY) ;
        Gr.setBackground(new Color(0 , 0 , 0 , 0));
        
        Gr.addActionListener(e->{
            Programming_3.setFalse() ;
            ReportPage.Refresh(); 
            ReportPage.frame.setVisible(true) ;
        });
        
        return Gr ;
    }
    
    static MyButton AddMeals () {
        MyButton button = new MyButton("Add meal" , 0) ;
        button.setBounds(40 , 420 , 100 , 40) ;
        button.label.setForeground(Color.WHITE);
        button.setForeground(Color.DARK_GRAY) ;
        // button.label.setFont(new Font("" , Font.BOLD , 20)) ;
        button.setBackground(new Color(0 , 0 , 0 , 0));
        
        button.addActionListener(e->{
            Programming_3.setFalse() ;
            AddMealPage.Refresh();
            AddMealPage.frame.setVisible(true) ;
        });
        
        return button ;
    }
    
    static MyButton RemoveMeals () {
        MyButton button = new MyButton("Remove meal" , 0) ;
        button.setBounds(20 , 320 , 150 , 40) ;
        button.label.setForeground(Color.WHITE);
        button.setForeground(Color.DARK_GRAY) ;
        // button.label.setFont(new Font("" , Font.BOLD , 20)) ;
        button.setBackground(new Color(0 , 0 , 0 , 0));
        
        button.addActionListener(e->{
            Programming_3.setFalse();
            RemoveMealPage.Refresh();
            RemoveMealPage.frame.setVisible(true);
        });
        
        return button ;
    }
}

class SidePanel {
    static JPanel panel = new JPanel();
    static boolean isNewOrderPressed = false, isEditOrderPressed = false;
    static void Refresh () {
        panel.removeAll();
        panel.revalidate();
        panel.repaint();
        panel.setBounds(0 , 0 , 200 , 870) ;
        panel.setBackground(Color.DARK_GRAY);
        panel.setLayout(null);

        panel.add(SidePanelButtons.Home());
        panel.add(SidePanelButtons.ContactUs());
        
        if ( Programming_3.user.isEmployee ) {
            panel.add(SidePanelButtons.DispalyOrders()); 
            panel.add(SidePanelButtons.RemoveMeals());
            panel.add(SidePanelButtons.Report());
            panel.add(SidePanelButtons.AddMeals());
        }
        else {
            if ( !isNewOrderPressed && !isEditOrderPressed) {
                panel.add(SidePanelButtons.NewOrder());
                panel.add(SidePanelButtons.EditOrder());
                panel.add(SidePanelButtons.Inquiry());
                panel.add(SidePanelButtons.ShowHistory());
            }
            else {
                panel.add(SidePanelButtons.MainMenu()) ;
                panel.add(SidePanelButtons.Drinks()) ;
                panel.add(SidePanelButtons.Desserts()) ;
                panel.add(SidePanelButtons.CancelOrder()) ;
            }
        }
        
        if ( Programming_3.user.name.equals("") ) {}
        else {
            panel.add(SidePanelButtons.LogOut()) ;
            panel.add(SidePanelButtons.ChangePassword()) ;
        }
        panel.setVisible(true); 
    }
}

public class Programming_3 {
    static User user = new User();
    static int TotatIncome = 0 , TotalMealsSold = 0;
    public static JFrame frame ;
    
    static void setFalse () {
        Customer.frame.setVisible(false);
        HomePage.frame.setVisible(false);
        ContactUsPage.frame.setVisible(false);
        RemoveMealPage.frame.setVisible(false);
        AddMealPage.frame.setVisible(false);
        NewOrderPage.frame.setVisible(false);
        EditOrderPage.frame.setVisible(false);
        InquiryPage.frame.setVisible(false);
        MainMenuPage.frame.setVisible(false);
        DrinksPage.frame.setVisible(false);
        DessertsPage.frame.setVisible(false);
        ChangePasswordPage.frame.setVisible(false);
        Employee.frame.setVisible(false);
        DisplayOrdersPage.frame.setVisible(false) ;
        ReportPage.frame.setVisible(false);
        Fatora.fatora.setVisible(false);
        LSInDialog.Sign.setVisible(false);
        LSInDialog.Log.setVisible(false);
        LSInDialog.LogEm.setVisible(false);
        LSInDialog.Change.setVisible(false);
        LSInDialog.AddMeal.setVisible(false);
    }
    
    public static void main(String[] args) { 
        frame = new JFrame();
        frame.setUndecorated(true);
        frame.setSize(1470 , 870);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.WHITE);
        
        MyButton close = new MyButton("",15);
        close.setForeground(Color.WHITE);
        ImageIcon img = new ImageIcon("Photos/Close.png");
        close.setIcon(img);
        close.setBackground(new Color(0,0,0,0));
        close.setBounds(1400 , 10 , 50 , 50);
        close.addActionListener(e -> {
            File file = new File("Photos/cur.jpg");
            if(file.exists()) file.delete();
            System.exit(0);
        });
        frame.add(close);

        SidePanel.Refresh();
        HomePage.Refresh();
        HomePage.frame.setVisible(true);
        frame.add(SidePanel.panel);
        frame.add(ContactUsPage.frame);
        frame.add(NewOrderPage.frame);
        frame.add(HomePage.frame);
        frame.add(InquiryPage.frame);
        frame.add(EditOrderPage.frame);
        frame.add(MainMenuPage.frame);
        frame.add(DrinksPage.frame);
        frame.add(DessertsPage.frame);
        frame.add(ChangePasswordPage.frame);
        frame.add(Employee.frame);
        frame.add(DisplayOrdersPage.frame);
        frame.add(ReportPage.frame);
        frame.add(RemoveMealPage.frame);
        frame.add(AddMealPage.frame);
        frame.setVisible(true);
    }
}
