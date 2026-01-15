package com.crud.taskManager.service;

import com.crud.taskManager.interfaces.IAdapter;
import org.springframework.stereotype.Service;

@Service
public class TacticaService implements IAdapter {

    @Override
    public void productos() {
        System.out.println("Tactica servicio productos");
    }


    @Override
    public void getAllProductos() {

    }
}
