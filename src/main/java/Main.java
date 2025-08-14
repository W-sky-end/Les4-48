import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number A: ");
        int a = sc.nextInt();
        System.out.println("Enter number B: ");
        int b = sc.nextInt();
        System.out.println("Your numbers are :" + "\nA : " + a + "\nB : " + b);
        int summary = 0;

        try {
            summary = a / b;
        } catch (ArithmeticException e) {
            System.out.println("Warning !!! You can't divide by zero");
        }
        System.out.println("Summary is : " + summary);

        int number;
        boolean flag = false;

        while (!flag) {
            try {
                System.out.println("Enter number: ");
                number = sc.nextInt();
                System.out.println("Your number is : " + number);
                flag = true;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number");
                sc.nextLine();
            } finally {
                System.out.println(" Be better!");
            }
        }

        int[] arr = new int[5];
        boolean flag2 = false;

        while (!flag2) {
            try {
                System.out.println("Enter  a index : ");
                int index = sc.nextInt();
                System.out.println("Enter a number : ");
                int num = sc.nextInt();

                arr[index] = num;
                System.out.println("arr[" + index + "] = " + arr[index]);
                System.out.println("Array: " + Arrays.toString(arr));
                flag2 = true;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a integer only");
                sc.nextLine();
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Please enter a correct index 0-4");
            } finally {
                System.out.println("This is end.");
            }
        }
        boolean validInput = false;

        while (!validInput) {

            try {
                System.out.println("Enter a number A and a second number B: ");
                a = sc.nextInt();
                b = sc.nextInt();
                sc.nextLine();
                int c = 0;
                System.out.println("Your numbers are :" + "\nA : " + a + "\nB : " + b);
                System.out.println("Enter +,-,*, or / ");
                String op = sc.nextLine();
                if (op.equals("+")) {
                    c = a + b;
                    System.out.println("a + b = " + c);
                } else if (op.equals("-")) {
                    c = a - b;
                    System.out.println("a - b = " + c);
                } else if (op.equals("*")) {
                    c = a * b;
                    System.out.println("a * b = " + c);
                } else if (op.equals("/")) {
                    if (b == 0) {
                        System.out.println("Please don't divide by zero");
                        continue;
                    }
                    c = a / b;
                    System.out.println("a / b = " + c);
                } else System.out.println("Invalid input");
                validInput = true;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a integer only");
            }
        }
        Random random = new Random();
        try {
            int[] arr2 = new int[10];
            for (int i = 0; i < arr2.length; i++) {
                arr2[i] = random.nextInt(100) + 1;
            }
            System.out.println(Arrays.toString(arr2));
            System.out.println("Please enter an index (0-9): ");
            int index = sc.nextInt();
            System.out.println("arr[" + index + "] = " + arr2[index]);
            System.out.println("Array: " + Arrays.toString(arr2));
        }catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Please enter a valid index");
        }catch (InputMismatchException e) {
            System.out.println("Please enter a integer only");
            sc.nextLine();
        }
        sc.nextLine();
    }
}

