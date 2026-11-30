package com.csc494.JavaParserCLI.dto;

/**
 * One if/else-if/else chain inside a method. An `else if` belongs to the chain
 * of the `if` it follows, so a chain is emitted once, at its first `if`.
 *
 * @param fqn            owning method FQN + "#if@line:column" of the first `if`
 * @param branchCount    number of branches, counting a final `else`
 * @param decisionPoints the chain's share of cyclomatic complexity: every
 *                       decision point inside the whole if statement,
 *                       including those nested in its branches
 */
public record IfStatementNode(String fqn, int branchCount, int decisionPoints)
    implements ASGNode {}
