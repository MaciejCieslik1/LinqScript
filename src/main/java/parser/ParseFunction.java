package parser;

import lexer.exceptions.LexicalError;
import parser.nodes.statements_nodes.StatementNode;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;
import java.util.Optional;

interface ParseFunction {
    Optional<StatementNode> call() throws LexicalError, SourceReaderError, IOException;
}