
package nutricion.modelo;

import java.time.LocalDate;

import java.time.Period;

public class Paciente {
    
    private int idPaciente;
    private String nombre;
    private String apellido;
    private LocalDate fechaDeNacimiento;
    private String antecedentesPersonales;
    private String antecedentesFamiliares;
    private String medicacionHabitual;
    private String trabajo;
    private String habitosToxicos;
    private String actividadFisica;
    private double horasDeSueno;
    private double alturaMetros;

        public Paciente(int idPaciente, String nombre, String apellido, LocalDate fechaDeNacimiento, String antecedentesPersonales, String antecedentesFamiliares, String medicacionHabitual, String trabajo, String habitosToxicos, String actividadFisica, double horasDeSueno, double alturaMetros) {
            this.idPaciente = idPaciente;
            this.nombre = nombre;
            this.apellido = apellido;
            this.fechaDeNacimiento = fechaDeNacimiento;
            this.antecedentesPersonales = antecedentesPersonales;
            this.antecedentesFamiliares = antecedentesFamiliares;
            this.medicacionHabitual = medicacionHabitual;
            this.trabajo = trabajo;
            this.habitosToxicos = habitosToxicos;
            this.actividadFisica = actividadFisica;
            this.horasDeSueno = horasDeSueno;
            this.alturaMetros = alturaMetros;
        }

        public Paciente(String nombre, String apellido, LocalDate fechaDeNacimiento, String antecedentesPersonales, String antecedentesFamiliares, String medicacionHabitual, String trabajo, String habitosToxicos, String actividadFisica, double horasDeSueno, double alturaMetros) {
            this(0, nombre, apellido, fechaDeNacimiento, antecedentesPersonales, antecedentesFamiliares, medicacionHabitual, trabajo, habitosToxicos, actividadFisica, horasDeSueno, alturaMetros );
  
        }
            
    public int getIdPaciente() {
        return idPaciente;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public LocalDate getFechaDeNacimiento() {
        return fechaDeNacimiento;
    }

    public String getAntecedentesPersonales() {
        return antecedentesPersonales;
    }

    public String getAntecedentesFamiliares() {
        return antecedentesFamiliares;
    }

    public String getMedicacionHabitual() {
        return medicacionHabitual;
    }

    public String getTrabajo() {
        return trabajo;
    }

    public String getHabitosToxicos() {
        return habitosToxicos;
    }

    public String getActividadFisica() {
        return actividadFisica;
    }

    public double getHorasDeSueno() {
        return horasDeSueno;
    }

    public double getAlturaMetros() {
        return alturaMetros;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setFechaDeNacimiento(LocalDate fechaDeNacimiento) {
        this.fechaDeNacimiento = fechaDeNacimiento;
    }

    public void setAntecedentesPersonales(String antecedentesPersonales) {
        this.antecedentesPersonales = antecedentesPersonales;
    }

    public void setAntecedentesFamiliares(String antecedentesFamiliares) {
        this.antecedentesFamiliares = antecedentesFamiliares;
    }

    public void setMedicacionHabitual(String medicacionHabitual) {
        this.medicacionHabitual = medicacionHabitual;
    }

    public void setTrabajo(String trabajo) {
        this.trabajo = trabajo;
    }

    public void setHabitosToxicos(String habitosToxicos) {
        this.habitosToxicos = habitosToxicos;
    }

    public void setActividadFisica(String actividadFisica) {
        this.actividadFisica = actividadFisica;
    }

    public void setHorasDeSueno(double horasDeSueno) {
        this.horasDeSueno = horasDeSueno;
    }

    public void setAlturaMetros(double alturaMetros) {
        this.alturaMetros = alturaMetros;
    }


        
        
        
        public int calcularEdad(){
            
            LocalDate hoy = LocalDate.now();
            
            int edad = Period.between(fechaDeNacimiento, hoy).getYears();
                    
            return edad;
        }
        
        
        
        
        
}





