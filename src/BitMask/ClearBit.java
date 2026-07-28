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
public class ClearBit {
    public static void main(String[] args) {
        int num = 5;//0101
        int pos = 0;
        int bitMas = 1<<pos;
        
        int newBitMas = ~bitMas;
        
        int newNum = newBitMas & num;
         
        System.out.println("the clearBit result is "+newNum);
    }
}
