public class Laba1 {
    public static void main(String[] args) {
        int[][] array = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };
        
        int columnNumber = findColumnWithMaxAverage(array);
        System.out.println("Nomer stolbca s maksimal'nym srednim arifmeticheskim: " + columnNumber);
        
        System.out.println("\nSrednie znacheniya po stolbcam:");
        for (int j = 0; j < array[0].length; j++) {
            double avg = calculateColumnAverage(array, j);
            System.out.printf("Stolbec %d: %.2f%n", j, avg);
        }
    }
    
    public static int findColumnWithMaxAverage(int[][] array) {
        if (array == null || array.length == 0 || array[0].length == 0) {
            throw new IllegalArgumentException("Massiv ne mozhet byt' pustym");
        }
        
        int maxColumnIndex = 0;
        double maxAverage = calculateColumnAverage(array, 0);
        
        for (int j = 1; j < array[0].length; j++) {
            double currentAverage = calculateColumnAverage(array, j);
            if (currentAverage > maxAverage) {
                maxAverage = currentAverage;
                maxColumnIndex = j;
            }
        }
        
        return maxColumnIndex;
    }
    
    public static double calculateColumnAverage(int[][] array, int columnIndex) {
        int sum = 0;
        int count = array.length;
        
        for (int i = 0; i < array.length; i++) {
            sum += array[i][columnIndex];
        }
        
        return (double) sum / count;
    }
}