package org.sofia.dao;

import org.sofia.motores.MotorSQL;

import java.util.Map;


public abstract class AbstractDAO<T> implements DAO<T> {
    protected MotorSQL motorSQL;

    public AbstractDAO(MotorSQL motorSQL) {
        this.motorSQL = motorSQL;
    }

    protected void printError(Exception e){
        System.out.println("[ERROR] " + e.getMessage());
    }



}
