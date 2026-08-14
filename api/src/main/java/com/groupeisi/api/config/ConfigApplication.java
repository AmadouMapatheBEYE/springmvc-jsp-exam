package com.groupeisi.api.config;

import com.groupeisi.api.controller.StudentController;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;
import java.util.HashSet;
import java.util.Set;

@ApplicationPath("/rest")
public class ConfigApplication extends Application {

    Set<Object> singletons = new HashSet<>();

    public ConfigApplication() {
        this.singletons.add(new StudentController());
    }

    @Override
    public Set<Object> getSingletons() {
        return super.getSingletons();
    }
}