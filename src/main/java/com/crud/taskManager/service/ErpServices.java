package com.crud.taskManager.service;

import com.crud.taskManager.interfaces.IAdapter;
import org.springframework.stereotype.Service;

@Service
public class ErpServices implements IAdapter {

    @Override
    public void productos() {
        System.out.println("Producto Servicio ERP");

    }

    @Override
    public  void getAllProductos() {
    }


}
