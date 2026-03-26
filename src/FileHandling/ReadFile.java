package FileHandling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFile {
    public static void main(String[] args) throws FileNotFoundException {
        File file1 = new File("C:\\Users\\HP\\OneDrive\\Desktop\\javaFile\\file12.txt");

        Scanner sc = new Scanner(file1);
        /*BufferedReader sc = new BufferedReader(file1);*/

        while(sc.hasNextLine()){
            String data = sc.nextLine();
            System.out.println(data);
        }
        sc.close();
    }
}
