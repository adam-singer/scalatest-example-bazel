error id: file://<WORKSPACE>/example/ExampleTest.scala:org/scalatest/Assertions.
file://<WORKSPACE>/example/ExampleTest.scala
empty definition using pc, found symbol in pc: org/scalatest/Assertions.
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -org/scalatest/Assertions.
	 -org/scalatest/Assertions#
	 -org/scalatest/Assertions().
	 -Assertions.
	 -Assertions#
	 -Assertions().
	 -scala/Predef.Assertions.
	 -scala/Predef.Assertions#
	 -scala/Predef.Assertions().
offset: 174
uri: file://<WORKSPACE>/example/ExampleTest.scala
text:
```scala
package examples.testing.scalatest_repositories.example

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.must.Matchers
import org.scalatest.Assertions@@
class ExampleTest extends AnyFlatSpec with Matchers {
  "Example" should "pass" in {
    Assertions.assert(1 == 1)
    1 must be(1)
  }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: org/scalatest/Assertions.