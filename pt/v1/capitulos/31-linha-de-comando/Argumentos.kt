fun main(args: Array<String>) {
    println("${args.size} argumentos")
    for ((i, a) in args.withIndex()) {
        println("$i: [$a]")
    }
}
