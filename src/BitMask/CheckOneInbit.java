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
public class CheckOneInbit {
    public static void main(String[] args) {
        int num = 29;
        int cout=0;
        while (num>0){
            if((num & 1)==1){
                cout++;
            }
            num = num>>1;
        }
        System.out.println("the count of one is "+cout);
    }
}
