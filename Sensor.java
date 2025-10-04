public abstract class Sensor extends DispositivoElectronico{
    
    private String unidadMedida;
    private boolean estaCalibrado;

    public Sensor(String modelo, String fabricante, double consumoEnergia, boolean encendido, String unidadMedida, boolean estaCalibrado){
        super(modelo, fabricante, consumoEnergia, encendido);
        this.unidadMedida= unidadMedida;
        this.estaCalibrado= estaCalibrado;

    }

    public void calibrar(){
        estaCalibrado= true;
        System.out.println("El sensor está calibrado");
    }

    public abstract double leerValor();

    public String getUnidadMedida(){ return unidadMedida;}
}
