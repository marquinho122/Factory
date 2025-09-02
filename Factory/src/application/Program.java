package application;

import entites.Car;
import entites.ContratosFactory;
import entites.Customer;
import entites.Factory;
import entites.SemContratosFactory;

public class Program {

	public static void main(String[] args) {
		
		Customer cliente = new Customer("A", false);
        Factory factory = getFactory(cliente);
        Car car = factory.create(cliente.getGradeRequest());
        car.startEngine();
    }

    private static Factory getFactory(Customer cliente) {
        if (cliente.hasCompanyContract()) {
            return new ContratosFactory();
        } else {
            return new SemContratosFactory();
        }
	}

}
