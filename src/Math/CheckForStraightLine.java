package Math;

public class CheckForStraightLine {
    public boolean checkStraightLine (int[][] coordinates) {
        int n = coordinates.length;
        if (n <= 2) {
            return true; // Any two points are always on a straight line
        }

        // Calculate the slope between the first two points beca    use we will use it as a reference for the rest of the points as these points should have the same slope to be on the same line.
        int x0 = coordinates[0][0];
        int y0 = coordinates[0][1];
        int x1 = coordinates[1][0];
        int y1 = coordinates[1][1];

        // Use cross multiplication to avoid floating-point precision issues
        for (int i = 2; i < n; i++) {
            int x2 = coordinates[i][0];
            int y2 = coordinates[i][1];

            // Check if the slope between (x0, y0) and (x1, y1) is equal to the slope between (x0, y0) and (x2, y2)
            if ((y1 - y0) * (x2 - x0) != (y2 - y0) * (x1 - x0)) {
                return false; // If slopes are not equal, points are not on the same line
            }
        }
return true;
    }

    public static void main(String[] args) {
        CheckForStraightLine cs = new CheckForStraightLine();
        int[][] coordinates = {{1,2},{2,3},{3,4},{4,5},{5,6},{6,7}};
        boolean result = cs.checkStraightLine(coordinates);
        System.out.println("The points are on a straight line: " + result);
    }
}
