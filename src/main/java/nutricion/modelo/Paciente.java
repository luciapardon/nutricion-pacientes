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
        validarTexto(nombre, "El nombre");
        validarTexto(apellido, "El apellido");
        validarHorasDeSuenio(horasDeSueno, "Las horas de sueño");
        validarPositivo(alturaMetros, "La altura");
        validarFechaDeNacimiento(fechaDeNacimiento);
        this.idPaciente = idPaciente;
        this.nombre = normalizarTexto(nombre);
        this.apellido = normalizarTexto(apellido);
        this.fechaDeNacimiento = fechaDeNacimiento;
        this.antecedentesPersonales = normalizarTexto(antecedentesPersonales);
        this.antecedentesFamiliares = normalizarTexto(antecedentesFamiliares);
        this.medicacionHabitual = normalizarTexto(medicacionHabitual);
        this.trabajo = normalizarTexto(trabajo);
        this.habitosToxicos = normalizarTexto(habitosToxicos);
        this.actividadFisica = normalizarTexto(actividadFisica);
        this.horasDeSueno = horasDeSueno;
        this.alturaMetros = alturaMetros;
    }

    public Paciente(String nombre, String apellido, LocalDate fechaDeNacimiento, String antecedentesPersonales, String antecedentesFamiliares, String medicacionHabitual, String trabajo, String habitosToxicos, String actividadFisica, double horasDeSueno, double alturaMetros) {
        this(0, nombre, apellido, fechaDeNacimiento, antecedentesPersonales, antecedentesFamiliares, medicacionHabitual, trabajo, habitosToxicos, actividadFisica, horasDeSueno, alturaMetros);

    }

    private static void validarTexto(String texto, String etiqueta) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException(etiqueta + " no puede estar vacío");
        }
    }

    private static void validarPositivo(double valor, String etiqueta) {
        if (Double.isNaN(valor) || Double.isInfinite(valor) || valor <= 0) {
            throw new IllegalArgumentException(etiqueta + ": el valor debe ser un número mayor a cero");
        }
    }

    private static void validarHorasDeSuenio(double horasDeSueno, String etiqueta) {
        validarPositivo(horasDeSueno, etiqueta);
        if (horasDeSueno > 15) {
            throw new IllegalArgumentException(etiqueta + ": no puede superar las 15 horas");
        }
    }

    private static void validarFechaDeNacimiento(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de nacimiento no puede estar vacía");
        }
        if (fecha.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser posterior a hoy");
        }
    }

    private static String normalizarTexto(String texto) {
        return texto == null ? "" : texto.trim();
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
        validarTexto(nombre, "El nombre");
        this.nombre = normalizarTexto(nombre);
    }

    public void setApellido(String apellido) {
        validarTexto(apellido, "El apellido");
        this.apellido = normalizarTexto(apellido);
    }

    public void setFechaDeNacimiento(LocalDate fechaDeNacimiento) {
        validarFechaDeNacimiento(fechaDeNacimiento);
        this.fechaDeNacimiento = fechaDeNacimiento;
    }

    public void setAntecedentesPersonales(String antecedentesPersonales) {
        this.antecedentesPersonales = normalizarTexto(antecedentesPersonales);
    }

    public void setAntecedentesFamiliares(String antecedentesFamiliares) {
        this.antecedentesFamiliares = normalizarTexto(antecedentesFamiliares);
    }

    public void setMedicacionHabitual(String medicacionHabitual) {
        this.medicacionHabitual = normalizarTexto(medicacionHabitual);
    }

    public void setTrabajo(String trabajo) {
        this.trabajo = normalizarTexto(trabajo);
    }

    public void setHabitosToxicos(String habitosToxicos) {
        this.habitosToxicos = normalizarTexto(habitosToxicos);
    }

    public void setActividadFisica(String actividadFisica) {
        this.actividadFisica = normalizarTexto(actividadFisica);
    }

    public void setHorasDeSueno(double horasDeSueno) {
        validarHorasDeSuenio(horasDeSueno, "Las horas de sueño");
        this.horasDeSueno = horasDeSueno;
    }

    public void setAlturaMetros(double alturaMetros) {
        validarPositivo(alturaMetros, "La altura");
        this.alturaMetros = alturaMetros;
    }

    public int calcularEdad() {

        LocalDate hoy = LocalDate.now();

        int edad = Period.between(fechaDeNacimiento, hoy).getYears();

        return edad;
    }

}
