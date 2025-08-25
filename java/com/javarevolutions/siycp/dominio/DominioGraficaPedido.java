/**
 * Todos los Derechos Reservados � 2014 Java Revolutions.
 * Sistema de Inventarios y Control de Pedidos.
 * Este software contiene informaci�n propiedad exclusiva de Java Revolutions considerada Confidencial.
 * Queda totalmente prohibido su uso o divulgaci�n en forma parcial o total.
 * ----------------------------------------------------------------------------
 * Nombre de Aplicacion: Sistema de Inventarios y Control de Pedidos
 * Nombre de archivo: DominioGraficaPedido.java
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

public class DominioGraficaPedido implements Serializable {
    private Long idPedido;
    private Double totalVenta;

    /**
     * @return the idPedido
     */
    public Long getIdPedido() {
        return idPedido;
    }

    /**
     * @param idPedido the idPedido to set
     */
    public void setIdPedido(Long idPedido) {
        this.idPedido = idPedido;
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
