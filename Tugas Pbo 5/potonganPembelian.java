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
public class potonganPembelian {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in); 
        
        double totalBelanja;
        double diskon;
        double bayar;
        
        System.out.print("Total pembelian Rp : ");
        totalBelanja = input.nextDouble();

        if(totalBelanja < 50000){
            diskon = totalBelanja * 0.05;
        }
        else{
            diskon = totalBelanja * 0.20;
        }

        bayar = totalBelanja - diskon;

        System.out.println("Besarnya potongan Rp : " + diskon);
        System.out.println("Jumlah yang harus dibayarkan Rp : " + bayar);

    }    
}
