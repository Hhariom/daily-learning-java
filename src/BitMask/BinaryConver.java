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
public class BinaryConver {
    public static void main(String[] args) {
        int num = 29 ;
        String binary = "110011";
        String newBinary = decimalToBinary(num);
        System.out.println("the decimal number conevert to binary is "+newBinary);
        int newDecimal = binaryTOdecimal(binary);
        System.out.println("the binary number convert to decimal is "+newDecimal);
    }
   
        public static String decimalToBinary(int num) {
            return Integer.toBinaryString(num);
        }
        public static int binaryTOdecimal(String binary){
            return Integer.parseInt(binary,2);
        }
}
