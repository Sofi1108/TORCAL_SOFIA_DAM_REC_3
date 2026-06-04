package org.sofia.dao;

import org.sofia.beans.Incidente;
import org.sofia.beans.Soc;
import org.sofia.motores.MotorSQL;

import java.sql.ResultSet;
import java.util.ArrayList;

public class SocDAOImpl extends AbstractDAO<Soc>{
    private static final String SQL_FIND_ALL = "SELECT * FROM SOC ORDER BY ID";

    private static final String SQL_FIND = "SELECT * FROM SOC WHERE ID = ?";


    private static final String SQL_INSERT =
            "INSERT INTO SOC (NOMBRE, PAIS, NIVEL_SEGURIDAD, AUTOR_EXAMEN) " +
                    "VALUES (?, ?, ?, 'SOFIA_TORCAL_DAM2')";

    private static final String SQL_DELETE = "DELETE FROM SOC WHERE ID = ?";

    public SocDAOImpl(MotorSQL motorSQL) {
        super(motorSQL);
    }

    @Override
    public void add(Soc soc) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_INSERT);
            motorSQL.getPs().setString(1, soc.getNombre());
            motorSQL.getPs().setString(2, soc.getPais());
            motorSQL.getPs().setInt(3, soc.getnivelSeguridad());

            int rows = motorSQL.executeUpdate();
            System.out.println("SOCS INSERTADOS: " + rows);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }

    @Override
    public void update(int id, Soc object) {

    }

    @Override
    public void delete(int id) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_DELETE);
            motorSQL.getPs().setInt(1, id);

            int rows = motorSQL.executeUpdate();
            System.out.println("SOC BORRADOS: " + rows);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }

    @Override
    public Soc find(int id) {
        Soc soc = null;
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND);
            motorSQL.getPs().setInt(1, id);

            ResultSet rs = motorSQL.executeQuery();
            if (rs.next()) {
                soc = mapSocs(rs);
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return soc;
    }

    @Override
    public ArrayList<Soc> findAll() {
        ArrayList<Soc> soc = new ArrayList<>();
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND_ALL);

            ResultSet rs = motorSQL.executeQuery();
            while (rs.next()) {
                soc.add(mapSocs(rs));
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return soc;
    }

    //MAPPING
    private Soc mapSocs(ResultSet rs) throws Exception {
        Soc laboratorio = new Soc();

        laboratorio.setId(rs.getInt("ID"));
        laboratorio.setNombre(rs.getString("NOMBRE"));
        laboratorio.setPais(rs.getString("PAIS"));
        laboratorio.setNivelSeguridad(rs.getInt("NIVEL_SEGURIDAD"));

        return laboratorio;
    }
}

