package API_Basic;

import java.util.ArrayList;

public class ArrayPractice {
    public static void main(String[] args) {
        ArrayList<String> book = new ArrayList<String>();
        ArrayList<Integer> num = new ArrayList<>();
        ArrayList<String> cites = new ArrayList<>();
        ArrayList<String> animal = new ArrayList<>();

        book.add("Redmi Y21");
        book.add("Oppo Y21");
        System.out.println(book);

        if(book.isEmpty()) {
            System.out.println("Книга не сущуствует");
        }else
            System.out.println(book);

        num.add(1);
        num.add(2);
//        num.clear();
        System.out.println(num);


        cites.add("Astana");
        cites.add("Berlin");
        cites.add("Moscow");

        for(String s: cites){
            System.out.println(s);
        }


        animal.add("Cat");
        animal.add("Dog");
        animal.add("Horse");

       if(animal.contains("Cat")){
           System.out.println("I found Cat");
       }



    }
}