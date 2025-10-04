import java.util.Random;

public class SensorPresion extends Sensor{

    double valorActual;

    public SensorPresion(String modelo,String fabricante,double consumoEnergia,boolean encendido,String unidadMedida,boolean estaCalibrado){
        super(modelo,fabricante,consumoEnergia,encendido,unidadMedida,estaCalibrado);

    }
    
    public double leerValor(){
        System.out.println("Leyendo presión atmosférica...");

        Random random= new Random();
        valorActual= random.nextDouble()*(1100-900)+900;

        System.out.println("Presión atmosférica: "+valorActual+" "+getUnidadMedida());

        return valorActual;
    }
}