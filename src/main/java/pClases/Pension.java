/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pClases;

/**
 *
 * @author rambr
 */
public class Pension {   
    //1
    public int categoria;
    public double promedio;
    
    //2
    public double determinaPension(){
        switch(categoria){
            case 0: return 550;
            case 1: return 500;
            case 2: return 460;
            default: return 400;
        }
    }
    public double calculaDescuento(){
        if(promedio<=13.99)
            return 0;
        else if(promedio<=15.99)
            return 0.1*determinaPension();
        else if(promedio<=17.99)
            return 0.12*determinaPension();
        else 
            return 0.15*determinaPension();
    }
    public double determinaNuevaPension(){
        return determinaPension()-calculaDescuento();
    }
    
}




