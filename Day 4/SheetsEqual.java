import java.util.Arrays;

class SheetsEqual {

    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] sheet1 = {
            {"Name", "Age", 20},
            {"John", 25, 85.5},
            {"Marks", new Object[]{90, 95, 80}}
        };

        Object[][] sheet2 = {
            {"Name", "Age", 20},
            {"John", 25, 85.5},
            {"Marks", new Object[]{90, 95, 80}}
        };

        System.out.println("Sheets Equal: " +
                areSheetsEqual(sheet1, sheet2));

        System.out.println("Sheet 1 Digest: " +
                sheetDigest(sheet1));

        System.out.println("Sheet 2 Digest: " +
                sheetDigest(sheet2));

        System.out.println("Digests Equal: " +
                (sheetDigest(sheet1) == sheetDigest(sheet2)));
    }
}