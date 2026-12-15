package org.example.examendesarrollodeinterfaces.classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableMap;

/**
 * Contenedor singleton en memoria para compartir datos observables entre vistas y controladores.
 */
public class AppContext {

    /**
     * Instancia única del contexto de la aplicación.
     */
    private static final AppContext INSTANCE = new AppContext();

    /**
     * Mapa observable de datos compartidos identificados por clave.
     */
    private final ObservableMap<String, Object> datos = FXCollections.observableHashMap();

    /**
     * Constructor privado para restringir la instanciación externa.
     */
    private AppContext() {}

    /**
     * Obtiene la instancia única de {@code AppContext}.
     *
     * @return la instancia compartida de {@code AppContext}
     */
    public static AppContext getInstance() {
        return INSTANCE;
    }

    /**
     * Devuelve el mapa observable completo de datos almacenados.
     *
     * @return el mapa observable de datos
     */
    public ObservableMap<String, Object> getDatos() {
        return datos;
    }

    /**
     * Obtiene el valor asociado a la clave indicada.
     *
     * @param key clave del dato en el contexto
     * @return el objeto asociado a la clave, o {@code null} si no existe
     */
    public Object get(String key) {
        return datos.get(key);
    }

    /**
     * Almacena o reemplaza un valor asociado a la clave indicada.
     *
     * @param key clave del dato en el contexto
     * @param value valor a guardar
     */
    public void put(String key, Object value) {
        datos.put(key, value);
    }
}