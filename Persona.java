/**
 * Esta clase representa las entidades que pueden adquirir un boleto.
 * Permite gestionar los datos de las personas o clientes que adquieran boletos de museo. 
 * 
 * @author AA5 / (javadoc por Carlo Pacheco C.)
 * @version 1.0
 */

public class Persona { 
    
    /**
     * Nombre de la persona.
     */
    private String nombre; 
    /**
     *Identificador de la persona.
     */
    private String identificacion;
    /**
     * Boleto asignado a la persona de la clase {@link BoletoMuseo}.
     */
    private BoletoMuseo miBoleto; 
    
    
    /**
     * Metodo constructor #1 que permite instanciar o crear objetos de la clase Persona.
     * Establece la identificacion de la persona y recurre al #2 metodo contructor de la clase
     * para la asignacion del nombre.
     * @param nombre de la persona como cadena de caracteres y la identificacion con el mismo tipo de dato.
     */
    public Persona(String nombre, String ident) { 
        this(nombre); 
        identificacion = ident;
    }
    /**
     * Metodo constructor #2 que permite instanciar o crear objetos de la clase Persona.
     * Establece el nombre del objeto persona.
     * @param nombre de la persona como cadena de caracteres.
     */
    public Persona(String nombre) { 
        this.nombre = nombre; 
    } 
    /**
     * Metodo utilizado para establecer el numero de identificacion (utilizable para el segundo metodo
     * constructor).
     * Establece la identificacion de la persona y recurre al #2 metodo contructor de la clase.
     * @param Cadena de caracteres correspondiente a la identificacion de la persona.
     */
    public void setIdentificacion(String pIdentificacion) { 
        identificacion = pIdentificacion; 
    } 
    /**
     * Metodo utilizado para asignar un boleto de la clase BoletoMuseo a una persona
     * @param pMiBoleto de la clase BoletoMuseo.
     * @return No retorna por ser void.
     */
    public void asignarBoleto(BoletoMuseo pMiBoleto) { 
        miBoleto = pMiBoleto; 
    } 
    /**
     * Metodo utilizado para consultar el numero de boleto asignado a una persona.
     * @param No recibe.
     * @return No retorna por ser void.
     */
    public int consultarMiNumeroDeBoleto() { 
        return miBoleto.getNumeroBoleto(); 
    } 
    /**
     * Metodo para recuperar el estado de todos los atributos de la instancia establecidos por la clase
     * respecto a las instancias de personas creadas.
     * @param No recibe.
     * @return Cadena de caracteres y concatenaciones a valores de los atributos.
     */
    public String toString() { 
        String msg = "Persona\n"; 
        msg += "  Nombre: " + nombre + "\n"; 
        msg += "  Identificacion: " + identificacion + "\n"; 
        if (miBoleto != null) { 
        msg += "  Boleto asignado: #" + miBoleto.getNumeroBoleto() + "\n"; 
        } else { 
        msg += "  Boleto asignado: (ninguno)\n"; 
        } 
        return msg; 
    } 
} 