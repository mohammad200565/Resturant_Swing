package y2.programming_3;

import java.util.*;

public class Employee {
    static int count(String reqStr) {
        ArrayList<User> users = GetAllUsernames.getUsers();
        int res = 0;
        for (User user : users) {
            for (int i = 1; i<= user.cnt; ++i) {
                Order ord = new Order();
                ord.Scan(user.name, i);
                if(ord.state.equals("Finished"));
                for(Orders o:ord.meals) {
                    if(o.Name.equals(reqStr)) {
                        res += o.quantity;
                    }
                }
            }
        }
        return res;
    }
    static MyPanel frame = new MyPanel() ;
    static void Refresh() {
        frame.removeAll() ;
        frame.revalidate();
        frame.repaint();
        frame.setBounds(0 , 0 , 1270 , 870) ;
        frame.add(Welcoming.PutWelcoming());
    }
}
