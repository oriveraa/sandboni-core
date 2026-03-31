package com.sandboni.core.engine.render.file.json.util;

import com.google.gson.Gson;
import com.sandboni.core.engine.render.file.FormatHelper;

public class GsonHelper implements FormatHelper {

    private Gson gson;

    public GsonHelper() {
        this.gson = new Gson();
    }

    @Override
    public <T> String marshal(T obj) {
        return gson.toJson(obj);
    }

}
