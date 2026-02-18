package API_Basic;

import java.util.ArrayList;

public class ArrayList1st {
    public static void main(String[] args) {

        market();

    }
    public static void market() {
        ArrayList<String> list = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();

        list.add("Iphone17");
        list.add("Samsung Galaxy");
        list.add("Redmi Y21");


        System.out.println(list);



        list.remove("OPPO");
        System.out.println(list);


        list.set(0, "Tesla");
        System.out.println(list);

        list2.add(10);
        list2.add(20);
        System.out.println(list2.get(0));








    }
}
