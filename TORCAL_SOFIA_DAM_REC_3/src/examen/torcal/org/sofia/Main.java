package org.sofia;

import org.sofia.beans.Incidente;
import org.sofia.dao.IncidenteDAOImpl;
import org.sofia.motores.MotorFactory;

import org.sofia.beans.Soc;

public class Main {
    IncidenteDAOImpl incidenteDAO = new IncidenteDAOImpl(
            MotorFactory.create(MotorFactory.POSTGRE)
    );


    // TEST 1: ADD MUESTRA
    Incidente incidente = new Incidente();
        incidente.setCodigoIncidente(2);
        incidente.setTipoIncidente("Virus T");
        incidente.setFechaDeteccion("1990-04-24");

    Soc socio = new Soc();
        socio.setId(4);

        incidente.setSoc(socio);

    }