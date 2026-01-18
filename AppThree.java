package lessoneleven;

public class AppThree {

	public double whichOperations(int choised,int a, int b) {
		switch(choised) {
		case 1: sum(a,b);
		break;
		case 2: extract(a,b);
		break;
		case 3: multiply(a,b);
		break;
		case 4: division(a,b);
		break;
		default: 
			return 0.0;
		}
		return 0.0;
	}

	public double sum(int a, int b) {
		return a + b;
	}

	public double extract(int a, int b) {
		return a - b;
	}

	public double multiply(int a, int b) {
		return a * b;
	}

	public double division(int a, int b) {
		return a / b;
	}

}
