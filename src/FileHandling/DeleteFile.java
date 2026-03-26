package FileHandling;

import java.io.File;

public class DeleteFile {
    public static void main(String[] args) {

        File file1 = new File("C:\\Users\\HP\\OneDrive\\Desktop\\javaFile\\file1.txt");
        if(file1.exists()){
            file1.delete();
            System.out.println("the file has been deleted");
        }
        else{
            System.out.println("the file does not exist");

        }
    }
}
