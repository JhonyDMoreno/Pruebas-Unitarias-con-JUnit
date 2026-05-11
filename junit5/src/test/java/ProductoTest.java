
import generation.Producto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



public class ProductoTest {

    @Test
    void PrecioConstructor(){
        Producto p = new Producto("Pera",2.5,10);
        assertEquals(2.5,p.getPrecio());
    }
    @Test
    void ProductoStockDisponible(){
        Producto p = new Producto("Pera",2.5,10);
        assertTrue(p.estaDisponible());
    }
    @Test
    void ProductoStockNoDisponible(){
        Producto p = new Producto("Pera",2.5,10);
        assertFalse(p.estaDisponible());
    }
    @Test
    void ProductoStockNoDisponible(){
        Producto p = new Producto("Pera",2.5,10);
        assertFalse(p.estaDisponible());
    }


}
