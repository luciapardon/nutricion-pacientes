
package nutricion.modelo;

import java.time.LocalDate;


public class Consulta {
    
    private int idConsulta;
    private int idPaciente;
    private LocalDate fecha;
    private String observaciones;
    private String planProximaConsulta;

    public Consulta(int idConsulta, int idPaciente, LocalDate fecha, String observaciones, String planProximaConsulta) {
        this.idConsulta = idConsulta;
        this.idPaciente = idPaciente;
        this.fecha = fecha;
        this.observaciones = observaciones;
        this.planProximaConsulta = planProximaConsulta;
    }

    public Consulta(int idPaciente, LocalDate fecha, String observaciones, String planProximaConsulta) {
        this(0, idPaciente, fecha, observaciones, planProximaConsulta);
    }

    public int getIdConsulta() {
        return idConsulta;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public String getPlanProximaConsulta() {
        return planProximaConsulta;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public void setPlanProximaConsulta(String planProximaConsulta) {
        this.planProximaConsulta = planProximaConsulta;
    }
    
    
    
    
    
}
