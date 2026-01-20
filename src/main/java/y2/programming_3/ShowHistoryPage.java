package y2.programming_3;

public class ShowHistoryPage {
    static MyPanel frame = new MyPanel() ;
    static void Refresh () {
        frame.removeAll() ;
        frame.revalidate();
        frame.repaint();
        frame.setBounds(200 , 0 , 1270 , 870) ;
        
        // add the orders panels here Hommosi :)
        
        frame.setVisible(false) ;
    }
}
