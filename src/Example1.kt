package example

fun main(args: Array<String>){
    val age : Int = 18
    val name : String = "Niko"
    val salary : Double = 1250.00
    val isSingle : Boolean = true
    println ("Nombre $name tiene $age.")
    println("Posee un salario de $ $salary semanal")

    if (isSingle)
            println("Feliz")
    else
        println("Feliz pero solo con una")
    print("$name a tenido estas novias")

    for (i in 1 .. 10 step 2){
        println ("Novia # $i")

    }

    println("Esperando a la indicada")
    for (i in 10 downTo 1 step 2){
        println ("La indicada $i")
    }
    println("lo siento sos negro")
}