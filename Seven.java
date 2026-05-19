import java.io.*;

public class Seven {

    public static void main(String[] args) {

        FileReader fr = null;

        try {
            fr = new FileReader("test.txt"); 

            int ch;
            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");

        } catch (IOException e) {
            System.out.println("Error reading file!");

        } finally {
            try {
                if (fr != null) {
                    fr.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing file");
            }

            System.out.println("Closing file...");
        }
    }
}