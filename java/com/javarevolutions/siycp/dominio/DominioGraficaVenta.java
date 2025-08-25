/**
 * Todos los Derechos Reservados � 2014 Java Revolutions.
 * Sistema de Inventarios y Control de Pedidos.
 * Este software contiene informaci�n propiedad exclusiva de Java Revolutions considerada Confidencial.
 * Queda totalmente prohibido su uso o divulgaci�n en forma parcial o total.
 * ----------------------------------------------------------------------------
 * Nombre de Aplicacion: Sistema de Inventarios y Control de Pedidos
 * Nombre de archivo: DominioGraficaVenta.java
 * Fecha de creacion : Febrero, 2014
 * @author : Sergio Alberto Cortés Rios
 * @version 1.0
 *
 * Bit�cora de modificaciones:
 * CR/Defecto 		Fecha 			Autor 			Descripci�n del cambio
 * ----------------------------------------------------------------------------
**/
package com.javarevolutions.siycp.dominio;

import java.io.Serializable;

public class DominioGraficaVenta implements Serializable {
    private Long idVenta;
    private Double totalVenta;

    /**
     * @return the idVenta
     */
    public Long getIdVenta() {
        return idVenta;
    }

    /**
     * @param idVenta the idVenta to set
     */
    public void setIdVenta(Long idVenta) {
        this.idVenta = idVenta;
    }

    /**
     * @return the totalVenta
     */
    public Double getTotalVenta() {
        return totalVenta;
    }

    /**
     * @param totalVenta the totalVenta to set
     */
    public void setTotalVenta(Double totalVenta) {
        this.totalVenta = totalVenta;
    }
}
