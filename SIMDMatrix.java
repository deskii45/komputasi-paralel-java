public class SIMDMatrix {

    public static void main(String[] args) {
        int[] A = {1, 2, 3, 4};
        int[] B = {5, 6, 7, 8};
        int[] C = new int[A.length];

        for (int i = 0; i < A.length; i++) {
            C[i] = A[i] * B[i];
        }

        System.out.println("Hasil SIMD:");
        for (int val : C) {
            System.out.print(val + " ");
        }
    }
}