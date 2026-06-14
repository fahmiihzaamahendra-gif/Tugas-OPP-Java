/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author fahmi
 */
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Mahasiswa[] daftar = new Mahasiswa[5];

        daftar[0] = new Mahasiswa("Andi Pratama",
                "244001",
                "Teknik Informatika",
                3.75);

        daftar[1] = new Mahasiswa("Budi Santoso",
                "244002",
                "Sistem Informasi",
                3.40);

        daftar[2] = new Mahasiswa("Citra Lestari",
                "244003",
                "Teknik Informatika",
                3.90);

        daftar[3] = new Mahasiswa("Joni Suhartono",
                "244004",
                "Teknik Industri",
                3.00);

        daftar[4] = new Mahasiswa("Bulan Suci",
                "244005",
                "Akuntansi",
                3.20);

        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String cariNim = input.nextLine();

        System.out.print("Masukkan IPK baru: ");
        double ipkBaru = input.nextDouble();

        boolean ditemukan = false;

        for (Mahasiswa mhs : daftar) {

            if (mhs.getNim().equals(cariNim)) {

                mhs.updateIpk(ipkBaru);

                System.out.println("\nData berhasil diperbarui!\n");

                mhs.tampilkanInfo();

                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Mahasiswa tidak ditemukan.");
        }

        input.close();
    }
}