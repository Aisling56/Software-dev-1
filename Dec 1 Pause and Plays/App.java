public class App {
    public static void main(String[] args) {
         String[] friends = {"Dina", "Delia", "Kenzie"};
        for (int i = 0; i < friends.length; i++){
            System.out.println(friends[i]);
        }

        for (String k : friends){
            System.out.println(k);
            

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a day 1-7");
        int day = sc.nextInt();

        switch (day){
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
                break;
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;
        }

        sc.close();
        

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your number grade to determine your letter grade: ");
        int grade = sc.nextInt();
        
        switch (grade){
            case 90:
                System.out.println("A");
                break;
            case 80:
                System.out.println("B");
                break;
            case 70:
                System.out.println("C");
                break;
            case 60:
                System.out.println("D");
                break;
            case 50:
                System.out.println("F");
                break;
        

        Scanner sc = new Scanner(System.in);
        System.out.println("enter your age rounded down to the nearest 0: ");
        int age = sc.nextInt();

        switch (age) {
            case 0:
            case 10: 
                System.out.println("You cannot drink");
                break;
            case 20:
                System.out.println("You might be able to drink");
                break;
            case 30:
            case 40:
            case 50:
            case 60:
            case 70:
            case 80:
            case 90:
                System.out.println("You can drink");
                break;
            default:
                System.out.println("Invalid input");

        }

        sc.close(); 

        int var = 100;
        var += 10;
        System.out.println(var);
        var -= 10;
        System.out.println(var);
        var *= 10;
        System.out.println(var);
        var /= 10;
        System.out.println(var);
        

        int num = 20;
        String output = (num >= 21) ? ("can drink") : ("cannot drink");
        System.out.println(output);
        }
        
    }


}
}

    
