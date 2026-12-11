# Dynamic Programming

This project models Dynamic Programming problems and uses CoGen to generate full solutions (with test cases) following three different strategies: (a) Top Down; (b) Top Down with Memoization; (c) Bottom Up.

## Generating Solutions

To generate all Java solutions, execute the following commands:

* `sbt "runMain org.combinators.models.GlossaryJavaBottomUpToDiskMain"`
* `sbt "runMain org.combinators.models.GlossaryJavaTopDownToDiskMain"`
* `sbt "runMain org.combinators.models.GlossaryJavaTopDownMemoToDiskMain"`

To generate all Scala solutions, execute the following commands:

* `sbt "runMain org.combinators.models.GlossaryScalaBottomUpToDiskMain"`
* `sbt "runMain org.combinators.models.GlossaryScalaTopDownToDiskMain"`
* `sbt "runMain org.combinators.models.GlossaryScalaTopDownMemoToDiskMain"`

## Compiling

Each of the above generates code in `target` in directories named `bottomUp`, `topDown`, and `topDownMemo`. Simply `cd` into each 
directory and issue the `sbt test` command which executes all tests for the generated code.

