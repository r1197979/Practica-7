import java.util.ArrayList;

public class SistemaMonitoreo {

    public static void main(String[] args) {

        ArrayList<Sensor> listaSensores= new ArrayList<>();

        SensorTemperatura sensorT1= new SensorTemperatura("DTH01","Zas",11.3,false,"Celsius",false);
        SensorTemperatura sensorT2= new SensorTemperatura("DTH02","PLOX",9.0,false,"Celsius",false);

        SensorPresion sensorP1= new SensorPresion("APX03","HAAS",4.5,true,"hPa",false);
        SensorPresion sensorP2= new SensorPresion("APX04","GWX",4.1,false,"hPa",true);

        SensorAceleracion sensorA1= new SensorAceleracion("MLP05","Trix",25.3,false,"m/s^2",true);
        SensorAceleracion sensorA2= new SensorAceleracion("MLP06","RTB",19.8,true,"m/s^2",true);

        listaSensores.add(sensorT1);
        listaSensores.add(sensorT2);
        listaSensores.add(sensorP1);
        listaSensores.add(sensorP2);
        listaSensores.add(sensorA1);
        listaSensores.add(sensorA2);



        for(int i=0; i<listaSensores.size(); i++){

            listaSensores.get(i).encender();

            listaSensores.get(i).calibrar();

            listaSensores.get(i).leerValor();

            System.out.println();
        }
    }
}
