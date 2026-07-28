/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Functions;
import java.util.*;
/**
 *
 * @author hp
 */
public class circumference {
    public static void radiousFinction(int radious) {
        float reslt = 2*22/7*radious;
        System.out.println("the radius :"+reslt);
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("please inter radius :");
        int radius = sc.nextInt();
        radiousFinction(radius);
    }
}
