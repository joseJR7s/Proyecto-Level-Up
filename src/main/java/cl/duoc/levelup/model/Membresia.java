package cl.duoc.levelup.model;

import java.time.LocalDate;

public class Membresia {
    private String codigo;
    private LocalDate fechaInicio;
    private int duracionMeses;
    private double valorBase;
    private String estado;

    protected Membresia() {
    }

    public Membresia(String codigo, LocalDate fechaInicio, int duracionMeses, double valorBase, String estado) {
        setCodigo(codigo);
        setFechaInicio(fechaInicio);
        setDuracionMeses(duracionMeses);
        setValorBase(valorBase);
        setEstado(estado);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if(codigo == null || codigo.isBlank() || codigo.length()!=7 ){
            throw new IllegalArgumentException("ERROR: El código debe contener exactamente 7 caracteres.");
        }
        this.codigo = codigo;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        if (fechaInicio==null || fechaInicio.isBefore(LocalDate.now())){
            throw new IllegalArgumentException("ERROR: La fecha de inicio no puede quedar vacia y no puede ser antes del día presente.");

        }
        this.fechaInicio = fechaInicio;
    }

    public int getDuracionMeses() {
        return duracionMeses;
    }

    public void setDuracionMeses(int duracionMeses) {
        if(duracionMeses<=0){
            throw new IllegalArgumentException("ERROR: La duración en meses debe ser un valor mayor que 0.");
        }
        this.duracionMeses = duracionMeses;
    }

    public double getValorBase() {
        return valorBase;
    }

    public void setValorBase(double valorBase) {
        if(valorBase<=0){
            throw new IllegalArgumentException("ERROR: El valor base no puede ser negativo y tiene que ser mayor que 0.");

        }
        this.valorBase = valorBase;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if(estado==null || estado.isBlank() || !estado.equalsIgnoreCase("Pendiente")&&!estado.equalsIgnoreCase("Activa")&&!estado.equalsIgnoreCase("Vencida")){
            throw new IllegalArgumentException("ERROR: El estado solo puede contener los valores Pendiente, Activa o Vencida.");
        }
        this.estado = estado;

    }

    @Override
    public String toString() {
        return "Membresia{" +
                "codigo='" + codigo + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", duracionMeses=" + duracionMeses +
                ", valorBase=" + valorBase +
                ", estado='" + estado + '\'' +
                '}';
    }
}
