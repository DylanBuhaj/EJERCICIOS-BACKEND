package AutomatizacionDePedidos;

public class Cliente {
    protected String nombre;
    protected String zonaDeEnvio;
    protected int costo;
    protected boolean estaSeñado;
    public Cliente(String nombre, String zonaDeEnvio, int costo, boolean estaSeñado) throws datoDebeSerPositivoException, datoNoIngreaso{
        this.setCosto(costo);
        this.setNombre(nombre);
        this.setZonaDeEnvio(zonaDeEnvio);
        this.estaSeñado = estaSeñado;
    }
    public void setCosto(int costo) throws datoDebeSerPositivoException{
        if(costo <= 0){
            throw new datoDebeSerPositivoException("dato debe ser positivo");
            
        }
        this.costo = costo;
    }
    public void setNombre(String nombre) throws datoNoIngreaso{
        if(nombre == null || nombre.isEmpty()){
            throw new datoNoIngreaso("debes ingresar un dato");
        }
        this.nombre = nombre;
    }
    public void setZonaDeEnvio(String zonaDeEnvio) throws datoNoIngreaso{
        if(zonaDeEnvio == null || zonaDeEnvio.isEmpty()){
            throw new datoNoIngreaso("debes ingresar un dato");
        }
        this.zonaDeEnvio = zonaDeEnvio;
    }
    public String getNombre(){
        return nombre;
    }
    public int getCosto(){
        return costo;
    }
    public String getZonaDeEnvio(){
        return zonaDeEnvio;
    }
    public boolean getEstaSeñado(){
        return estaSeñado;
    }

}
