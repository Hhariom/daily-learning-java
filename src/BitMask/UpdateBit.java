/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package BitMask;
import java.util.*;
/**
 *
 * @author hp
 */
public class UpdateBit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int oper = sc.nextInt();
        
        int num = 5;//0101
        int pos = 2;
        int bitMas = 1<<pos;
        
        if(oper == 1){
            //set bit 
            int newnum = bitMas | num;
            System.out.println("the nuw num is after update value is "+newnum);
        }else{
            int newBitNum = ~bitMas;
            int newNum = newBitNum & num;
            System.out.println("the bitmas is "+newNum);
        }
    }
}
