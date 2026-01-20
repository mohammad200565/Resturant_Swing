package y2.programming_3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;

public class User {
    private String password;
    String name;
    int cnt = 0;
    static int c = 25;
    boolean isEmployee;
    User() {
        name = "";
        cnt = 0;
        isEmployee = false;
    }
    User(String Name) {
        try {
            name = Name;
            FileReader r = new FileReader("Customers/"+Name+"/profile.txt");
            BufferedReader R = new BufferedReader(r);
            R.readLine();
            password = encode(R.readLine());
            String s = R.readLine();
            cnt = Integer.parseInt(s);
            R.close();
            isEmployee = false ;
        }
        catch (Exception ex) {}
    }
    public void setPassword(String password) {
      this.password = password;
    }
    public String getPassword() {
      return password;
    }
    void save() {
        try {
            FileWriter r = new FileWriter("Customers/"+name+"/profile.txt");
            r.write(name + "\n");
            r.write(decode(password) + "\n");
            r.write(cnt + "\n");
            r.close();
        }
        catch (Exception ex) {}
    }
    static String decode(String pass) {
        String res = "";
        for(int i=0;i<pass.length();i++) {
            res += (char)((pass.charAt(i) + c)%256);
        }
        return res;
    }
    static String encode(String pass) {
        String res = "";
        for(int i=0;i<pass.length();i++) {
            res += (char)((pass.charAt(i) - c + 256)%256);
        }
        return res;
    }
}
