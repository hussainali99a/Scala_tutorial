//> using scala 3.7.3
//> using dep "com.lihaoyi::os-lib:0.11.5"


@main
def countFiles(): Unit =
  val paths = os.list(os.pwd)
  println(paths.length)