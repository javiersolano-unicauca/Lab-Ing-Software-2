import co.unicauca.figures.domain.Circle;
import co.unicauca.figures.domain.Figure;
import co.unicauca.figures.domain.Square;
import co.unicauca.figures.domain.Triangle;
import java.text.DecimalFormat;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author javiersolanop777
 */
public class FigureTest {
    
    public void testArea(Figure prmFigure, double prmExpected)
    {
        DecimalFormat objDecimalsOfExpected = new DecimalFormat();
        objDecimalsOfExpected.setMaximumFractionDigits(2);
        
        DecimalFormat objDecimalsOfActual = new DecimalFormat();
        objDecimalsOfActual.setMaximumFractionDigits(2);
        
        String objExpected = objDecimalsOfExpected.format(prmExpected);
        String objActual = objDecimalsOfActual.format(prmFigure.calculateArea());
        
        assertEquals(objExpected, objActual);
    }
    
    public void testPerimeter(Figure prmFigure, double prmExpected)
    {
        DecimalFormat objDecimalsOfExpected = new DecimalFormat();
        objDecimalsOfExpected.setMaximumFractionDigits(2);
        
        DecimalFormat objDecimalsOfActual = new DecimalFormat();
        objDecimalsOfActual.setMaximumFractionDigits(2);
        
        String objExpected = objDecimalsOfExpected.format(prmExpected);
        String objActual = objDecimalsOfActual.format(prmFigure.calculatePerimeter());
        
        assertEquals(objExpected, objActual);
    }
    
    @Test
    public void run()
    {
        Figure fig1 = new Circle((float) 1.0); //radio
        Figure fig2 = new Square((double) 2.3); //lado
        Figure fig3 = new Triangle(4.2, 4.5); //base y altura
        
        testArea(fig1, Math.PI);
        testPerimeter(fig1, 2 * Math.PI);
        
        testArea(fig2, 5.29);
        testPerimeter(fig2, 9.2);
        
        testArea(fig3, 9.45);
        testPerimeter(fig3, 14.86);
    }
}
