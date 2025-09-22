//> using scala 3.7.3
//> using toolkit 0.7.0

@main
def countFiles(): Unit =
  val paths = os.list(os.pwd)
  println(paths.length)