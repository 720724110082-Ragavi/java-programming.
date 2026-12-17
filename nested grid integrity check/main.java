import java.util.Arrays;

public class GridIntegrity {

    static boolean areSheetsEqual(
        Object[][] a, Object[][] b) {

        return Arrays.deepEquals(a, b);
    }

    static int sheetDigest(Object[][] grid) {

        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] grid1 = {
            {"Java", 10, 20.5},
            {"Python", 20, 30.5}
        };

        Object[][] grid2 = {
            {"Java", 10, 20.5},
            {"Python", 20, 30.5}
        };

        System.out.println(
            "Sheets Equal: " +
            areSheetsEqual(grid1, grid2));

        System.out.println(
            "Grid 1 Digest: " + sheetDigest(grid1));

        System.out.println(
            "Grid 2 Digest: " + sheetDigest(grid2));
    }
}