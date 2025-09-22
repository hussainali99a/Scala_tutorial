// val	Creates an immutable variable—like final in Java. You should always create a variable with val, unless there’s a reason you need a mutable variable.
// var	Creates a mutable variable, and should only be used when a variable’s contents will change over time.


//>using scala 3.7.3
@main
def countFiles(): Unit =
  val i = 0
  var msg = "My name is Mustafa Qasim Ali"


//   var s: Long = 1_000   // val x: Long = 1000
//   var r: Double = 2.2     // val y: Double = 2.2
//   var k: Float = 3.3     // val z: Float = 3.3  

//   var x: Int = 1

  println(i)
  println(msg)
//   println(s,r,k)

