package seu.lab11.Api;

import lombok.Data;

public class ApiExcpection extends RuntimeException {

    public ApiExcpection(String message) {
        super(message);
    }
}
