package otus.ru.java;

public class Main {

    public static void main(String[] args) {

        String[][] array = ArrayFactory.createInvalidArray();

        try {
            int sum = sumArray(array);
            System.out.println("Sum of elements = " + sum);
        } catch (AppArraySizeException e) {
            System.out.println("Array size error: " + e.getMessage());
        } catch (AppArrayDataException e) {
            System.out.println("Array data error: " + e.getMessage());
        }
    }

    public static int sumArray(String[][] array) {

        if (array.length != 4) {
            throw new AppArraySizeException("Array must have 4 rows");
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i].length != 4) {
                throw new AppArraySizeException("Row " + i + " must have 4 columns");
            }
        }

        int sum = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                try {
                    sum += Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e) {
                    throw new AppArrayDataException(i, j);
                }
            }
        }

        return sum;
    }
}
