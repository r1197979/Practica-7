import java.util.Random;

public class SensorTemperatura extends Sensor{

    private double valorActual;

    public SensorTemperatura(String modelo,String fabricante,double consumoEnergia,boolean encendido,String unidadMedida,boolean estaCalibrado){
        super(modelo,fabricante,consumoEnergia,encendido,unidadMedida,estaCalibrado);

    }
    
    public double leerValor(){
        System.out.println("Leyendo temperatura...");

        Random random= new Random();
        valorActual= random.nextDouble()*(35-20) +20;

        System.out.println("Temperatura leída: "+valorActual+" "+getUnidadMedida());

        return valorActual;
    }
}