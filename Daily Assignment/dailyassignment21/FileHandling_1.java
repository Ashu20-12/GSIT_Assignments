package dailyassignment21;

import java.io.BufferedReader;
import java.io.FileReader;

public class FileHandling_1 {

	public static void main(String[] args) {
		int count = 0;

        try {
            FileReader fr = new FileReader("D:\\FileHandling_Texts\\paragraph.txt");
            BufferedReader br = new BufferedReader(fr);

            String line;

            while ((line = br.readLine()) != null) {

                String[] words = line.split(" ");

                count = count + words.length;
            }
            br.close();
            System.out.println("Total number of words: " + count);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        

	}

}
