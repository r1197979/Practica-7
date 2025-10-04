import java.util.Random;

public class SensorAceleracion extends Sensor{
    
double valorEjeX;
double valorEjeY;
double valorEjeZ;

    public SensorAceleracion(String modelo,String fabricante,double consumoEnergia,boolean encendido,String unidadMedida,boolean estaCalibrado){
        super(modelo,fabricante,consumoEnergia,encendido,unidadMedida,estaCalibrado);

    }


    public double leerValor(){
        System.out.println("Leyendo posiciones para los tres ejes...");

        Random random= new Random();
        valorEjeX= random.nextDouble()* (10-(-10)) +(-10);
        valorEjeY= random.nextDouble()* (10-(-10)) +(-10);
        valorEjeZ= random.nextDouble()* (10-(-10)) +(-10);

        System.out.println("Posición X: "+valorEjeX);
        System.out.println("Posición Y: "+valorEjeY);
        System.out.println("Posición Z: "+valorEjeZ);


        double magnitud= Math.sqrt(Math.pow(valorEjeX,2)+Math.pow(valorEjeY,2)+Math.pow(valorEjeZ,2));
        System.out.println("La magnitud es: "+ magnitud+" "+getUnidadMedida());
        return magnitud;
    }
}
