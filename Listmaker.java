import java.util.ArrayList;
import java.util.Scanner;


public class ArrayListDemo {
    public static void main(String[] args){


        Scanner in = new Scanner(System.in);
        ArrayList<String> dogNames = new ArrayList<>();


        String dogName = "";


        System.out.println("Favorite Dog Names");
        System.out.println("Enter Quit when finished.");


        while (!dogName.equalsIgnoreCase("Quit")){
            dogName = SafeInput.getNonZeroLenString(in, "Enter a dog name.");


            if (!dogName.equalsIgnoreCase("Quit")) {
                dogNames.add(dogName);
            }
        }


        System.out.println("\nYour Favorite Dog Names:");


        for (String name : dogNames) {
            System.out.println(name);
        }


        System.out.println("\nTotal dog names: "
                + dogNames.size());




    }
}
