package org.sofia.dao;

import org.sofia.beans.Incidente;
import org.sofia.beans.InformeIncidente;
import org.sofia.beans.Soc;
import org.sofia.motores.MotorSQL;

import java.sql.ResultSet;
import java.util.ArrayList;
public class InformeIncidenteDAOImpl extends AbstractDAO<InformeIncidente>{
    private static final String SQL_FIND_ALL = "SELECT * FROM INFORMES_INCIDENTES ORDER BY ID";

    private static final String SQL_FIND = "SELECT * FROM INFORMES_INCIDENTES WHERE ID = ?";


    private static final String SQL_INSERT =
            "INSERT INTO INFORMES_INCIDENTES (MALWARE_DETECTADA, NIVEL_SEVERIDAD, CONCLUSION, INCIDENTE_ID, AUTOR_EXAMEN) " +
                    "VALUES (?, ?, ?, ?,'SOFIA_TORCAL_DAM2')";

    private static final String SQL_DELETE = "DELETE FROM INFORMES_INCIDENTES  WHERE ID = ?";

    public InformeIncidenteDAOImpl(MotorSQL motorSQL) {
        super(motorSQL);
    }

    @Override
    public void add(InformeIncidente informeIncidente) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_INSERT);
            motorSQL.getPs().setBoolean(1, informeIncidente.isMalwareDetectado());
            motorSQL.getPs().setInt(2, informeIncidente.getNivelSeveridad());
            motorSQL.getPs().setString(3, informeIncidente.getConclusion());
            motorSQL.getPs().setInt(4, informeIncidente.getIncidente().getId());

            int rows = motorSQL.executeUpdate();
            System.out.println("INFORMES INSERTADOS: " + rows);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }


    @Override
    public void update(int id, InformeIncidente object) {

    }

    @Override
    public void delete(int id) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_DELETE);
            motorSQL.getPs().setInt(1, id);

            int rows = motorSQL.executeUpdate();
            System.out.println("INFORMES DE MUESTRAS BORRADOS: " + rows);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }

    @Override
    public InformeIncidente find(int id) {
        InformeIncidente informeIncidente = null;
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND);
            motorSQL.getPs().setInt(1, id);

            ResultSet rs = motorSQL.executeQuery();
            if (rs.next()) {
                informeIncidente = mapInformeIncidente(rs);
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return informeIncidente;
    }

    @Override
    public ArrayList<InformeIncidente> findAll() {
        ArrayList<InformeIncidente> InformeIncidenteArrayList = new ArrayList<>();
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND_ALL);

            ResultSet rs = motorSQL.executeQuery();
            while (rs.next()) {
                InformeIncidenteArrayList.add(mapInformeIncidente(rs));
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return InformeIncidenteArrayList;
    }

    //MAPPING
    private InformeIncidente mapInformeIncidente(ResultSet rs) throws Exception {
        InformeIncidente i = new InformeIncidente();
        i.setId(rs.getInt("ID"));
        i.setMalwareDetectado(rs.getBoolean("MALWARE_DETECTADO"));
        i.setNivelSeveridad(rs.getInt("SEVERIDAD"));
        i.setConclusion(rs.getString("CONCLUSIONES"));

        return i;
    }
}


