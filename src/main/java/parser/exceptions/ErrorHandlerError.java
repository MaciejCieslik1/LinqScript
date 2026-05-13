package parser.exceptions;

import parser.ErrorHandler;

import java.util.List;

public class ErrorHandlerError extends Exception {
    private final String filename;
    private final ErrorHandler errorHandler;

    public ErrorHandlerError(String filename, ErrorHandler errorHandler) {
        this.filename = filename;
        this.errorHandler = errorHandler;
    }

    @Override
    public String getMessage() {
        List<ParserError> errors = errorHandler.getErrors();
        StringBuilder errorsMessage = new StringBuilder("\n#######################################################\n");
        String communicate = "Found " + errors.size() + " errors in file: " + filename + ", while parsing:\n";
        errorsMessage.append(communicate);

        for (ParserError error: errors) {
            errorsMessage.append(error.toString()).append("\n");
        }
        errorsMessage.append("#######################################################\n");

        return errorsMessage.toString();
    }
}
