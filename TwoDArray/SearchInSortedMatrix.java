public class SearchInSortedMatrix {

    public static boolean staircaseSearch(int matrix[][], int key) {// O(m+n)
        int row = 0, col = matrix[0].length-1;

        while(row < matrix.length && col >= 0) {
            if(matrix[row][col] == key) {
                System.out.println("Found key at (" + row + "," + col + ")");
                return true; // true means key mil geya
            }

            else if(key < matrix[row][col]) {//Move left
                col--;
            }
            else {//Move down
                row++;
            }
        }
        System.out.println("Key is not found!");
        return false;
    }
    public static void main(String args[]) {
        int matrix[][] = {{10, 20, 30, 40},
                          {15, 25, 35, 45},
                          {27, 29, 37, 48},
                          {32, 33, 39, 50}};
        int key = 33;
        staircaseSearch(matrix, key);
    }
}
