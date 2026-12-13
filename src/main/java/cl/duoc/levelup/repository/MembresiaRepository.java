package cl.duoc.levelup.repository;
import cl.duoc.levelup.model.Membresia;
import cl.duoc.levelup.model.MembresiaBasica;
import cl.duoc.levelup.model.MembresiaPremium;
import cl.duoc.levelup.model.Socio;
import cl.duoc.levelup.utils.Conexion;

import java.sql.*;
import java.util.ArrayList;

import java.sql.Connection;

public class MembresiaRepository {
    private Connection coneLocal;

    public boolean agregarMembresia(Membresia m, Socio s) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();

            // Si el código ya existe no se agrega.
            PreparedStatement psExiste = coneLocal.prepareStatement("SELECT codigo FROM membresia WHERE codigo=?");
            psExiste.setString(1, m.getCodigo());
            if (psExiste.executeQuery().next()) {
                return false;
            }
            // El socio debe existir antes por la llave foránea
            guardarSocio(s);

            String sql = "INSERT INTO membresia VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, m.getCodigo());
            ps.setInt(2, s.getRut());
            ps.setDate(3, Date.valueOf(m.getFechaInicio()));
            ps.setInt(4, m.getDuracionMeses());
            ps.setDouble(5, m.getValorBase());
            ps.setString(6, m.getEstado());
            if (m instanceof MembresiaBasica b) {
                ps.setString(7, "BASICA");
                ps.setInt(8, b.getDiasAsistencia());
                ps.setString(9, b.getHorarioAcceso());
                ps.setNull(10, Types.BOOLEAN);
                ps.setNull(11, Types.INTEGER);
            } else if (m instanceof MembresiaPremium p) {
                ps.setString(7, "PREMIUM");
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.VARCHAR);
                ps.setBoolean(10, p.isEntrenadorPersonal());
                ps.setInt(11, p.getClasesGrupales());
            }
            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return resp;
    }

    public boolean actualizarMembresia(Membresia m, Socio s) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            guardarSocio(s);

            String sql = "UPDATE membresia SET fecha_inicio=?, duracion_meses=?, valor_base=?, estado=?, tipo_plan=?, dias_asistencia=?, horario_acceso=?, entrenador_personal=?, clases_grupales=? WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setDate(1, Date.valueOf(m.getFechaInicio()));
            ps.setInt(2, m.getDuracionMeses());
            ps.setDouble(3, m.getValorBase());
            ps.setString(4, m.getEstado());
            if (m instanceof MembresiaBasica b) {
                ps.setString(5, "BASICA");
                ps.setInt(6, b.getDiasAsistencia());
                ps.setString(7, b.getHorarioAcceso());
                ps.setNull(8, Types.BOOLEAN);
                ps.setNull(9, Types.INTEGER);
            } else if (m instanceof MembresiaPremium p) {
                ps.setString(5, "PREMIUM");
                ps.setNull(6, Types.INTEGER);
                ps.setNull(7, Types.VARCHAR);
                ps.setBoolean(8, p.isEntrenadorPersonal());
                ps.setInt(9, p.getClasesGrupales());
            }
            ps.setString(10, m.getCodigo());
            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return resp;
    }

    public boolean eliminarMembresia(String codigo) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "DELETE FROM membresia WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return resp;
    }

    public ArrayList<Membresia> obtenerMembresias() throws SQLException {
        ArrayList<Membresia> membresias = new ArrayList<>();
        ArrayList<Socio> socios = new ArrayList<>();   // Para reutilizar un solo Socio por RUT
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM membresia, socio WHERE membresia.rut_socio=socio.rut ORDER BY membresia.codigo";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                try {
                    Membresia m;
                    String codigo = rs.getString(1);
                    Date fecha = rs.getDate(3);
                    int duracion = rs.getInt(4);
                    double valorBase = rs.getDouble(5);
                    String estado = rs.getString(6);
                    String tipo = rs.getString(7);
                    if ("BASICA".equals(tipo)) {
                        int dias = rs.getInt(8);
                        String horario = rs.getString(9);
                        m = new MembresiaBasica(codigo, fecha.toLocalDate(), duracion, valorBase, estado, dias, horario);
                    } else {
                        boolean entrenador = rs.getBoolean(10);
                        int clases = rs.getInt(11);
                        m = new MembresiaPremium(codigo, fecha.toLocalDate(), duracion, valorBase, estado, entrenador, clases);
                    }

                    // Si el socio ya se creó para otra fila se reutiliza
                    int rut = rs.getInt(12);
                    Socio s = null;
                    for (Socio x : socios) {
                        if (x.getRut() == rut) {
                            s = x;
                        }
                    }
                    if (s == null) {
                        String nombre = rs.getString(13);
                        String apellido = rs.getString(14);
                        int telefono = rs.getInt(15);
                        s = new Socio(rut, nombre, apellido, telefono, new ArrayList<>());
                        socios.add(s);
                    }

                    m.setSocio(s);
                    s.getMembresias().add(m);   // Asi funciona el descuento por 3 o más mebresias segun el requisito de negocio
                    membresias.add(m);
                } catch (Exception ex) {
                    System.err.println(ex.getMessage());
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return membresias;
    }

    public Membresia obtenerMembresia(String codigo) throws SQLException {
        Membresia m = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM membresia, socio WHERE membresia.rut_socio=socio.rut AND membresia.codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Date fecha = rs.getDate(3);
                int duracion = rs.getInt(4);
                double valorBase = rs.getDouble(5);
                String estado = rs.getString(6);
                String tipo = rs.getString(7);
                if ("BASICA".equals(tipo)) {
                    int dias = rs.getInt(8);
                    String horario = rs.getString(9);
                    m = new MembresiaBasica(codigo, fecha.toLocalDate(), duracion, valorBase, estado, dias, horario);
                } else {
                    boolean entrenador = rs.getBoolean(10);
                    int clases = rs.getInt(11);
                    m = new MembresiaPremium(codigo, fecha.toLocalDate(), duracion, valorBase, estado, entrenador, clases);
                }
                int rut = rs.getInt(12);
                String nombre = rs.getString(13);
                String apellido = rs.getString(14);
                int telefono = rs.getInt(15);
                Socio s = new Socio(rut, nombre, apellido, telefono, new ArrayList<>());
                m.setSocio(s);
                s.getMembresias().add(m);
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return m;
    }

    // Si el rut existe actualiza sus datos o si no  lo inserta
    private void guardarSocio(Socio s) throws SQLException {
        PreparedStatement psBuscar = coneLocal.prepareStatement("SELECT rut FROM socio WHERE rut=?");
        psBuscar.setInt(1, s.getRut());
        boolean existe = psBuscar.executeQuery().next();

        if (existe) {
            PreparedStatement ps = coneLocal.prepareStatement("UPDATE socio SET nombre=?, apellido=?, telefono=? WHERE rut=?");
            ps.setString(1, s.getNombre());
            ps.setString(2, s.getApellido());
            ps.setInt(3, s.getTelefono());
            ps.setInt(4, s.getRut());
            ps.executeUpdate();
        } else {
            PreparedStatement ps = coneLocal.prepareStatement("INSERT INTO socio VALUES (?,?,?,?)");
            ps.setInt(1, s.getRut());
            ps.setString(2, s.getNombre());
            ps.setString(3, s.getApellido());
            ps.setInt(4, s.getTelefono());
            ps.executeUpdate();
        }
    }
}

