import java.io.*;
import java.util.*;

public class FileSeparator{
    public static void main(String[] args) {
        try {
            // Input file
            File inputFile = new File("numbers.txt");
            Scanner sc = new Scanner(inputFile);

            // Output files
            PrintWriter evenWriter = new PrintWriter("even.txt");
            PrintWriter oddWriter = new PrintWriter("odd.txt");

            // Read numbers and separate
            while (sc.hasNextInt()) {
                int num = sc.nextInt();

                if (num % 2 == 0) {
                    evenWriter.print(num + " ");
                } else {
                    oddWriter.print(num + " ");
                }
            }

            sc.close();
            evenWriter.close();
            oddWriter.close();

            // Read and display even.txt
            System.out.print("Even File: ");
            Scanner evenReader = new Scanner(new File("even.txt"));
            while (evenReader.hasNext()) {
                System.out.print(evenReader.next() + " ");
            }
            evenReader.close();

            System.out.println();

            // Read and display odd.txt
            System.out.print("Odd File: ");
            Scanner oddReader = new Scanner(new File("odd.txt"));
            while (oddReader.hasNext()) {
                System.out.print(oddReader.next() + " ");
            }
            oddReader.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
