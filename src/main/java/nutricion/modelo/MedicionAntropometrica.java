
package nutricion.modelo;


public class MedicionAntropometrica {
    
    private int idMedicion;
    private int idConsulta;
    private double peso;
    private Double circunferenciaCintura;

    public MedicionAntropometrica(int idMedicion, int idConsulta, double peso, Double circunferenciaCintura) {
        this.idMedicion = idMedicion;
        this.idConsulta = idConsulta;
        this.peso = peso;
        this.circunferenciaCintura = circunferenciaCintura;
    }

    public MedicionAntropometrica(int idConsulta, double peso, Double circunferenciaCintura) {
        this(0, idConsulta, peso, circunferenciaCintura);
    }

    public int getIdMedicion() {
        return idMedicion;
    }

    public int getIdConsulta() {
        return idConsulta;
    }

    public double getPeso() {
        return peso;
    }

    public Double getCircunferenciaCintura() {
        return circunferenciaCintura;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setCircunferenciaCintura(Double circunferenciaCintura) {
        this.circunferenciaCintura = circunferenciaCintura;
    }
    
    
    
    public double calcularIMC(double alturaMetros){
        
        double resultado = peso / Math.pow(alturaMetros, 2);
        
        return resultado;
    } 
    
}

