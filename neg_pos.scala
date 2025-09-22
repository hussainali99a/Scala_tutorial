//>using scala 3.7.3

@main
def neg_pos(): Unit=
    var x = 90
    if x < 0 then
    println("negative")
    else if x == 0 then
    println("zero")
    else
    println("positive")

    println(x)