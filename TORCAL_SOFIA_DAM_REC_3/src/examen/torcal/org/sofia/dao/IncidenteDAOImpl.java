package org.sofia.dao;

import org.sofia.beans.Incidente;
import org.sofia.beans.Soc;
import org.sofia.motores.MotorSQL;

import java.sql.ResultSet;
import java.util.ArrayList;

public class IncidenteDAOImpl extends AbstractDAO<Incidente>{
    private static final String SQL_FIND_ALL = "SELECT * FROM INCIDENTES";
    private static final String SQL_FIND = "SELECT * FROM INCIDENTES WHERE ID = ?";
    private static final String SQL_FIND_BY_LAB = "SELECT * FROM INCIDENTES WHERE SOC_ID = ?";
    private static final String SQL_FIND_BY_DET = "SELECT * FROM INCIDENTES WHERE INFORMES_INCIDENTES = ?";
    private static final String SQL_INSERT = "INSERT INTO INCIDENTES (CODIGO_INCIDENTE, TIPO_INCIDENTE, FECHA_DETECCION, ESTADO, SOC_ID, AUTOR_EXAMEN) VALUES (?, ?, ?, ?, ?, 'dam2_torcal_sofia')";
    private static final String SQL_DELETE = "DELETE FROM INCIDENTES WHERE ID = ?";
    private static final String SQL_CRITICO = "SELECT I.ID, I.CODIGO, I.TIPO_INCIDENTE, I.FECHA_DETECCION, " +
            "S.ID AS SO_ID, S.NOMBRE AS SO_NOMBRE, S.PAIS, " +
            "D.ID AS DET_ID, D.CODIGO, D.MALWARE_DETECTADA, D.NIVEL_SEVERIDAD " +
            "FROM INCIDENTES I " +
            "INNER JOIN SOC A ON I.SOC_ID = S.ID " +
            "INNER JOIN INFORMES_INCIDENTES D ON I.ID = D.SOC_ID " + "WHERE MALWARE_DETECTADA = TRUE AND NIVEL_SEVERIDAD > 90 AND " + "S.PAIS = 'ESPAÑA'" ;

    private static final String SQL_UPDATE =
            "UPDATE INCIDENTE " +
                    "SET " +
                    "CODIGO_INCIDENTE = ?, " +
                    "TIPO_INCIDENTE = ?, " +
                    "FECHA_DETECCION = ?, " +
                    "SOC_ID = ?, " +
                    "ESTADO = ? " +
                    "AUTOR_EXAMEN = 'dam2_torcal_sofia'" +
                    "WHERE id = ?";

    public IncidenteDAOImpl(MotorSQL motorSQL) {
        super(motorSQL);
    }

    @Override
    public void add(Incidente i) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_INSERT);
            motorSQL.getPs().setInt(1,i.getCodigoIncidente());
            motorSQL.getPs().setString(2, i.getTipoIncidente());;
            motorSQL.getPs().setString(3, i.getFechaDeteccion());
            motorSQL.getPs().setString(4, i.getEstado());
            motorSQL.getPs().setInt(5, i.getSoc().getId());
            int rows = motorSQL.executeUpdate();
            System.out.println("INCIDENTE INSERTADO: " + rows);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }

    @Override
    public void update(int id, Incidente i) {
        try{

            motorSQL.connect();

            motorSQL.prepare(SQL_UPDATE);

            motorSQL.getPs().setInt(1,i.getCodigoIncidente());
            motorSQL.getPs().setString(2, i.getTipoIncidente());;
            motorSQL.getPs().setString(3, i.getFechaDeteccion());
            motorSQL.getPs().setString(4, i.getEstado());
            motorSQL.getPs().setInt(5, i.getSoc().getId());
            int rows =
                    motorSQL.executeUpdate();

            System.out.println(
                    "ACTUALIZADOS: " +
                            rows);

        }catch (Exception e){

            printError(e);

        }finally {

            motorSQL.close();
        }
    }


    @Override
    public void delete(int id) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_DELETE);
            motorSQL.getPs().setInt(1, id);
            int rows = motorSQL.executeUpdate();
            System.out.println("BORRADOS: " + rows);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }

    @Override
    public Incidente find(int id) {
        Incidente i = null;
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND);
            motorSQL.getPs().setInt(1, id);
            ResultSet rs = motorSQL.executeQuery();
            if (rs.next()) {
                i = mapIncidentesBasico(rs);
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return i;
    }

    public Incidente SQL_FIND_BY_SOC(int id) {
        Incidente i= null;
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND_BY_LAB);
            motorSQL.getPs().setInt(1, id);
            ResultSet rs = motorSQL.executeQuery();
            if (rs.next()) {
                i = mapIncidentesBasico(rs);
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return i;
    }    public Incidente SQL_FIND_BY_DET(int id) {
        Incidente i = null;
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND_BY_DET);
            motorSQL.getPs().setInt(1, id);
            ResultSet rs = motorSQL.executeQuery();
            if (rs.next()) {
                i = mapIncidentesBasico(rs);
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return i;
    }

    @Override
    public ArrayList<Incidente> findAll() {
        ArrayList<Incidente> lst = new ArrayList<>();
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND_ALL);
            ResultSet rs = motorSQL.executeQuery();
            while (rs.next()) {
                lst.add(mapIncidentesBasico(rs));
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return lst;
    }

    // TRAMO 5-6: INNER JOIN MULTIPLE
    public ArrayList<Incidente> muestrasCriticas() {
        ArrayList<Incidente> lst = new ArrayList<>();
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_CRITICO);
            ResultSet rs = motorSQL.executeQuery();
            while(rs.next()){
                Incidente i = mapIncidentesBasico(rs);
                // Mapear Lab
                i.getSoc().setId(rs.getInt("SO_ID"));
                i.getSoc().setNombre(rs.getString("SO_NOMBRE"));
                i.getSoc().setPais(rs.getString("PAIS"));

                lst.add(i);
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return lst;
    }


    private Incidente mapIncidentesBasico(ResultSet rs) throws Exception {
        Incidente i = new Incidente();
        i.setId(rs.getInt("ID"));
        i.setCodigoIncidente(rs.getInt("CODIGO_INCIDENTE"));
        i.setTipoIncidente(rs.getString("TIPO_INCIDENTE"));
        i.setFechaDeteccion(rs.getString("FECHA_DETECCION"));
        return i;
    }


}
