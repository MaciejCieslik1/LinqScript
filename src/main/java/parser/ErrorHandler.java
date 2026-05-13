package parser;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import parser.exceptions.ParserError;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode
public class ErrorHandler {
    private final List<ParserError> errors;
    private boolean shouldAddError;

    public ErrorHandler() {
        this.errors = new ArrayList<>();
        this.shouldAddError = true;
    }

    public void addError(ParserError error) {
        if (shouldAddError) {
            this.errors.add(error);
            shouldAddError = false;
        }
    }

    public String toString() {
        StringBuilder listRepresentation =
            new StringBuilder("#######################################################\n" +
                "Found " + errors.size() + " error(s):\nErrors:\n");
        for (ParserError error : errors) {
            listRepresentation.append(error.toString()).append("\n");
        }
        listRepresentation.append("#######################################################\n");
        return listRepresentation.toString();
    }
}
