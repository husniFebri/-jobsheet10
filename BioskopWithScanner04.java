import java.util.Scanner;

public class BioskopWithScanner04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int baris, kolom;
        String nama, next;
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.println("=====PILIHAN MENU=====");
            System.out.println("Menu 1 = Input Data Penonton");
            System.out.println("Menu 2 = Tampilkan Daftar Penonton");
            System.out.println("Menu 3 = Exit ");
            System.out.print("Pilih Menu 1-3: ");
            int Menu = sc.nextInt();
            sc.nextLine();

            if (Menu == 1) {
                while (true) {
                    System.out.print("Masukkan nama: ");
                    nama = sc.nextLine();
                    System.out.print("Masukkan baris: ");
                    baris = sc.nextInt();
                    System.out.print("Masukkan kolom: ");
                    kolom = sc.nextInt();
                    sc.nextLine();

                    if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length) {
                        System.out.println("Peringatan!! Kursi pada baris " + baris + ", kolom " + kolom
                                + " tidak tersedia. Silahkan input ulang!");
                        continue;
                    } else if (penonton[baris - 1][kolom - 1] != null) {
                        System.out.println("Peringatan!! Kursi pada baris " + baris + ", kolom " + kolom
                                + " telah diisi oleh " + nama + ". Silahkan input ulang!");
                    }

                    penonton[baris - 1][kolom - 1] = nama;

                    System.out.print("Input penonton lainnya? (y/n): ");
                    next = sc.nextLine();

                    if (next.equalsIgnoreCase("n")) {
                        break;
                    }
                }
            } else if (Menu == 2) {
                System.out.print("\n----Daftar Penonton----");
                for (int i = 0; i < penonton.length; i++) {
                    System.out.println();
                    for (int j = 0; j < penonton[i].length; j++) {
                        if (penonton[i][j] == null) {
                            System.out.printf("%-15s", "***");
                        } else {
                            System.out.printf("%-15s", penonton[i][j]);
                        }
                    }
                }
                System.out.println();
            } else if (Menu == 3) {
                break;
            } else {
                System.out.println("\nMenu tidak tersedia");
                System.out.println();
                continue;
            }
        }
    }
}
