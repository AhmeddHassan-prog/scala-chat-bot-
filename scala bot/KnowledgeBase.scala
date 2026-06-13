// Knowledge Base for Scala Programming Assistant Chatbot
// CCS219 - Functional Programming

object KnowledgeBase {

  // each topic is a case class so its immutable
  // category: basics, functions, recursion, hof, types, matching, oop
  // difficulty: beginner, intermediate, advanced
  case class ScalaTopic(
    id: Int,
    name: String,
    category: String,
    difficulty: String,
    description: String,
    example: String,
    keywords: List[String]
  )


  val topics: List[ScalaTopic] = List(

    // BASICS

    ScalaTopic(1, "val vs var", "basics", "beginner",
      "val is immutable, once you assign it you cant change it. " +
      "var is mutable so it can be reassigned. " +
      "In FP we always use val because var breaks the pure function rules.",
      "val x = 10\n" +
      "var y = 10\n" +
      "// x = 20  -> error\n" +
      "y = 20     // works but not FP",
      List("val", "var", "immutable", "mutable", "variable")
    ),

    ScalaTopic(2, "Immutability", "basics", "beginner",
      "Once a value is created it never changes. " +
      "This is the core idea of functional programming. " +
      "It removes side effects, makes the code easier to debug, and is thread safe. " +
      "Lists in Scala are immutable so we make new lists instead of changing old ones.",
      "val nums = List(1, 2, 3)\n" +
      "val nums2 = 0 :: nums\n" +
      "// nums is still List(1,2,3)\n" +
      "// nums2 is List(0,1,2,3)",
      List("immutable", "immutability", "side effect", "thread safe")
    ),

    ScalaTopic(3, "Scala Lists", "basics", "beginner",
      "Lists in Scala are immutable singly linked lists. " +
      "There are 3 ways to make them: Nil for empty, :: (cons) to prepend, or List(...) directly.",
      "val a = Nil\n" +
      "val b = 1 :: 2 :: 3 :: Nil\n" +
      "val c = List(1, 2, 3)  // same as b",
      List("nil", "cons", "::", "linked list", "immutable list")
    ),

    ScalaTopic(4, "head and tail", "basics", "beginner",
      "head gives you the first element, tail gives you everything except the first. " +
      "Both crash on an empty list so always handle Nil first or use Option.",
      "val lst = List(10, 20, 30)\n" +
      "lst.head        // 10\n" +
      "lst.tail        // List(20, 30)\n" +
      "Nil.headOption  // None",
      List("head", "tail", "first", "rest")
    ),

    ScalaTopic(5, "String Interpolation", "basics", "beginner",
      "Use s\"...\" to put variables inside a string with $name or ${expr}. " +
      "Way cleaner than concatenating with +.",
      "val name = \"Scala\"\n" +
      "println(s\"Hello $name\")\n" +
      "println(s\"2+2 = ${2+2}\")",
      List("string", "interpolation", "println", "format")
    ),


    // PURE FUNCTIONS

    ScalaTopic(6, "Pure Functions", "functions", "beginner",
      "A function is pure if: it always returns the same output for the same input, " +
      "it has no side effects, and it doesnt mutate anything. " +
      "Pure functions are the base of functional programming.",
      "// pure\n" +
      "def discount(price: Double): Double = price * 0.95\n\n" +
      "// not pure (uses external state)\n" +
      "var tax = 0.1\n" +
      "def withTax(p: Double): Double = p * (1 + tax)",
      List("pure", "side effect", "deterministic")
    ),

    ScalaTopic(7, "Referential Transparency", "functions", "beginner",
      "If a function is referentially transparent you can replace any call to it with its result " +
      "and the program behaves the same. All pure functions have this property.",
      "def double(x: Int) = x * 2\n" +
      "// double(5) can be replaced by 10 anywhere\n" +
      "val a = double(5) + 1   // 11\n" +
      "val b = 10 + 1          // also 11",
      List("referential transparency", "substitute", "replace", "pure")
    ),

    ScalaTopic(8, "First-Class Functions", "functions", "intermediate",
      "In Scala functions are values. You can store them in a val, pass them as args, or return them. " +
      "This is what makes higher-order functions possible.",
      "val double: Int => Int = x => x * 2\n" +
      "double(5)   // 10\n\n" +
      "def applyFn(f: Int => Int, n: Int) = f(n)\n" +
      "applyFn(double, 7)  // 14",
      List("first class", "function value", "lambda")
    ),

    ScalaTopic(9, "Anonymous Functions", "functions", "intermediate",
      "Anonymous functions (lambdas) are functions without a name. " +
      "Written as (params) => body. " +
      "The underscore _ is a shortcut when the param is used once.",
      "List(1,2,3).map(x => x * 2)   // List(2,4,6)\n" +
      "List(1,2,3).map(_ * 2)        // same thing\n" +
      "List(1,2,3).filter(_ > 1)     // List(2,3)",
      List("lambda", "anonymous", "underscore", "=>")
    ),


    // RECURSION

    ScalaTopic(10, "Recursion", "recursion", "beginner",
      "In FP we use recursion instead of loops. " +
      "A recursive function calls itself with a smaller version of the problem until it hits a base case. " +
      "For lists the base case is usually Nil.",
      "def sum(lst: List[Int]): Int = lst match {\n" +
      "  case Nil    => 0\n" +
      "  case h :: t => h + sum(t)\n" +
      "}",
      List("recursion", "recursive", "base case")
    ),

    ScalaTopic(11, "Tail Recursion", "recursion", "intermediate",
      "Tail recursion is when the recursive call is the last thing the function does. " +
      "Scala can optimize this so it doesnt cause a stack overflow on big inputs. " +
      "Add @tailrec to make the compiler check it for you.",
      "import scala.annotation.tailrec\n\n" +
      "@tailrec\n" +
      "def sum(lst: List[Int], acc: Int = 0): Int = lst match {\n" +
      "  case Nil    => acc\n" +
      "  case h :: t => sum(t, acc + h)\n" +
      "}",
      List("tail recursion", "tailrec", "stack overflow", "accumulator")
    ),

    ScalaTopic(12, "Helper Functions", "recursion", "intermediate",
      "Tail recursion needs an extra accumulator parameter that the user shouldnt have to pass. " +
      "So we define a nested helper function inside the main one to keep the public interface clean.",
      "def factorial(n: Int): Int = {\n" +
      "  @tailrec\n" +
      "  def helper(i: Int, acc: Int): Int =\n" +
      "    if (i <= 1) acc\n" +
      "    else helper(i - 1, acc * i)\n" +
      "  helper(n, 1)\n" +
      "}",
      List("helper", "nested function", "accumulator")
    ),


    // PATTERN MATCHING

    ScalaTopic(13, "Pattern Matching", "matching", "intermediate",
      "Like switch but way more powerful. " +
      "It can match values, types, or the structure of data. " +
      "Cases are checked top to bottom, first match wins. _ is the wildcard.",
      "def describe(x: Any): String = x match {\n" +
      "  case 0         => \"zero\"\n" +
      "  case n: Int    => s\"int $n\"\n" +
      "  case s: String => s\"string $s\"\n" +
      "  case _         => \"something else\"\n" +
      "}",
      List("pattern matching", "match", "case", "wildcard")
    ),

    ScalaTopic(14, "Pattern Matching on Lists", "matching", "intermediate",
      "Match Nil for empty, h :: t to grab head and tail. " +
      "This is the standard way to write list functions in Scala. Always put Nil first.",
      "def length(lst: List[Any]): Int = lst match {\n" +
      "  case Nil    => 0\n" +
      "  case _ :: t => 1 + length(t)\n" +
      "}",
      List("pattern matching", "list", "nil", "head tail", "::")
    ),

    ScalaTopic(15, "Guards", "matching", "intermediate",
      "A guard is an extra if condition on a case. " +
      "The case only fires if the pattern matches AND the guard is true. " +
      "Saves you from nesting ifs inside match.",
      "def classify(n: Int): String = n match {\n" +
      "  case x if x < 0       => \"negative\"\n" +
      "  case 0                => \"zero\"\n" +
      "  case x if x % 2 == 0  => \"even\"\n" +
      "  case _                => \"odd\"\n" +
      "}",
      List("guard", "if in case", "pattern guard")
    ),

    ScalaTopic(16, "Exhaustive Matching", "matching", "intermediate",
      "The compiler warns you if some shapes arent covered (missing case) " +
      "or if a case is unreachable (duplicate). " +
      "Always cover _ or every possible case to avoid a MatchError at runtime.",
      "def size(lst: List[Any]): String = lst match {\n" +
      "  case Nil      => \"empty\"\n" +
      "  case _ :: Nil => \"one\"\n" +
      "  // missing 2+ case -> compiler warning!\n" +
      "}",
      List("exhaustive", "missing case", "match error", "warning")
    ),


    // HIGHER ORDER FUNCTIONS

    ScalaTopic(17, "Higher-Order Functions", "hof", "intermediate",
      "A higher-order function takes a function as a parameter or returns one. " +
      "These are the main tool for working with collections in FP. " +
      "The big ones are map, filter, foldLeft, foreach, sortBy.",
      "def applyTwice(f: Int => Int, x: Int): Int = f(f(x))\n" +
      "applyTwice(_ + 1, 5)   // 7\n" +
      "applyTwice(_ * 2, 3)   // 12",
      List("higher order", "hof", "function argument")
    ),

    ScalaTopic(18, "map", "hof", "intermediate",
      "map applies a function to every element and returns a new list of the same length. " +
      "The element type can change. Doesnt change the original list.",
      "List(1,2,3).map(_ * 2)        // List(2,4,6)\n" +
      "List(1,2,3).map(_.toString)   // List(\"1\",\"2\",\"3\")",
      List("map", "transform", "convert")
    ),

    ScalaTopic(19, "filter", "hof", "intermediate",
      "filter keeps only the elements where the predicate (a function returning Boolean) is true. " +
      "Returns a new list, never modifies the original.",
      "List(1,2,3,4,5).filter(_ > 3)        // List(4,5)\n" +
      "List(1,2,3,4).filter(_ % 2 == 0)     // List(2,4)",
      List("filter", "predicate", "keep")
    ),

    ScalaTopic(20, "foldLeft / Reduce", "hof", "advanced",
      "foldLeft combines all the elements into a single value, going left to right, " +
      "starting from a zero value. Most powerful HOF — you can write map and filter using it. " +
      "reduce is similar but uses the first element as the start.",
      "List(1,2,3,4).foldLeft(0)(_ + _)   // 10\n" +
      "List(1,2,3,4).foldLeft(1)(_ * _)   // 24\n" +
      "List(\"a\",\"b\",\"c\").foldLeft(\"\")(_ + _)  // \"abc\"",
      List("fold", "foldLeft", "reduce", "accumulate")
    ),

    ScalaTopic(21, "foreach", "hof", "beginner",
      "foreach runs a function on each element for the side effect (usually printing). " +
      "Returns Unit, not a list. Only use it for output, not to build new data.",
      "List(1,2,3).foreach(println)\n" +
      "// prints 1, 2, 3",
      List("foreach", "print", "iterate", "unit")
    ),

    ScalaTopic(22, "sortBy", "hof", "intermediate",
      "Sorts a list by a key you extract from each element. Returns a new sorted list. " +
      "Useful for ranking stuff in the recommendation engine.",
      "List(3,1,2).sortBy(x => x)              // List(1,2,3)\n" +
      "List(\"banana\",\"apple\").sortBy(_.length) // List(\"apple\",\"banana\")",
      List("sort", "sortBy", "order", "rank")
    ),


    // OPTION

    ScalaTopic(23, "Option Type", "types", "intermediate",
      "Option[A] means a value that might or might not be there. " +
      "Some(value) when it exists, None when it doesnt. " +
      "Its the FP way to avoid null and NullPointerExceptions.",
      "def safeDiv(a: Int, b: Int): Option[Int] =\n" +
      "  if (b == 0) None else Some(a / b)\n\n" +
      "safeDiv(10, 2)  // Some(5)\n" +
      "safeDiv(10, 0)  // None",
      List("option", "some", "none", "null safe")
    ),

    ScalaTopic(24, "getOrElse", "types", "intermediate",
      "Pulls the value out of a Some or returns a default if its None. " +
      "Never call .get directly cause it crashes on None. " +
      "You can also pattern match on Option.",
      "val r: Option[Int] = Some(42)\n" +
      "r.getOrElse(0)     // 42\n" +
      "None.getOrElse(0)  // 0\n\n" +
      "r match {\n" +
      "  case Some(v) => s\"got $v\"\n" +
      "  case None    => \"nothing\"\n" +
      "}",
      List("getOrElse", "default", "unwrap", "fallback")
    ),


    // CURRYING & CLOSURES

    ScalaTopic(25, "Currying", "functions", "advanced",
      "Currying turns a function with multiple parameters into a chain of single param functions. " +
      "In Scala you write it with multiple param lists: def f(a)(b). " +
      "You can call it partially to get a new specialized function.",
      "def multiply(a: Int)(b: Int): Int = a * b\n\n" +
      "val triple = multiply(3) _\n" +
      "triple(5)   // 15\n" +
      "triple(10)  // 30",
      List("currying", "partial application", "curried")
    ),

    ScalaTopic(26, "Closures", "functions", "advanced",
      "A closure is a function that captures variables from the surrounding scope. " +
      "It remembers those variables even after the outer function finished.",
      "def makeAdder(n: Int): Int => Int =\n" +
      "  x => x + n   // captures n\n\n" +
      "val add5 = makeAdder(5)\n" +
      "add5(10)   // 15\n" +
      "add5(3)    // 8",
      List("closure", "capture", "outer scope")
    ),


    // LAZY EVALUATION

    ScalaTopic(27, "Lazy Evaluation", "functions", "advanced",
      "Lazy means dont compute the value until its actually needed. " +
      "lazy val computes on first access then caches the result. " +
      "Call by name (=> T) re-evaluates every time. " +
      "Good for skipping expensive work and infinite structures.",
      "lazy val expensive = { println(\"computing...\"); 42 }\n" +
      "println(\"before\")\n" +
      "println(expensive)  // computing... 42\n" +
      "println(expensive)  // 42 (cached)\n\n" +
      "def repeat(x: => Int): Unit = { println(x); println(x) }",
      List("lazy", "lazy val", "call by name", "deferred")
    ),


    // CASE CLASSES & ADTs

    ScalaTopic(28, "Case Classes and Sealed Traits", "oop", "intermediate",
      "Case class is an immutable data holder that auto generates equals, hashCode, toString, copy. " +
      "Sealed trait + case classes = ADT (algebraic data type), basically a closed set of shapes. " +
      "Compiler then checks pattern matching is exhaustive. We used this for the BST in the trees lab.",
      "sealed trait BST[+T]\n" +
      "case object Empty extends BST[Nothing]\n" +
      "case class Node[T](value: T, left: BST[T], right: BST[T]) extends BST[T]\n\n" +
      "def size[T](tree: BST[T]): Int = tree match {\n" +
      "  case Empty         => 0\n" +
      "  case Node(_, l, r) => 1 + size(l) + size(r)\n" +
      "}",
      List("case class", "sealed trait", "ADT", "BST")
    )

  )


  // helper functions for the recommendation engine later

  def findById(id: Int): Option[ScalaTopic] =
    topics.find(_.id == id)

  def byDifficulty(level: String): List[ScalaTopic] =
    topics.filter(_.difficulty == level)

  def byCategory(cat: String): List[ScalaTopic] =
    topics.filter(_.category == cat)

  // searches keywords for exact word matches and ranks by how many matched
  def search(query: String): List[ScalaTopic] = {
    val words = query.toLowerCase.split("\\s+").toList
    topics
      .map(t => (t, words.count(w => t.keywords.exists(k => k.split("\\s+").contains(w)))))
      .filter(_._2 > 0)
      .sortBy(-_._2)
      .map(_._1)
  }

}
