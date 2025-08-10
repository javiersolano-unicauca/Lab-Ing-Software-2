package co.unicauca.figures.domain;

/**
 * Clase para triangulos rectangulos
 * 
 * @author javiersolanop777
 */
public class Triangle extends Figure {
    
    /**
     * @param prmX1 Recibe el valor de la base
     * @param prmY1 Recibe el valor de la altura
     */
    public Triangle(double prmX1, double prmY1)
    {
        super.setFigure(prmX1, prmY1);
    }

    @Override
    public double calculateArea() {
        return getX1() * getY1() / 2;
    }

    @Override
    public double calculatePerimeter() {
        
        double varX1 = getX1(), varY1 = getY1();
        
        return Math.sqrt(Math.pow(varX1, 2) + Math.pow(varY1, 2))
               + varX1 + varY1;
    }   
}
