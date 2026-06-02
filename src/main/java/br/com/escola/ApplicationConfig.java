package br.com.escola;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

@ApplicationPath("/api")
public class ApplicationConfig extends Application {
    // Vazio de propósito: o scan automático cuida do resto.
}
