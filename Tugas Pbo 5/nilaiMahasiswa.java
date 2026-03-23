/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas.pbo.pkg5;
import java.util.Scanner;
/**
 *
 * @author ASUS

*/
public class nilaiMahasiswa {
    public static void main (String[]args){
        Scanner input = new Scanner(System.in);
        
        String npm, nama, grade, keterangan;
        double absen, tugas, uts, uas, rata;
        
        System.out.print("NPM : ");
        npm = input.nextLine();

        System.out.print("Nama Mahasiswa : ");
        nama = input.nextLine();

        System.out.print("Nilai Kehadiran : ");
        absen = input.nextDouble();

        System.out.print("Nilai Tugas : ");
        tugas = input.nextDouble();

        System.out.print("Nilai UTS : ");
        uts = input.nextDouble();

        System.out.print("Nilai UAS : ");
        uas = input.nextDouble();
        
         rata = (0.1 * absen) + (0.2 * tugas) + (0.3 * uts) + (0.4 * uas);

        if(rata <= 45){
            grade = "E";
            keterangan = "KURANG SEKALI";
        }
        else if(rata <= 55){
            grade = "D";
            keterangan = "KURANG";
        }
        else if(rata <= 65){
            grade = "C";
            keterangan = "CUKUP";
        }
        else if(rata <= 75){
            grade = "B";
            keterangan = "BAIK";
        }
        else{
            grade = "A";
            keterangan = "ISTIMEWA";
        }

        System.out.println("\n============= HASIL =============");
        System.out.println("NPM Mahasiswa : " + npm);
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("Nilai Rata-rata : " + rata);
        System.out.println("Grade : " + grade);
        System.out.println("Keterangan : " + keterangan);


    }
}
