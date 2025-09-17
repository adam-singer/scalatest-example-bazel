error id: file://<WORKSPACE>/example/ExampleTest.scala:org/scalatest/matchers/must/Matchers.
file://<WORKSPACE>/example/ExampleTest.scala
empty definition using pc, found symbol in pc: org/scalatest/matchers/must/Matchers.
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -org/scalatest/matchers/must/Matchers.
	 -org/scalatest/matchers/must/Matchers#
	 -org/scalatest/matchers/must/Matchers().
	 -Matchers.
	 -Matchers#
	 -Matchers().
	 -scala/Predef.Matchers.
	 -scala/Predef.Matchers#
	 -scala/Predef.Matchers().
offset: 138
uri: file://<WORKSPACE>/example/ExampleTest.scala
text:
```scala
package examples.testing.scalatest_repositories.example

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.must.Matc@@hers
import org.scalatest.Assertions
class ExampleTest extends AnyFlatSpec with Matchers {
  "Example" should "pass" in {
    Assertions.assert(1 == 1)
    1 must be(1)
  }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: org/scalatest/matchers/must/Matchers.