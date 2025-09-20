

import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Test {

    public static void main(String[] args) {
        
         Scanner sc = new Scanner(System.in);
         System.out.print("Nhap ma san pham: ");
         String id = sc.nextLine();
        
         System.out.print("Nhap ten san pham: ");
         String name = sc.nextLine();
        
         System.out.print("Nhap gia goc: ");
         long price = Long.parseLong(sc.nextLine());
        
         System.out.print("Nhap % giam gia: ");
         int discount = Integer.parseInt(sc.nextLine());
     
         
         Product collProduct = new Product(id, name, price, discount);
        System.out.println("--- Thong tin san pham ---\n"+"Ma: "+collProduct.id+"\nTen: "+collProduct.name+"\nGia goc: "+collProduct.price+"\nGiam gia: "+collProduct.discount+"%");
        System.out.printf("Gia sau giam: %.1f\n", collProduct.getFinalPrice());
        Product.storeInfo();
    }
    
   
  
}
