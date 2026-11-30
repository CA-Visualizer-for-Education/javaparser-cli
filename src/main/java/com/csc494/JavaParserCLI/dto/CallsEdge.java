package com.csc494.JavaParserCLI.dto;

/**
 * @param ifStatementFqn the outermost if/else-if chain containing the call, or
 *                       null when the call is not inside an if statement
 * @param branchIndex    which branch of that chain holds the call (0 for the
 *                       first `if`), including inside nested ifs or loops, or
 *                       null when the call is in one of the chain's own
 *                       conditions
 */
public record
CallsEdge(String callingMethodFqn, String calledMethodFqn,
          String targetObjectFqn, // was this called on an existing object, and
                                  // if so which one
          boolean insideLoop, boolean insideConditional,
          boolean isConstructorCall,
          boolean isStaticCall, String ifStatementFqn, Integer branchIndex)
    implements ASGEdge {}
