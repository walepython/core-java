package FileHandling;

import java.io.*;


public class FileHandNewMethod {

    public static void main(String[] args) throws IOException {

        File file1 = new File("C:\\Users\\HP\\OneDrive\\Desktop\\javaFile\\file12.txt");
        FileOutputStream fos = new FileOutputStream(file1);
        DataOutputStream dos = new DataOutputStream(fos);
        dos.writeUTF("hello java file in stream \n hello my java code");
        //System.out.println("the file has been created successfully");


        // to read the content in the file

        FileInputStream fis = new FileInputStream(file1);
        DataInputStream dis = new DataInputStream(fis);
        String str = dis.readUTF();
        System.out.println(str);
    }

}
