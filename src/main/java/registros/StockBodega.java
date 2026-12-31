/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registros;
import modelo.medicamentos.Medicamento;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Camila
 */

public class StockBodega {

    private List<Medicamento> catalogo;

    public StockBodega() {
        this.catalogo = new ArrayList<>();
    }

    public boolean ingresarMedicamento(Medicamento m) {

        if (m == null) {
            throw new IllegalArgumentException("El medicamento no puede ser nulo");
        }

        String codigo = m.getCodigoBarra();

        if (codigo.contains("|") || codigo.contains(":")) {
            throw new IllegalArgumentException("El código de barra contiene caracteres no permitidos");
        }

        if (buscarPorCodigo(codigo) != null) {
            throw new IllegalArgumentException("Código de barra duplicado");
        }

        catalogo.add(m);

        return true;
    }
    public Medicamento buscarPorCodigo(String codigoBarra) {

        if (codigoBarra == null || codigoBarra.trim().isEmpty()) {
            return null;
        }

        for (Medicamento m : catalogo) {
            if (m.getCodigoBarra().equalsIgnoreCase(codigoBarra.trim())) {
                return m;
            }
        }

        return null;
    }
    public List<Medicamento> generarAlertaBajoStock(int umbral) {

        if (umbral < 0) {
            throw new IllegalArgumentException("El umbral no puede ser negativo");
        }

        List<Medicamento> medicamentosBajoStock = new ArrayList<>();

        for (Medicamento m : catalogo) {
            if (m.getCantidadStock() <= umbral) {
                medicamentosBajoStock.add(m);
            }
        }

        return medicamentosBajoStock;
    }
    public List<Medicamento> obtenerCatalogo() {
        return Collections.unmodifiableList(catalogo);
    }


}
