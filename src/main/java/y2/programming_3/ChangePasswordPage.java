package y2.programming_3;

public class ChangePasswordPage {
    static MyPanel frame = new MyPanel() ;
    static void Refresh () {
        frame.removeAll() ;
        frame.revalidate();
        frame.repaint();
        frame.setBounds(200 , 0 , 1270 , 870) ;
        frame.add(Welcoming.PutUserName()) ;
        
        LSInDialog.ChangePasswordDialog(!Programming_3.user.isEmployee);
        frame.add(LSInDialog.Change) ;
        
        frame.setVisible(false);
    }
}
