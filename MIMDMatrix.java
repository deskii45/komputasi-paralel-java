class MatrixTask extends Thread {
    int[][] A, B, C;
    int row;

    MatrixTask(int[][] A, int[][] B, int[][] C, int row) {
        this.A = A;
        this.B = B;
        this.C = C;
        this.row = row;
    }

    public void run() {
        for (int j = 0; j < B[0].length; j++) {
            for (int k = 0; k < B.length; k++) {
                C[row][j] += A[row][k] * B[k][j];
            }
        }
    }
}

public class MIMDMatrix {

    public static void main(String[] args) throws InterruptedException {
        int[][] A = {{1, 2}, {3, 4}};
        int[][] B = {{5, 6}, {7, 8}};
        int[][] C = new int[2][2];

        Thread t1 = new MatrixTask(A, B, C, 0);
        Thread t2 = new MatrixTask(A, B, C, 1);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Hasil MIMD:");
        for (int[] row : C) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}