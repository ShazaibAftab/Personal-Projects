/* Shazaib Aftab
 * Start Date: Friday, December 20, 2024
 * End Date: Friday, January 10, 2025
 * Program Name: TreasureHunt
 * 
 * Decription: This program reads and checks if there is a single integer on the first line of
 * the Input.txt file to determine how many maps need to searched. Then, the dimenions of the 
 * map after the second line has been checked for integers. If there are exactly 2 integers 
 * separated by a space, then the dimensions will be determined by the two integers given (the
 * first integer is represented by R for rows, and the second integer is represented by C for
 * columns). The map is loaded from the char array which has the dimensions that were inputted
 * by the user. The char array is then searched for the starting point, and if there is one, the
 * coordinates of the starting point will be stored in variables. The timer function starts just
 * before the searchTreasure method is called, whish recursively searches for the treasure
 * (represented by T) horizontally and vertically, using conditions to determine the location
 * of the treasure. If the treasure is found, the program will state its location, as well as the
 * time it took to locate the treasure in seconds and milliseconds. The time is added to a total
 * after each test case is searched through.
 */

import java.io.*;

public class TreasureHunt
{
    public static void main(String[] args)
    {
        String filename = args.length > 0 ? args[0] : "src/Input.txt";
        try (BufferedReader reader = new BufferedReader(new FileReader(filename)))
        {
            String first = reader.readLine();
            if (first == null) throw new IOException("Missing test-case count.");
            int testCases = Integer.parseInt(first.trim());
            if (testCases < 1 || testCases > 10)
                throw new IOException("Use between 1 and 10 test cases.");
            long totalTime = 0;
            for (int test = 1; test <= testCases; test++)
            {
                String line = reader.readLine();
                if (line == null) throw new IOException("Missing map dimensions.");
                String[] dimensions = line.trim().split("\\s+");
                if (dimensions.length != 2) throw new IOException("Specify rows and columns.");
                int rows = Integer.parseInt(dimensions[0]);
                int cols = Integer.parseInt(dimensions[1]);
                if (rows <= 0 || cols <= 0) throw new IOException("Map dimensions must be positive.");
                char[][] map = new char[rows][cols];
                int startRow = -1, startCol = -1, starts = 0;
                for (int row = 0; row < rows; row++)
                {
                    line = reader.readLine();
                    if (line == null || line.length() != cols)
                        throw new IOException("Map row does not match the declared width.");
                    map[row] = line.toCharArray();
                    for (int col = 0; col < cols; col++)
                    {
                        if (map[row][col] == 'S') { startRow = row; startCol = col; starts++; }
                    }
                }
                if (starts != 1) throw new IOException("Each map must have exactly one starting point S.");
                long startTime = System.nanoTime();
                boolean[][] visited = new boolean[rows][cols];
                boolean found = searchTreasure(map, visited, startRow, startCol);
                long duration = System.nanoTime() - startTime;
                totalTime += duration;
                System.out.println("Map " + test + ":");
                if (found)
                {
                    for (int row = 0; row < rows; row++)
                        for (int col = 0; col < cols; col++)
                            if (map[row][col] == 'T' && visited[row][col])
                                System.out.printf("Treasure found at row %d column %d%n", row + 1, col + 1);
                }
                else System.out.println("Treasure not found");
                System.out.printf("Search duration in milliseconds: %.6f%n", duration / 1_000_000.0);
            }
            System.out.printf("Total search duration in milliseconds: %.6f%n", totalTime / 1_000_000.0);
        }
        catch (IOException | NumberFormatException e)
        {
            System.err.println("Invalid input: " + e.getMessage());
        }
    }
    private static boolean searchTreasure(char[][] map, boolean[][] visited, int row, int col)
    {
        // Checks the bounds and walls
        if (row < 0 || row >= map.length || col < 0 || col >= map[0].length || map[row][col] == 'X' || visited[row][col])
        {
            return false;
        }
        
        // Marks the current cell as visited
        visited[row][col] = true;

        // If treasure is found, return true
        if (map[row][col] == 'T')
        {
            return true;
        }

        // Explores adjacent cells (up, down, left, and right)
        if (searchTreasure(map, visited, row - 1, col) || searchTreasure(map, visited, row + 1, col) || searchTreasure(map, visited, row, col - 1) || searchTreasure(map, visited, row, col + 1))
        {
            return true;
        }
        return false;
    }
    public static boolean isInteger(String s) // This method is used to determine if a string can be converted to an integer
    {
        if (s == null || s.isEmpty())
        {
            return false;
        }
        for (int i = 0; i < s.length(); i++)
        {
            if (!Character.isDigit(s.charAt(i)))
            {
                return false;
            }
        }
        return true;
    }
}