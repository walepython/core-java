package FileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteToFile {
    public static void main(String[] args) throws IOException {
        File file1 = new File("C:\\Users\\HP\\OneDrive\\Desktop\\javaFile\\file12.txt");
        FileWriter fr = new FileWriter(file1);
        fr.write("King of java\n helloo guys\t");
//        fr.write("King of java\n helloo guys\n");
        fr.append("Queen of java");  // Adding t at the end of the content
        fr.close();
        System.out.println("Am Done my Guy");
    }
}
