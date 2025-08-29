package agency.twoPdigital.vod.excpetions;

public class UpdateShowException extends MyException {
    public UpdateShowException() {
        super("Error Updating Show");
    }

    public UpdateShowException(Object data) {
        super(data, "Error Updating Show");
    }
}

