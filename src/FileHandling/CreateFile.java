package FileHandling;

import java.io.File;
import java.io.IOException;

// 1. create a file
// 2. getting the file information
// 3. write into file
// 4. read the contents in a file
// 5. Delete a file
public class CreateFile {
    public static void main(String[] args) throws IOException {

        // File file1 = new File("file2.txt");

        File file1 = new File("C:\\Users\\HP\\OneDrive\\Desktop\\javaFile\\file13.txt");

        if(file1.createNewFile()){
            System.out.println(file1.getName());
        }else {
            System.out.println("file1 already exist");
        }
    }
}
