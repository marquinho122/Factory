package entites;

public class SemContratosFactory extends Factory {

	@Override
	Car retrieveCar(String requestedGrade) {

		if ("A".equals(requestedGrade)) {
            return new CarMercedes(100, "cheio", "azul");
        } else {
            return null;
        }
	}

}
