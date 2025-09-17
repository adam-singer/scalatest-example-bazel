package examples.testing.scalatest_repositories.example

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.must.Matchers
import org.scalatest.Assertions
class ExampleTest extends AnyFlatSpec with Matchers {
  "Example" should "pass" in {
    Assertions.assert(1 == 1)
    1 must be(1)
  }
}
