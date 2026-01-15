package com.crud.taskManager.service.context;

import com.crud.taskManager.interfaces.IAdapter;
import com.crud.taskManager.service.ErpServices;
import com.crud.taskManager.service.TacticaService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class Context {
    public Map<String, IAdapter> adapters;

    public Context() {
        adapters = new HashMap<>();
        adapters.put("tactica", new TacticaService());
        adapters.put("erp", new ErpServices());
    }

    public IAdapter getAdapter(String tipo) {
        return adapters.get(tipo);
    }

}
