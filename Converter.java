public class Converter {
    public static final int InchtoCm = 0;
    private double value_a;
    

    public Converter(double num) {  // constructor
        value_a = num;
    }

    public double InchtoCm(double num) {   // instance method
        return value_a * 2.54;
    }



public double CenttoIn(double num) { //methods for unit conversions

    value_a = value_a/ 2.54;
    return Math.floor(value_a * 100) / 100;

}

public double Inchtomil(double num ){

    return value_a*25.4;
}



public double Militoinch(double num){


    value_a = value_a/25.4;
    return Math.floor(value_a * 100) / 100;
}

public double Miltokilo(double num){

    return value_a * 1.609;

}

public double Kilotomile(double num){

    value_a = value_a/1.609;
    return Math.floor(value_a * 100) / 100;

}


public double YardtoFeet(double num) {

    return value_a*3;

}

public double feetToYards(double num) {
    value_a = value_a/3;
    return Math.floor(value_a * 100) / 100;
}



public double InchtoFeet(double num) {

return value_a/12;

}

public double FeettoInch(double num) {
    return value_a * 12;

}


public double FtoC(double num){

    value_a = (value_a - 32) * 5/9;
    return Math.floor(value_a * 100) / 100;


   }

public double CtoF(double num) {
    return (value_a * 9/5) + 32;
}


public double PoundtoO(double num)
 {
    return value_a * 16;    
 }
 

 public double OtoPound(double num)
 {
    value_a = value_a / 16;
    return Math.floor(value_a * 100) / 100;
 }


public double GallontoLitre(double num)
 {
    return value_a * 3.785;    
 }
 

 public double LitretoGallon(double num)
 {
    value_a = value_a / 3.785;
    return Math.floor(value_a * 100) / 100;
 }


 public double poundtoKg(double num)
 {
    value_a = value_a / 2.205;
    return Math.floor(value_a * 100) / 100;
 }
 

 public double KgtoPound(double num)
 {
    return value_a * 2.205;    
 }


}