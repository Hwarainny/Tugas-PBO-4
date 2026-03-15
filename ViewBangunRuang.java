/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */
class BangunRuang {
    public double volume(){
        return 0;
    }
    public double luaspermukaan(){
        return 0;
    }
}

class Balok extends BangunRuang{
    private double p, l, t;
    
    public void setDiketB(double p, double l, double t){
        this.p = p;
        this.l = l;
        this.t = t;
    }
    public double getP(){
        return p;
    }
    public double getL(){
        return l;
    }
    public double getT(){
        return t;
    }    
    public double volume(){
        return getP() * getL() * getT();
    }
    public double luaspermukaan(){
        return 2 * ((getP()*getL()) + (getP()*getT()) + (getL()*getT()));
    }
}

class Kubus extends BangunRuang{
    private double s;
    
    public void setDiketK(double s){
        this.s = s;
    }
    public double getS(){
        return s;
    }
    public double volume(){
        return s * s * s;
    }
    public double luaspermukaan(){
        return 6 * s * s;
    }
}

public class ViewBangunRuang{
    public static void main(String[] args){
        Balok b = new Balok();
        Kubus k = new Kubus();
        b.setDiketB(5, 8, 4);
        k.setDiketK(3);
        
        System.out.println("----------Bangun Ruang----------");
        System.out.println("1. Balok");
        System.out.println("   Volume : " + b.volume());
        System.out.println("   Luas Permukaan : " + b.luaspermukaan());
        System.out.println("2. Kubus");
        System.out.println("   Volume : " + k.volume());
        System.out.println("   Luas Permukaan : " + k.luaspermukaan());
    }
}
