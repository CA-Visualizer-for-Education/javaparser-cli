package com.csc494.JavaParserCLI.dto;

import java.util.List;

/**
 * @param cyclomaticComplexity McCabe complexity of the method body (1 + its
 *                             decision points), or null when the body is not
 *                             available (e.g. library methods)
 */
public record MethodNode(String fqn, String name, String returnTypeFqn,
                         List<String> parameterFqns, List<MethodModifier> modifiers,
                         Integer cyclomaticComplexity)
    implements ASGNode {}
