package y2.programming_3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class GetAllUsernames {
    static public ArrayList<User> getUsers() {
        ArrayList<User> ret = new ArrayList<User>();
        try {
            FileReader r = new FileReader("Users.txt");
            BufferedReader scan = new BufferedReader(r);
            String user = scan.readLine();
            while (user != null) {
                ret.add(new User(user));
                scan.readLine();
                user = scan.readLine();
            }
            scan.close();
        } catch(Exception ex) {}
        return ret;
    }
}

class GetAllMeals {
    static ArrayList<String> drinks = new ArrayList<String>();
    static ArrayList<String> dessert = new ArrayList<String>();
    static public ArrayList<String> getMeals() {
        ArrayList<String> meals = new ArrayList<String>();
        try {
            FileReader r = new FileReader(MainMenuPage.path);
            BufferedReader br = new BufferedReader(r);
            while(true) {
                String s = br.readLine();
                if(s == null) break;
                meals.add(s);
                s = br.readLine();
                s = br.readLine();
                s = br.readLine();
            }
            br.close();
        } catch(Exception ex) {}
        return meals;
    }
    static public ArrayList<String> getDesserts() {
        ArrayList<String> meals = new ArrayList<String>();
        try {
            FileReader r = new FileReader(DessertsPage.path);
            BufferedReader br = new BufferedReader(r);
            while(true) {
                String s = br.readLine();
                if(s == null) break;
                meals.add(s);
                s = br.readLine();
                s = br.readLine();
            }
            br.close();
        } catch(Exception ex) {}
        return meals;
    }
    static public ArrayList<String> getDrinks() {
        ArrayList<String> meals = new ArrayList<String>();
        try {
            FileReader r = new FileReader(DrinksPage.path);
            BufferedReader br = new BufferedReader(r);
            while(true) {
                String s = br.readLine();
                if(s == null) break;
                meals.add(s);
                s = br.readLine();
                s = br.readLine();
            }
            br.close();
        } catch(Exception ex) {}
        return meals;
    }
}
