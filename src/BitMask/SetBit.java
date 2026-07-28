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
public class SetBit {
    public static void main(String[] args) {
        int num = 5;//0101
        int pos = 1;
        int bitMas = 1<<pos;
        
        int newNum = bitMas | num;
        System.out.println("the new num is "+ newNum);
    }
}
