package API_Basic;

import java.util.HashSet;

public class hashSet {
    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();

        names.add("Kaz");
        names.add("Qaz");
        names.add("Kaz");
        names.add("KAZ");
        names.add("QAZ");

        System.out.println(names);


    }
}
