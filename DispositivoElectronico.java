

public class DispositivoElectronico{

    String modelo;
    String fabricante; 
    double consumoEnergia;
    boolean encendido;

    public DispositivoElectronico(String modelo, String fabricante, double consumoEnergia, boolean encendido){
        this.modelo= modelo;
        this.fabricante= fabricante;
        this.consumoEnergia= consumoEnergia;
        this.encendido= encendido;
    }

    public void encender(){
        encendido= true;
        System.out.println("Encendido");
    }

    public void apagar(){
        encendido= false;
        System.out.println("Apagado");
    }

    public String obtenerEstado(){
        String info;

        info= "Modelo: "+modelo+". "+"Fabricante: "+fabricante+". "+"Consumo de energía: "+consumoEnergia+"W. ";

        if(encendido){
            info+= "El dispositivo está encendido";
        }else{
            info+= "El dispositivo está apagado";
        }
        return info;
    }
}
