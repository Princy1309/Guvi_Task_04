package question_2;

@SuppressWarnings("serial")
public class InvalidVoterAgeException extends Exception {
    public InvalidVoterAgeException(String message) {
        super(message);
    }
}