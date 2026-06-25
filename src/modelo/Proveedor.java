/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author UCF20429
 */
public class Proveedor extends Persona {

    private String ruc;
    private String razonSocial;
    private String contacto;

    // Relación con Compra
    private ArrayList<Compra> compras;

    public Proveedor() {
        compras = new ArrayList<>();
    }

    public Proveedor(String ruc,
                     String razonSocial,
                     String contacto,
                     ArrayList<Compra> compras,
                     int idPersona,
                     String tipoDocumento,
                     String nroDocumento,
                     String nombre,
                     String apPaterno,
                     String apMaterno,
                     Date fechaNacimiento,
                     String sexo,
                     String telefono,
                     String correo,
                     String direccion,
                     boolean estado) {

        super(idPersona, tipoDocumento, nroDocumento,
                nombre, apPaterno, apMaterno,
                fechaNacimiento, sexo,
                telefono, correo,
                direccion, estado);

        this.ruc = ruc;
        this.razonSocial = razonSocial;
        this.contacto = contacto;
        this.compras = compras;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public ArrayList<Compra> getCompras() {
        return compras;
    }

    public void setCompras(ArrayList<Compra> compras) {
        this.compras = compras;
    }
}
