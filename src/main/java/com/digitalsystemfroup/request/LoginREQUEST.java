package com.digitalsystemfroup.request;


import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class LoginREQUEST {

    @NotNull
    @Size(max = 100)
    private String usuario;

    @NotNull
    @Size(max = 100)
    private String clave;

    
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(final String usuario) {
        this.usuario = usuario;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(final String clave) {
        this.clave = clave;
    }

   
}