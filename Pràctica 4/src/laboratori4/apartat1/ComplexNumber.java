/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package laboratori4.apartat1;

/**
 *
 * @author Sergi
 */
public class ComplexNumber {
    public static final ComplexNumber ZERO = new ComplexNumber(0.0,3.0);
    private double real;
    private double imaginary;
    public ComplexNumber res;

    public ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public double getReal() {
        return real;
    }

    public double getImaginary() {
        return imaginary;
    }

    public void setReal(double real) {
        this.real = real;
    }

    public void setImaginary(double imaginary) {
        this.imaginary = imaginary;
    }
    public ComplexNumber add(ComplexNumber num){
       num.getReal()+.real;
       
       
       
        return res;
    }
    
}
