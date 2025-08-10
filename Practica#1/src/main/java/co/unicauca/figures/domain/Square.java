package co.unicauca.figures.domain;

/**
 * @author javiersolanop777
 */
public class Square extends Figure{
    
    public Square(double prmX1)
    {
        super.setFigure(prmX1, 0);
    }

    @Override
    public double calculateArea() {
        return getX1() * getX1();
    }

    @Override
    public double calculatePerimeter() {
        return getX1() * 4;
    }
}
