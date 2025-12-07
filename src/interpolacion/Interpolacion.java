/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package interpolacion;

/**
 *
 * @author labitson
 */
public class Interpolacion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /*double x0 = 10;
        double x1 = 20;
        double y0 = 999.7;
        double y1 = 998.2;
        
        double x = 15;
        
        InterpolacionLineal IL = new InterpolacionLineal();
        System.out.println(IL.resolverLineal(x0, x1, y0, y1, x));*/
        
        double[] x = {0, 5, 10, 15};
        double[] y = {0, 20, 35, 45};
        
        // 0,0 = 5,20 : 5,20 = 10,35 : 10,35 = 15,45
        
        double valorX = 7;
        
        InterpolacionLineal IL = new InterpolacionLineal();
        System.out.println("y("+valorX+")= "+IL.resolverMultiple(x, y, valorX));
        
        
        
    }
    
}
