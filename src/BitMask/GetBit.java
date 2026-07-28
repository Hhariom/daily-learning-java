/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package BitMask;

/**
 *
 * @author hp
 */
public class GetBit {
    public static void main(String[] args) {
     int num = 5;//0101
     int pos =2;
     int bitMas = num<<pos;
     if((bitMas & num)== 0){
         System.out.println("bit is 0");
     }else {
         System.out.println("bit is 1");
     }
    }
    
}
