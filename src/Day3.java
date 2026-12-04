//make list of coordinates of each tree
//for each coordinate in the row check all coordinates to the right of the coordinate make a list of all the cords with trees
//for each coordinate in a collumn check all below it and make a list of all cords with trees
//For each x value run a for loop checking every y value if there is a tree then add +1 to trees if there is



import java.io.File;
import java.io.FileNotFoundException;
import java.io.Reader;
import java.util.Scanner;
import java.util.Vector;

public class Day3 {

    static File forestFile = new File("forest");
    //look at file and check number of lines
    static boolean[][] forest;
    static int[][] treePositions;

    final static int numRows = 141;
    static int numSquares = 0;

    static void main()
    {


        try(Scanner scanner = new Scanner(forestFile)){
            String currentLine = scanner.nextLine();
            int lineLength = currentLine.length();

            forest = new boolean[numRows][lineLength];
            treePositions = new int[numRows][lineLength];

            int treePositionIndex = 0;
            //fills forest with true or false values representing each tree/non tree
            //places all the x coordinates of the trees in tree positions for later
            for (int y = 0; y < lineLength; y++) {

                for (int x = 0; x < lineLength; x++) {
                    boolean isTree = currentLine.charAt(x) == '#';
                    forest[y][x] = isTree;
                    if (isTree){
                        treePositions[y][treePositionIndex] = x;
                        treePositionIndex++;
                    }
                }
                if(y != lineLength - 1) currentLine = scanner.nextLine();
                treePositionIndex = 0;
            }
            //checks in each row for each x value starting at that x value will check each after it for if it's a square
            //
            String numberMap = "";
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    numberMap += treePositions[i][j];
                }
                System.out.println(numberMap);
                numberMap = "";
            }
            for (int y = 0; y < numRows -1; y++) {
                for (int x = 0; x < lineLength; x++) {
                    if(x != 0 && treePositions[y][x] == 0){break;}
                    // x to be the inital point
                    //for checks each tree in the treePositions array
                    //take the difference of position between initial x and position of d
                    //check position of inital x at y + distance for one tree
                    //check po
                    for(int d = x + 1; d < lineLength; d++){
                        if(treePositions[y][d] == 0){break;}
                        int distance = treePositions[y][d] - treePositions[y][x];
                        int yPosition = y + distance;

                        if(yPosition > numRows -1){break;}

                        checkSquare(yPosition, treePositions[y][x], treePositions[y][d]);


                        /*System.out.println("point at y " + checkPoint(distanceY, treePositions[y][x]));
                        System.out.println("diaganol point " + checkPoint(distanceY, distanceX));*/

                    }
                }
            }

            System.out.println("number of squares " + numSquares);

        } catch (FileNotFoundException e)
        {
            System.out.println("file not found");
        }

    }

    static boolean checkPoint(int y, int x){
        return forest[y][x];
    }
    static void checkSquare(int y, int initialX, int secondX){
        if (checkPoint(y, initialX)){
            if (checkPoint(y,secondX)){
                numSquares++;
            }
        }
    }

}
