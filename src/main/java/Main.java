import interpeter.Interpreter;
import lexer.Lexer;
import parser.ErrorHandler;
import parser.Parser;
import parser.nodes.ProgramNode;
import source_reader.SourceReader;

import java.io.BufferedReader;
import java.io.FileReader;

public class Main {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: java Main <source file>");
            System.exit(1);
        }

        String filePath = args[0];
        int MAX_IDENTIFIER_LENGTH = 32;
        int MAX_STRING_LENGTH = 32;
        int MAX_FRACTION_LENGTH = 6;

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));

            SourceReader sourceReader = new SourceReader(filePath, reader);

            Lexer lexer = new Lexer(sourceReader, filePath, MAX_IDENTIFIER_LENGTH,
                    MAX_STRING_LENGTH, MAX_FRACTION_LENGTH);

            ErrorHandler errorHandler = new ErrorHandler();
            Parser parser = new Parser(filePath, lexer, errorHandler);

            ProgramNode program = parser.parse();

            Interpreter interpreter = new Interpreter();

            interpreter.interpret(program, args[0]);

        }
        catch (Exception e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
