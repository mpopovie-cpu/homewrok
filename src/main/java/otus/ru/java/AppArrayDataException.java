package otus.ru.java;

public class AppArrayDataException extends RuntimeException {

    public AppArrayDataException(int row, int col) {
         super("Invalid data at cell[" + row + "][" + col + "]");
    }
}
