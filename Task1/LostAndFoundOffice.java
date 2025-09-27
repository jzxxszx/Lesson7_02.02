package Task1;

import java.util.ArrayList;

public class LostAndFoundOffice {
    // создайте список things
    public static ArrayList<Object> things = new ArrayList<>();

    // реализуйте метод put()
    public static void put(Object element){
        if (element != null)
            things.add(element);
    }

    // реализуйте метод check()
    public static boolean check(Object target){
        if (target == null){
            return false;
        }
        else {
            for (Object object : things) { // логика проверки вещи в списке
                if (object.equals(target)) {
                    return true;
                }
            }
        }
        return false;
    }
}
