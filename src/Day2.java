import java.io.File;
import java.io.FileNotFoundException;
import java.io.Reader;
import java.text.StringCharacterIterator;
import java.util.HashMap;
import java.util.Scanner;

public class Day2 {
    static File waypoints = new File("waypoints");

    static HashMap<Character, Integer> waypointCoordinates = new HashMap<Character, Integer>();

    //position is like a looping number line with each letter in roygbv assigned a coordinate in its order r = 0, 0 = 1, ...etc
    static int distanceTraveled = 0;
    static int currentPosition = 0;

    static void main()
    {


        for (int i = 0; i < 6; i++) {
            String roygbv = "roygbv";

            waypointCoordinates.put(roygbv.charAt(i), i);
        }
        System.out.println(waypointCoordinates);
        try(Scanner instructions = new Scanner(waypoints))
        {
            String instructionLetters = instructions.next();

            findOptimalDistance(instructionLetters);
            findRawDistance(instructionLetters);



        } catch (FileNotFoundException e)
        {
            System.out.println("File not Found");
        }
    }

    //finds then sets the distance between each point
    static void findRawDistance(String instructions){
       distanceTraveled = 0;

        for (int i = 0; i < instructions.length(); i++) {
            int charPosition = waypointCoordinates.get(instructions.charAt(i));
            distanceTraveled += waypointDistance(charPosition);
            currentPosition = charPosition;
        }
        System.out.println(distanceTraveled);
    }

    static void findOptimalDistance(String instructions){
        int[] hasLetter = new int[6];

        for (int i = 0; i < instructions.length(); i++) {
            int charPosition = waypointCoordinates.get(instructions.charAt(i));
            if (hasLetter[charPosition] == 1){continue;}
            hasLetter[charPosition] = 1;
        }
        int totalGaps = 0;
        int gap = 0;
        for (int i = 0; i < 6; i++) {
            if (hasLetter[i] == 0){gap += 1;}
            if (hasLetter[i] == 1){
                totalGaps += gap;
                gap = 0;
            }
        }
        distanceTraveled = 6 * instructions.length() - totalGaps;
        for (int j : hasLetter) {
            System.out.println(j);
        }

        System.out.println("optimal distance:" + distanceTraveled);
    }

    static int waypointDistance(int nextPosition){
        int distance = nextPosition - currentPosition;
        if (distance <= 0){distance += 6;}
        return distance;
    }
}
