package JavaProblems;

import java.util.Arrays;

public class ProblemThree {
    public static void main(String[] args) {
        int arr[] = {12, 4, 3, 1, 9, 657};
        int n = 3; // Mencari elemen terbesar ke-3

        int ans = Arrays.stream(arr)
                .boxed()                                  // [2] ubah ke Stream<Integer>
                .sorted((a, b) -> Integer.compare(b, a))  // urutkan descending
                .skip(n - 1)                              // [3] lewati 2 elemen pertama
                .findFirst()                              // [4] ambil elemen berikutnya
                .orElse(0);                               // [5] nilai default

        System.out.println("The 3rd largest element is: " + ans);
    }
}