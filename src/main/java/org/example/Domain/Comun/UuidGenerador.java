package org.example.Domain.Comun;

import java.util.UUID;

/*
Clase que implementa la interfaz IdGenerador y me genera Ids aleatorios
 */
public class UuidGenerador implements IdGenerador{
    @Override
    public String newId() {
        return UUID.randomUUID().toString();
    }
}
