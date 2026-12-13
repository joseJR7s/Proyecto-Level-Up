package cl.duoc.levelup.model;

import java.time.LocalDate;

public class MembresiaBasica extends Membresia implements Activable{
    private int diasAsistencia;
    private String horarioAcceso;

    public MembresiaBasica() {
    }

    public MembresiaBasica(String codigo, LocalDate fechaInicio, int duracionMeses, double valorBase, String estado, int diasAsistencia, String horarioAcceso) {
        super(codigo, fechaInicio, duracionMeses, valorBase, estado);
        setDiasAsistencia(diasAsistencia);
        setHorarioAcceso(horarioAcceso);
    }

    public int getDiasAsistencia() {
        return diasAsistencia;
    }

    public void setDiasAsistencia(int diasAsistencia) {
        if(diasAsistencia<=0 || diasAsistencia>=5){
            throw new IllegalArgumentException("ERROR: Los días de asistencias semanales deben ser de 0 a 4 días.");
        }
        this.diasAsistencia = diasAsistencia;
    }

    public String getHorarioAcceso() {
        return horarioAcceso;
    }

    public void setHorarioAcceso(String horarioAcceso) {
        if(horarioAcceso== null || horarioAcceso.trim().isBlank() || !horarioAcceso.equalsIgnoreCase("Mañana") && !horarioAcceso.equalsIgnoreCase("tarde")&& !horarioAcceso.equalsIgnoreCase("noche")){
            throw new IllegalArgumentException("ERROR: El horario de acceso no puede quedar nulo y solo pueden contener los valores mañana, tarde o noche.");
        }
        this.horarioAcceso = horarioAcceso;
    }

    @Override
    public String getTipo() {
        return "BASICA";
    }

    @Override
    public String getDias() {
        return String.valueOf(diasAsistencia);
    }

    @Override
    public String getHorario() {
        return horarioAcceso;
    }

    @Override
    public String getEntrenador() {
        return "-";
    }

    @Override
    public String getClases() {
        return "-";
    }

    @Override
    public String toString() {
        return super.toString() + "MembresiaBasica{" +
                "diasAsistencia=" + diasAsistencia +
                ", horarioAcceso='" + horarioAcceso + '\'' +
                '}';
    }

    @Override
    public double calcularCostoMembresia() {
        double mensualidad = 20000;
        double recargoMesExtra = 5000;
        int mesesExtras = 0;
        if (super.getDuracionMeses()>1){
            mesesExtras = super.getDuracionMeses() -1;
        }

        return (mensualidad * super.getDuracionMeses()) + (recargoMesExtra * mesesExtras);
    }

    @Override
    public boolean activarMembresia() {
        if(getEstado().equalsIgnoreCase("Pendiente")){
            this.setEstado("Activa");
            return  true;
        }
        return false;
    }
}
