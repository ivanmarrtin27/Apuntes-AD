package org.iesalandalus.programacion.gestortienda.modelo.dominio;

public class ResultadoDetCompra {

    private final int numCompra;
    private final int codProducto;
    private final int unidades;
    private final int stockActualizado;

    public ResultadoDetCompra(int numCompra, int codProducto, int unidades, int stockActualizado) {
        this.numCompra = numCompra;
        this.codProducto = codProducto;
        this.unidades = unidades;
        this.stockActualizado = stockActualizado;
    }

    public int getNumCompra() {
        return numCompra;
    }

    public int getCodProducto() {
        return codProducto;
    }

    public int getUnidades() {
        return unidades;
    }

    public int getStockActualizado() {
        return stockActualizado;
    }

    @Override
    public String toString() {
        return "Detalle insertado [NUMCOMPRA=" + numCompra
                + ", CODPRODUCTO=" + codProducto
                + ", UNIDADES=" + unidades
                + "] | STOCK actualizado=" + stockActualizado;
    }
}
