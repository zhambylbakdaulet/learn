package API_Basic;

import java.util.HashMap;

public class hashMap {
    public static void main(String[] args) {
        HashMap<String,Integer> ages = new HashMap<>();

        ages.put("Beka",21);
        ages.put("Ilhon",25);
        ages.put("Kene",15);
        ages.put("Kate",20);
        ages.put("John",18);
        ages.put("Jake",17);




        for (String key : ages.keySet()) {
            if (ages.get(key) >= 18) {
                System.out.println(key + " " + ages.get(key));
            }
        }
//
//        for(Integer age: ages.values()){
//            System.out.println(age);
//            }




        }

    }

