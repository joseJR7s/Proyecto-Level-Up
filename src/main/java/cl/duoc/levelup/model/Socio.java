package cl.duoc.levelup.model;

import java.util.ArrayList;

public class Socio {
    private int rut;
    private String nombre;
    private String apellido;
    private int telefono;
    private ArrayList<Membresia>membresias = new ArrayList<>();

    public Socio() {
        this.membresias = new ArrayList<>();
    }

    public Socio(int rut, String nombre, String apellido, int telefono, ArrayList<Membresia> membresias) {
        setRut(rut);
        setNombre(nombre);
        setApellido(apellido);
        setTelefono(telefono);
        this.membresias = membresias;
    }

    public int getRut() {
        return rut;
    }

    public void setRut(int rut) {
        if (rut<1000000 || rut>99999999){
            throw new IllegalArgumentException("ERROR: El rut debe contener entre 7 y 8 dígitos numéricos, sin guion. ");
        }
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("ERROR: El nombre no puede quedar nulo o vacio.");
        }
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        if(apellido == null || apellido.trim().isEmpty()){
            throw new IllegalArgumentException("ERROR: El apellido no puede quedar nulo o vacio.");
        }
        this.apellido = apellido;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        if (telefono<100000000 || telefono >999999999){
            throw new IllegalArgumentException("ERROR: El número de teléfono debe contener 9 dígitos ");
        }
        this.telefono = telefono;
    }

    public ArrayList<Membresia> getMembresias() {
        return membresias;
    }

    public void setMembresias(ArrayList<Membresia> membresias) {
        this.membresias = membresias;
    }

    @Override
    public String toString() {
        return "Socio{" +
                "rut=" + rut +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", telefono=" + telefono +
                ", membresias=" + membresias +
                '}';
    }

    public boolean cuentaConDescuentoCantidad(){
        return membresias.size()>=3;
    }

    public double calcularCostoMembresiaSocio(Membresia membresia){
        if (membresia == null || !membresias.contains(membresia)){ //Comando para asegurar que la membresia este en la lista del del socio
            throw new IllegalArgumentException("ERROR: La membresía no pertenece a este socio");//Asegurando el descuento por cantidad para que se aplique a las membresias que le pertenecen
        }
        return membresia.calcularCostoTotal(cuentaConDescuentoCantidad());
    }

    public double calcularCostoTotalMembresias(){
        boolean aplicaDescuento = cuentaConDescuentoCantidad();
        double total = 0;
        for (Membresia m: membresias){
            total += m.calcularCostoTotal(aplicaDescuento);
        }
        return total;
    }
}
