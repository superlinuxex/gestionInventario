/**
 * Todos los Derechos Reservados � 2013 Java Revolutions.
 * Sistema de Inventarios y Control de Pedidos.
 * Este software contiene informaci�n propiedad exclusiva de Java Revolutions considerada Confidencial.
 * Queda totalmente prohibido su uso o divulgaci�n en forma parcial o total.
 * ----------------------------------------------------------------------------
 * Nombre de Aplicacion: Sistema de Inventarios y Control de Pedidos
 * Nombre de archivo: BeanGeneric.java
 * Fecha de creacion : Noviembre, 2013
 * @author : Sergio Alberto Cortés Rios
 * @version 1.0
 *
 * Bit�cora de modificaciones:
 * CR/Defecto 		Fecha 			Autor 			Descripci�n del cambio
 * ----------------------------------------------------------------------------
**/

package com.javarevolutions.siycp.bean;

import com.javarevolutions.siycp.dominio.DominioGraficaVenta;
import com.javarevolutions.siycp.globals.Global;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import org.primefaces.model.chart.AxisType;
import org.primefaces.model.chart.BubbleChartModel;
import org.primefaces.model.chart.BubbleChartSeries;

public class BeanCorteCaja implements Serializable {
    private BubbleChartModel graficaCorteXDia = new BubbleChartModel();
    private boolean showGraficaXDia;
    
    public void init() {
        graficaCorteXDia = new BubbleChartModel();
    }
    
    /**
     * @return the graficaCorteXDia
     */
    public BubbleChartModel getGraficaCorteXDia() {
        return graficaCorteXDia;
    }

    /**
     * @param graficaCorteXDia the graficaCorteXDia to set
     */
    public void setGraficaCorteXDia(BubbleChartModel graficaCorteXDia) {
        this.graficaCorteXDia = graficaCorteXDia;
    }
    
    public void creaGraficaXDiaVentas(List<DominioGraficaVenta> ventas) throws IOException {
        graficaCorteXDia = new BubbleChartModel();
        graficaCorteXDia.getAxis(AxisType.X).setLabel(Global.getPropRB("com.jr.props.menu.cat.ventas"));
        graficaCorteXDia.getAxis(AxisType.Y).setLabel(Global.getPropRB("com.jr.props.corte.compras"));
        graficaCorteXDia.setTitle(Global.getPropRB("com.jr.props.menu.corte.semana"));
        graficaCorteXDia.setShadow(false);
        graficaCorteXDia.setBubbleGradients(true);
        graficaCorteXDia.setBubbleAlpha(0.8);
        BubbleChartSeries serie;
        for(DominioGraficaVenta obj: ventas) {
            serie = new BubbleChartSeries();
            serie.setLabel(Global.getPropRB("com.jr.props.menu.corte.grafica.venta")+" # "+obj.getIdVenta());
            serie.setRadius(10);
            serie.setX(obj.getIdVenta().intValue());
            serie.setY(obj.getTotalVenta().intValue());
            graficaCorteXDia.add(serie);
        }
        setShowGraficaXDia(true);
    }

    /**
     * @return the showGraficaXDia
     */
    public boolean isShowGraficaXDia() {
        return showGraficaXDia;
    }

    /**
     * @param showGraficaXDia the showGraficaXDia to set
     */
    public void setShowGraficaXDia(boolean showGraficaXDia) {
        this.showGraficaXDia = showGraficaXDia;
    }
}
