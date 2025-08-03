package JavaMaster.oops_basic.fileStreams;

import java.io.FileWriter;
import java.io.IOException;

public class WriteToFile {
    public static void main(String[] args) {
        try(FileWriter writer = new FileWriter("Students.txt")){
            writer.write("Alice,22\n");
            writer.write("Bob, 24\n");
            writer.write("Charlie,21\n");
            System.out.println("Data Written to file successfully");

        }catch (IOException e)
        {
            System.out.println("Error Writing to File :"+e.getMessage());
        }
    }
}
