
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Esta clase representa los boletos que un museo puede llegar a vender.
 * Permite gestionar los precios, fechas de emision, cantidad de boletos y 
 * recuperar dicha informacion. 
 * 
 * @author AA5 / (javadoc por Carlo Pacheco C.
 * @version 1.0.
 * 
 */
public class BoletoMuseo{
    
    /**
     * Precio asignado al boleto.
     */
    private double precio; 
    
    /**
     * Número o identificador único del boleto.
     */
    private int numeroBoleto; 
    
    /**
     * Fecha de emisión del boleto en formato yyyy-MM-dd.
     */
    private String fechaEmision; 
    
    /**
     * Contador estático utilizado para llevar el control de la cantidad
     * de boletos emitidos por la clase.
     */
    private static int contador = 0; 
    
    /**
     * Metodo constructor de la clase
     * @param Precio de tipo double que se asignara al boleto de museo a instanciar.
     */
    public BoletoMuseo(double precio) { 
        this.precio = precio; 
        contador++; 
        this.numeroBoleto = contador; 
        this.fechaEmision = establecerFechaEmisionBoleto(); 
    } 
    /**
     * Metodo para asignar la fecha de emision del boleto, llamado por constructor de clase.
     * @param No recibe.
     * @return Cadena de caracteres correspondiente a la fecha actual del equipo 
     * en formato año, mes y dia.
     */
    private String establecerFechaEmisionBoleto() { 
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd"); 
        return LocalDate.now().format(f); 
    }
    /**
     * Metodo para recuperar el estado del atributo contador responsable de determinar cuantos
     * boletos han sido emitidos.
     * @param No recibe.
     * @return Numero entero de tipo int.
     */
    public static int getContador() { 
        return contador; 
    } 
    /**
     * Metodo para recuperar el estado del atributo numeroBoleto responsable de identificar de forma
     * independiente cada boleto emitido por la clase.
     * @param No recibe.
     * @return Numero entero de tipo int.
     */
    public int getNumeroBoleto() { 
        return numeroBoleto;  
    } 
    /**
     * Metodo para recuperar el estado del atributo precio correspondiente al valor monetario 
     * de un boleto emitido respectivamente.
     * @param No recibe.
     * @return Numero con decimal de tipo double.
     */
    public double getPrecio() { 
        return precio;  
    } 
    /**
     * Metodo para recuperar el estado de todos los atributos de la instancia establecidos por la clase
     * respecto a los objetos boleto creados.
     * @param No recibe.
     * @return Cadena de caracteres y concatenaciones a valores de los atributos.
     */
    public String toString() { 
        String msg = "BoletoMuseo\n"; 
        msg += "  Numero: " + numeroBoleto + "\n"; 
        msg += "  Precio: " + precio + "\n"; 
        msg += "  Fecha Emision: " + fechaEmision; 
        return msg; 
    }
    
}