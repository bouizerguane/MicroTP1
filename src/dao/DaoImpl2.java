package dao;

public class DaoImpl2 implements IDao {

    @Override
    public double getValue() {
        System.out.println("version capteur");
        return 500;
    }
}
