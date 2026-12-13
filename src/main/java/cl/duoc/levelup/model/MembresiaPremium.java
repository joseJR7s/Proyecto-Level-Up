package cl.duoc.levelup.model;

import java.time.LocalDate;

public class MembresiaPremium extends Membresia implements Activable{
    private boolean entrenadorPersonal;
    private int clasesGrupales;

    public MembresiaPremium() {
    }

    public MembresiaPremium(String codigo, LocalDate fechaInicio, int duracionMeses, double valorBase, String estado, boolean entrenadorPersonal, int clasesGrupales) {
        super(codigo, fechaInicio, duracionMeses, valorBase, estado);
        this.entrenadorPersonal = entrenadorPersonal;
        setClasesGrupales(clasesGrupales);
    }

    public boolean isEntrenadorPersonal() {
        return entrenadorPersonal;
    }

    public void setEntrenadorPersonal(boolean entrenadorPersonal) {
        this.entrenadorPersonal = entrenadorPersonal;
    }

    public int getClasesGrupales() {
        return clasesGrupales;
    }

    public void setClasesGrupales(int clasesGrupales) {
        if (clasesGrupales<0 || clasesGrupales>7){
            throw new IllegalArgumentException("ERROR: Las clases grupales deben tener una cantidad entre 0 y 7 días.");
        }
        this.clasesGrupales = clasesGrupales;
    }

    @Override
    public String getTipo() {
        return "PREMIUM";
    }

    @Override
    public String getEntrenador() {
        if (entrenadorPersonal) {
            return "Sí";
        }
        return "No";
    }

    @Override
    public String getClases() {
        return String.valueOf(clasesGrupales);
    }

    @Override
    public String getDias() {
        return "-";
    }

    @Override
    public String getHorario() {
        return "-";
    }

    @Override
    public String toString() {
        return super.toString() + "MembresiaPremium{" +
                "entrenadorPersonal=" + entrenadorPersonal +
                ", clasesGrupales=" + clasesGrupales +
                '}';
    }

    @Override
    public double calcularCostoMembresia() {
        double mensualidad = 35000;
        double recargoMesExtra = 8000;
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
