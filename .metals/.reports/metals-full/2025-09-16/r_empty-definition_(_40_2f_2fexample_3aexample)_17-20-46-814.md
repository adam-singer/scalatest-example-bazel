error id: file://<WORKSPACE>/example/ExampleTest.scala:org/scalatest/flatspec/AnyFlatSpec.
file://<WORKSPACE>/example/ExampleTest.scala
empty definition using pc, found symbol in pc: org/scalatest/flatspec/AnyFlatSpec.
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -org/scalatest/flatspec/AnyFlatSpec.
	 -org/scalatest/flatspec/AnyFlatSpec#
	 -org/scalatest/flatspec/AnyFlatSpec().
	 -AnyFlatSpec.
	 -AnyFlatSpec#
	 -AnyFlatSpec().
	 -scala/Predef.AnyFlatSpec.
	 -scala/Predef.AnyFlatSpec#
	 -scala/Predef.AnyFlatSpec().
offset: 96
uri: file://<WORKSPACE>/example/ExampleTest.scala
text:
```scala
package examples.testing.scalatest_repositories.example

import org.scalatest.flatspec.AnyFlatSp@@ec
import org.scalatest.matchers.must.Matchers
import org.scalatest.Assertions
class ExampleTest extends AnyFlatSpec with Matchers {
  "Example" should "pass" in {
    Assertions.assert(1 == 1)
    1 must be(1)
  }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: org/scalatest/flatspec/AnyFlatSpec.