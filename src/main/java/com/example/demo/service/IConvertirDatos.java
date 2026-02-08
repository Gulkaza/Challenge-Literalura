package com.example.demo.service;

public interface IConvertirDatos {
    // Este método recibe un JSON (String) y lo convierte a la clase que le pidamos
    <T> T obtenerDatos(String json, Class<T> clase);
}