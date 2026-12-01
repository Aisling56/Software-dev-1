import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

    List<String>list = new ArrayList<String>();
    int numNames = 0;

    File inputfile = new File("/Users/aislinggarry/Documents/Software Dev 1/Assignment9/src/file.txt");

    try {
    Scanner input = new Scanner(inputfile);
    while(input.hasNext()){
        String name = input.next();
        double gpa = input.nextDouble();
        list.add(name);
        numNames++; 
        
        if (gpa > 3.5){
            System.out.println(name + " has a GPA greater than 3.5");
        }

    }
    
    input.close();


    } catch (FileNotFoundException e) {
         throw new RuntimeException(e);
    }
     System.out.println("Total amount of names: " + numNames);
    }
}

/* From this homework I learned that you have to set a variable representing the total number of names (numNames = 0) 
in order to keep track of how many names are in the list as the code runs. We also need to save the names we encounter
and add them up to get the total amount of names; this is why we use list.add(name) and numNames++. We also use input.next()
instead of input.nextLine() because input.next() just reads the next word.*/
