package cl.duoc.levelup.model;

import java.time.LocalDate;

public abstract class Membresia {
    private String codigo;
    private LocalDate fechaInicio;
    private int duracionMeses;
    private double valorBase;
    private String estado;
    private Socio socio;

    protected Membresia() {
    }

    public Membresia(String codigo, LocalDate fechaInicio, int duracionMeses, double valorBase, String estado) {
        setCodigo(codigo);
        setFechaInicio(fechaInicio);
        setDuracionMeses(duracionMeses);
        setValorBase(valorBase);
        setEstado(estado);
    }

    public Socio getSocio() {
        return socio;
    }

    public void setSocio(Socio socio) {
        this.socio = socio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if(codigo == null || codigo.trim().isBlank() || codigo.length()!=7 || !codigo.startsWith("M")){
            throw new IllegalArgumentException("ERROR: El código debe contener exactamente 7 caracteres y comenzar con M (ej:M123456).");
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
        if(duracionMeses<=0 || duracionMeses>12){
            throw new IllegalArgumentException("ERROR: La duración en meses debe ser un valor mayor que 0 y menor o igual a 12.");
        }
        this.duracionMeses = duracionMeses;
    }

    public double getValorBase() {
        return valorBase;
    }

    public void setValorBase(double valorBase) {
        if(valorBase<0){
            throw new IllegalArgumentException("ERROR: El valor base no puede ser negativo.");

        }
        this.valorBase = valorBase;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if(estado==null || estado.trim().isBlank() || !estado.equalsIgnoreCase("Pendiente")&&!estado.equalsIgnoreCase("Activa")&&!estado.equalsIgnoreCase("Vencida")){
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

    public abstract String getTipo();

    public String getRut() {
        if (socio == null) {
            return "-";
        }
        return String.valueOf(socio.getRut());
    }

    public String getNombre() {
        if (socio == null) {
            return "-";
        }
        return socio.getNombre();
    }

    public String getApellido() {
        if (socio == null) {
            return "-";
        }
        return socio.getApellido();
    }

    public String getTelefono() {
        if (socio == null) {
            return "-";
        }
        return String.valueOf(socio.getTelefono());
    }

    public abstract String getDias();
    public abstract String getHorario();
    public abstract String getEntrenador();
    public abstract String getClases();

    public String getCostoTotal() {
        double costo;
        if (socio != null) {
            costo = socio.calcularCostoMembresiaSocio(this);
        } else {
            costo = calcularCostoTotal(false);
        }
        return "$" + costo;
    }

    public abstract double calcularCostoMembresia();


    public double calcularCostoTotal(boolean aplicarDescuentoPorCantidad){
        double costoBaseCalculado = calcularCostoMembresia();
        if(aplicarDescuentoPorCantidad){
            return costoBaseCalculado * 0.90;
        }
        return costoBaseCalculado;

    }


}
