public class ProductIDGenerator {
    private static int bookID = 0;
    private static int stationeryID = 0;

    public static String generateBookID() {
        return "B-" + ++bookID;
    }

    public static String generateStationeryID() {
        return "STA-" + ++stationeryID;
    }
}