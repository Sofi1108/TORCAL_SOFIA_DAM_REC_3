package org.sofia;

import org.sofia.beans.Incidente;
import org.sofia.dao.IncidenteDAOImpl;
import org.sofia.motores.MotorFactory;

import org.sofia.beans.Soc;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
    IncidenteDAOImpl incidenteDAO = new IncidenteDAOImpl(
            MotorFactory.create(MotorFactory.POSTGRE)
    );

    // TEST 1: ADD incidente
    Incidente incidente = new Incidente();
        incidente.setCodigoIncidente(2);
        incidente.setTipoIncidente("Virus T");
        incidente.setFechaDeteccion("1990-04-24");

        Soc socio = new Soc();
        socio.setId(4);

        incidente.setSoc(socio);


        System.out.println("[TEST 1] AÑADIR Incidente");
        incidenteDAO.add(incidente);

        // TEST 2: UPDATE MUESTRA
        System.out.println("[TEST 2] UPDATE MUESTRA");

        incidente.setCodigoIncidente(123);

        incidenteDAO.update(5, incidente);
        incidente.toString();

        // TEST 3: FIND MUESTRA
        System.out.println("[TEST 3] BUSCAR MUESTRAS ID 1");
        Incidente s1 = incidenteDAO.find(1);
        if(s1 != null) System.out.println("Encontrado: " + s1.toString());

        // TEST 4: FIND ALL MUESTRA
        System.out.println("[TEST 4] LISTAR TODOS");
        ArrayList<Incidente> todos = incidenteDAO.findAll();
        for (Incidente s : todos) {
            System.out.println(s.toString());
        }
        // TEST 5: FIND MUESTRA BY SOC
        System.out.println("[TEST 5] BUSCAR MUESTRA Soc 1");
        Incidente s2 = incidenteDAO.SQL_FIND_BY_SOC(2);
        if(s2 != null) System.out.println("Encontrado: " + s2.getCodigoIncidente());
        // TEST 6: FIND MUESTRA WITH Informe
        System.out.println("[TEST 6] BUSCAR MUESTRA inc 1");
        Incidente s3 = incidenteDAO.SQL_FIND_BY_DET(6);
        if(s3 != null) System.out.println("Encontrado: " + s3.getCodigoIncidente());

    }
}