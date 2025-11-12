import java.util.Scanner;

public class BioskopWithScanner10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int baris, kolom;
        String nama;
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.println("\n=== MENU BIOSKOP ===");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            int pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nama: ");
                    nama = input.nextLine();

                    boolean validSeat = false;
                    while (!validSeat) {
                        while (true) {
                            System.out.print("Masukkan baris (1-4): ");
                            baris = input.nextInt();
                            if (baris >= 1 && baris <= 4) {
                                break;
                            } else {
                                System.out.println("Nomor baris tidak valid. Harap masukkan nomor baris antara 1 dan 4.");
                            }
                        }

                        while (true) {
                            System.out.print("Masukkan kolom (1-2): ");
                            kolom = input.nextInt();
                            if (kolom >= 1 && kolom <= 2) {
                                break;
                            } else {
                                System.out.println("Nomor kolom tidak valid. Harap masukkan nomor kolom antara 1 dan 2.");
                            }
                        }

                        if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("Tempat duduk ini sudah terisi, silakan pilih tempat duduk lain.");
                        } else {
                            penonton[baris - 1][kolom - 1] = nama;
                            System.out.println("Penonton berhasil ditambahkan.");
                            validSeat = true;
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n=== DAFTAR PENONTON ===");
                    for (int i = 0; i < 4; i++) {
                        for (int j = 0; j < 2; j++) {
                            System.out.print((penonton[i][j] != null ? penonton[i][j] : "***") + "\t");
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("Keluar dari program.");
                    return;

                default:
                    System.out.println("Pilihan tidak valid. Silakan pilih 1-3.");
            }
        }
    }
}
