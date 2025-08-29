package agency.twoPdigital.vod.excpetions;

public class CreateShowException extends MyException {
    public CreateShowException() {
        super("Error Create Show");
    }

    public CreateShowException(Object data) {
        super(data, "Error Create Show");
    }
}

