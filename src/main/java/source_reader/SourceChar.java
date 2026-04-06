package source_reader;

// value -> ASCII value or -1 if end of file

public record SourceChar(int value, Position position) {
    public boolean isEOF() {
        return value == -1;
    }
}
