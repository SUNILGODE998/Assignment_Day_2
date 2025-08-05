import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Id: ");
        String Id=sc.nextLine();

        System.out.print("Enter the name: ");
        String name=sc.nextLine();
        System.out.print("Enter the department:");
        String department=sc.nextLine();


        TraingleModule tr=new TraingleModule("Java",10);
        Employee emp=new Employee(500,100,tr);
        emp.setId(Id);
        emp.setName(name);
        emp.setDepartment(department);


        emp.showDetails();


        StringBuffer sb = new StringBuffer("Welcome to HDFC Life");
        System.out.println("Orignial String:"+ sb);

        System.out.println("Reversed String: "+ sb.reverse());

//        It is Inmutable
        String s = "WELCOME TO HDFC LIFE with normal string";
        s.concat("World");
        System.out.println(s);

        //It is Mutable
        StringBuilder sbd = new StringBuilder("Welcome To HDFC LIFE with string builder");
        s.concat("My Friend");
        System.out.println(s);

        //It is safe but Slow

        StringBuffer sb1 = new StringBuffer("Welcome to HDFC LIFE with string buffer ");
        System.out.println(s.concat(" My friend"));


        //ARRAYS
        System.out.print("Enter number of training scores: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Number of scores should be positive.");
            return;
        }

        int[] scores = new int[n];
        System.out.println("Enter " + n + " training scores:");

        for (int i = 0; i < n; i++) {
            scores[i] = sc.nextInt();
        }

        int sum = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for (int score : scores) {
            sum += score;
            if (score > highest) highest = score;
            if (score < lowest) lowest = score;
        }

        double average = (double) sum / n;

        System.out.println("Average score: " + average);
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);

//2-D ARRAY
        for (int i = 1; i < 4; i++) {
            for (int j = 1; j < 4; j++) {
                int var = i * j;
                System.out.print(var + " ");
            }
            System.out.println();
            }


        //Args
        int sum1=0;
        for (String arg : args) {
            sum1+=Integer.parseInt(arg);

        }
        System.out.println("Sum: "+sum1);



        }

        }





