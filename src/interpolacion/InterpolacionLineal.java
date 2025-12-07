/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interpolacion;

/**
 *
 * @author labitson
 */
public class InterpolacionLineal {
    public double resolverLineal(double x0, double x1, double y0, double y1, double x){
        return y0 + ((y1-y0) / (x1 - x0) * (x - x0));
    }
    
    public double resolverMultiple(double[] x, double[] y, double valorX){
        for(int i = 0; i < x.length - 1; i++){
            if(valorX >= x[i] && valorX <= x[i+1]){ // 
                return resolverLineal(x[i], x[i+1], y[i], y[i+1], valorX);
            }
        }
        return 0;
    }
}
