import java.util.*;

public class Tugas04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] responden = new int[10][6];

        System.out.println("=== SURVEI KEPUASAN LAYANAN ===");

        for (int i = 0; i < responden.length; i++) {
            System.out.println("Responden ke-" + (i + 1));
            double nilai = 0;

            for (int j = 0; j < responden[0].length; j++) {
                System.out.println("Pertanyaan " + (j + 1) + " (1-5)");
                responden[i][j] = sc.nextInt();

                if (responden[i][j] < 1 || responden[i][j] > 5) {
                    System.out.println("Nilai input diluar rentang. Silahkan input ulang!!");
                    j--;
                    continue;
                }
                nilai += responden[i][j];
            }
            System.out.println("Nilai rata-rata responden = " + nilai / 6);
        }
        System.out.println("\n==== RATA-RATA SETIAP PERTANYAAN ====");
        for (int j = 0; j < responden[0].length; j++) {
            double rata = 0;

            for (int i = 0; i < responden.length; i++) {
                rata += responden[i][j];
            }
            System.out.println("Pertanyaan " + (j + 1) + " : " + rata / 10);
        }

        double rataKeseluruhan = 0;
        for (int i = 0; i < responden.length; i++) {
            for (int j = 0; j < responden[0].length; j++) {
                rataKeseluruhan += responden[i][j];
            }
        }
        System.out.println("\n==== RATA RATA KESELURUHAN ====");
        System.out.println("Rata-rata keseluruhan : " + (rataKeseluruhan / 60));

        sc.close();
    }
}
