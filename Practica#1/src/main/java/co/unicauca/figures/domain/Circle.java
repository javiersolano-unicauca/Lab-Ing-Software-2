package co.unicauca.figures.domain;

/**
 * @author javiersolanop777
 */
public class Circle extends Figure{
    
    private float radius;

    /**
     * @param prmRadius Recibe el valor del radio
     */
    public Circle(float prmRadius)
    {
        super.setFigure(0, 0);
        radius = prmRadius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * Math.pow(radius, 2);
    }

    @Override
    public double calculatePerimeter() {
        
        return 2 * Math.PI * radius;
    } 
}
