import java.awt.*;
import java.util.*;
import java.util.List;

public class Reverse {
//    public static void main(String[] args) {
//        int [] array = new int [10];
//
//        for (int index = 0; index < array.length; index++) {
//            System.out.print(array[index] + ", ");
//        }
//    }

//    public static void main (String[] args){
//        int [] numbers = {1,2,3,4,5};
//        int [] reverse = new int [numbers.length];
//        for(int index = numbers.length - 1 ; index >= 0; index--){
//            reverse[numbers.length - 1 - index] = numbers[index];
//        }
//        System.out.println(Arrays.toString(reverse));
//    }

//    public static void main (String[] args){
//        String [] names = {"fola", "fuhad", "kudus", "rice", "Bruno"};
//
//        for(int index = 0; index < names.length; index++) {
//            System.out.println(names[index]);
//        }
//    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Log-In");
        System.out.println("Enter your username: ");
        String userName = input.nextLine();

        System.out.println("Enter your password: ");
        String password = input.nextLine();

        System.out.println("Do you want to create a diary (Y/N)? ");
        String option = input.nextLine();

        switch (option){
            case "Y" -> {

                List<Object> Diary = new ArrayList<>();

                System.out.println("Your diary title? ");
                String title = input.nextLine();
                Diary.add(title);

                System.out.println("Enter body: ");
                String body = input.nextLine();
                Diary.add(body);

            }
            case "N" -> {
                System.out.println("GoodBye");
            }
        }




    }
}