import lexer.Lexer;
import lexer.exceptions.LexicalError;
import parser.ErrorHandler;
import parser.Parser;
import parser.exceptions.ErrorHandlerError;
import parser.exceptions.ParserError;
import parser.nodes.ProgramNode;
import source_reader.SourceReader;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;
import java.io.StringReader;

public class Main {
    public static void main(String[] args) {
        Main app = new Main();

        String program = "func List<int> main() {List<int> grades = [1, 2]; return grades;}";

        try {
            app.run(program);
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void run(String program) throws SourceReaderError, IOException, LexicalError, ParserError, ErrorHandlerError {
        String filename = "test.ls";
        StringReader reader = new StringReader(program);
        SourceReader sourceReader = new SourceReader(filename, reader);
        int maxIdentifierLength = 10;
        int maxStringLength = 10;
        int maxFractionLength = 6;
        Lexer lexer = new Lexer(sourceReader, filename, maxIdentifierLength, maxStringLength, maxFractionLength);
        ErrorHandler errorHandler = new ErrorHandler();
        Parser parser = new Parser(filename, lexer, errorHandler);

        ProgramNode programNode = parser.parse();

        System.out.println("################################################################");
        System.out.println(programNode.toString());
        System.out.println("################################################################");
        System.out.println(errorHandler);
        System.out.println("################################################################");
    }
}
