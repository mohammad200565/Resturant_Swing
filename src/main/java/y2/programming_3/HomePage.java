package y2.programming_3;

import javax.swing.JPanel;

class Fatora {
    static JPanel fatora = new JPanel();
    static void Refresh() {
        fatora.removeAll() ;
        fatora.revalidate();
        fatora.repaint();
        fatora.setBounds(970, 370,300,500);
        fatora.setLayout(null);
        fatora.add(Customer.o.DisplayOrder(300,500));
        fatora.setVisible(false) ;
    }
}

public class HomePage {
    static MyPanel frame = new MyPanel() ;
    static void Refresh () {
        frame.removeAll() ;
        frame.revalidate();
        frame.repaint();
        frame.add(Welcoming.PutWelcoming()) ;
        frame.setBounds(200 , 0 , 1270 , 870);
        LSInDialog.LogInDialog();
        frame.add(LSInDialog.Log);
        frame.add(LSInDialog.Sign);
        frame.add(LSInDialog.LogEm);
        frame.add(Customer.frame);
        frame.add(Employee.frame) ;
        
        if ( Programming_3.user.name.equals("") ) LSInDialog.Log.setVisible(true);
        else {
            if ( !Programming_3.user.isEmployee ) {
                Customer.Refresh() ;
                Customer.frame.setVisible(true);
            }
            else {
                Employee.Refresh();
                Employee.frame.setVisible(true);
            }
        }
        
        frame.setVisible(false);
    }
}
