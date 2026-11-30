package com.csc494.JavaParserCLI.dto;

/** Links a method to an if/else-if chain written directly in its body. */
public record HasIfStatementEdge(String methodFqn, String ifStatementFqn)
    implements ASGEdge {}
