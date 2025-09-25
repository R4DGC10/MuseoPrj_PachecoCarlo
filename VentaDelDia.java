import java.time.LocalDate; 
import java.time.format.DateTimeFormatter; 
import java.util.ArrayList; 
import java.util.List; 

/**
 * Esta clase representa las ventas de boletos de un museo.
 * Permite gestionar los precios, fechas de emision, cantidad de boletos y 
 * recuperar dicha informacion. 
 * 
 * @author AA5 / (javadoc por Carlo Pacheco C.)
 * @version 1.0
 */
public class VentaDelDia { 
    
    /**
     * Fecha de la venta en formato.
     */
    private String fechaDeLaVenta; 
    
    /**
     * Lista de boletos vendidos en el día.
     */
    private List<BoletoMuseo> boletosVendidos;
    
    /**
     * Constructor que inicializa una nueva venta del día.
     * Establece  la fecha actual en formato año, mes y dia. A su vez, crea una lista vacía de boletos, utilizando la
     * declaracion anterior del atributo de arreglo.
     * @param No recibe parametros.
     */
    public VentaDelDia() { 
        fechaDeLaVenta = establecerFechaDeLaVenta(); 
        boletosVendidos = new ArrayList<>(); 
    } 
    
    /**
     * Metodo para registrar la venta de un boleto añadiéndolo a la lista de boletos vendidos.
     * @return No retorna ningun tipo de dato al ser void.
     * @param boleto el boleto del museo a registrar en la venta, no debe ser null.
     */
    public void registrarVentaBoleto(BoletoMuseo boleto) { 
        boletosVendidos.add(boleto); 
    } 
    
    /**
     * Metodo para calcular el total de ingresos por la venta de boletos del día.
     * Suma todos los precios de los boletos vendidos.
     * 
     * @return el monto total de la venta del día como valor double o decimal.
     * @param No recibe parametros.
     */
    public double calcularTotalVentaDelDia() { 
        double total = 0.0; 
            for (BoletoMuseo b : boletosVendidos) { 
            total += b.getPrecio(); 
        } 
         return total; 
    } 
    
    /**
     * Metodo utilizado para establecer la fecha de la venta utilizando la fecha actual del sistema.
     * Formatea la fecha en formato año, mes y dia.
     * 
     * @return la fecha actual del sistema.
     * @param No recibe parametros.
     */
    private String establecerFechaDeLaVenta() { 
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd"); 
        return LocalDate.now().format(f); 
    } 
    
    /**
     * Metodo para recuperar el estado de todos los atributos de la instancia establecidos por la clase
     * respecto a las ventas del dia por parte del museo.
     * @param No recibe.
     * @return Cadena de caracteres y concatenaciones a valores de los atributos.
     */
    public String toString() { 
        String msg = "VentaDelDia\n"; 
        msg += "  Fecha: " + fechaDeLaVenta + "\n"; 
        msg += "  Cantidad de boletos: " + boletosVendidos.size() + "\n"; 
        msg += "  Detalle:\n"; 
        for (BoletoMuseo b : boletosVendidos) { 
            msg += "    - Boleto #" + b.getNumeroBoleto() + " | " + b.getPrecio() + "\n"; 
        } 
        msg += "  Total: " + calcularTotalVentaDelDia(); 
        return msg; 
    } 
}