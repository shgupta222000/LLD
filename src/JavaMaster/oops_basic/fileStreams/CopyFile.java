package JavaMaster.oops_basic.fileStreams;

import java.io.*;

public class CopyFile {
    public static void main(String[] args) {
        try(
                BufferedReader reader= new BufferedReader(new FileReader("students.txt"));
                BufferedWriter writer = new BufferedWriter(new FileWriter("students_copy.txt"));

        )
        {
            String line;
            while((line= reader.readLine())!=null)
            {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("File copied Successfully");
        }
        catch (IOException e)
        {
            System.out.println("Error Copying file"+e.getMessage());
        }
    }
}

