import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day1
{
    static void main() {
        File ids = new File("ids");

        try(Scanner idReader = new Scanner(ids))
        {
            int[] singleID = new int[1000];
            while (idReader.hasNext())
            {
                int line = idReader.nextInt();
                singleID[line] += 1;
            }

            int[] topThree = new int[3];
            int[] topThreeValues = new int[3];

            for (int i = 0; i < singleID.length; i++)
            {

                if(singleID[i] < 3 && singleID[i] != 0){System.out.println(i);}

            }
            //System.out.println(topThreeValues[0] * topThreeValues [1] * topThreeValues[2]);
        } catch (FileNotFoundException e)
        {
            System.out.println("No files?");
        }
    }
}
