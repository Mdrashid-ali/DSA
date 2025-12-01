/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mdras
 */
import java.util.LinkedList;
public class LinkedList {
    
    public static void main(String[] args){
        LinkedList<String> brands = new LinkedList<String>();
        brands.addFirst("Caliber");
        brands.add(1,"Goldstar");
        brands.add( 2,"Sports");
        brands.addLast("Nike");
        //brands.removeFirst();
        //brands.removeLast();
        brands.remove(1);
        //brands.contains(2);
       
        
        
        
        System.out.println("Shoes Brands :"+brands);
    }
    
}
