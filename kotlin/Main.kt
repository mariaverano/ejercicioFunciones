package org.example

fun main() {
    var opcion: Int

    do {
        println("\n===== MENÚ DE EJERCICIOS =====")
        println("1. Ejercicio 1 - Suma de dos números")
        println("2. Ejercicio 2 - Multiplicación con lambda")
        println("3. Ejercicio 3 - Saludo con nombre y edad")
        println("4. Ejercicio 4 - Número par o impar (lambda)")
        println("5. Ejercicio 5 - Número mayor y menor")
        println("6. Ejercicio 6 - Precio final con descuento")
        println("7. Ejercicio 7 - Suma de N números")
        println("8. Ejercicio 8 - Contar pares e impares")
        println("9. Ejercicio 9 - Tabla de multiplicar")
        println("10. Ejercicio 10 - Registrar estudiantes")
        println("0. Salir")
        print("Seleccione una opción: ")

        opcion = readln().toInt()

        when (opcion) {
            1 -> ejercicio1()
            2 -> ejercicio2()
            3 -> ejercicio3()
            4 -> ejercicio4()
            5 -> ejercicio5()
            6 -> ejercicio6()
            7 -> ejercicio7()
            8 -> ejercicio8()
            9 -> ejercicio9()
            10 -> ejercicio10()
            0 -> println("Saliendo del programa...")
            else -> println("Opción no válida, intente de nuevo.")
        }
    } while (opcion != 0)
}

// Ejercicio 1
fun ejercicio1() {
    fun suma(num1: Double, num2: Double): Double {
        return num1 + num2
    }

    println("Digite el primer número: ")
    val n1 = readln().toDouble()

    println("Digite el segundo número: ")
    val n2 = readln().toDouble()

    val resultado = suma(n1, n2)
    println("El resultado de la suma es: $resultado")
}

// Ejercicio 2
fun ejercicio2() {
    val multiplicar: (Int, Int) -> Int = { a, b -> a * b }

    println("Digite el primer número: ")
    val n1 = readln().toInt()

    println("Digite el segundo número: ")
    val n2 = readln().toInt()

    val resultado = multiplicar(n1, n2)
    println("El resultado de la multiplicación es: $resultado")
}

// Ejercicio 3
fun ejercicio3() {
    fun saludo(nombre: String, edad: Int): String {
        return "Hola $nombre tienes $edad años"
    }

    println("Digite su nombre: ")
    val nombre = readln()

    println("Digite su edad: ")
    val edad = readln().toInt()

    val resultado = saludo(nombre, edad)
    println(resultado)
}

// Ejercicio 4
fun ejercicio4() {
    val esPar: (Int) -> String = { n ->
        if (n % 2 == 0) "El número $n es par" else "El número $n es impar"
    }

    println("Digite un número: ")
    val num = readln().toInt()

    println(esPar(num))
}

fun ejercicio5() {
    println("Digite el primer número: ")
    val num1 = readln().toDouble()

    println("Digite el segundo número: ")
    val num2 = readln().toDouble()

    if (num1 > num2) {
        println("El número $num1 es mayor que $num2")
    } else if (num1 == num2) {
        println("El número $num1 y $num2 son iguales")
    } else {
        println("El número $num2 es mayor que $num1")
    }
}


// Ejercicio 6
fun ejercicio6() {
    fun precioFinal(precio: Double, descuento: Double): Double {
        return precio - (precio * descuento / 100)
    }

    println("Digite el precio del producto: ")
    val precio = readln().toDouble()

    println("Digite el porcentaje de descuento: ")
    val descuento = readln().toDouble()

    val final = precioFinal(precio, descuento)
    println("El precio final es: $final")
}

// Ejercicio 7
fun ejercicio7() {
    fun sumarLista(numeros: List<Int>): Int {
        var suma = 0
        for (n in numeros) {
            suma += n
        }
        return suma
    }

    println("¿Cuántos números desea ingresar?: ")
    val cantidad = readln().toInt()

    val lista = mutableListOf<Int>()
    for (i in 1..cantidad) {
        println("Digite el número $i: ")
        lista.add(readln().toInt())
    }

    val resultado = sumarLista(lista)
    println("La suma total es: $resultado")
}

// Ejercicio 8
fun ejercicio8() {
    fun contarParesImpares(numeros: List<Int>): Pair<Int, Int> {
        var pares = 0
        var impares = 0
        for (n in numeros) {
            if (n % 2 == 0) pares++ else impares++
        }
        return Pair(pares, impares)
    }

    println("¿Cuántos números desea ingresar?: ")
    val cantidad = readln().toInt()

    val lista = mutableListOf<Int>()
    for (i in 1..cantidad) {
        println("Digite el número $i: ")
        lista.add(readln().toInt())
    }

    val (pares, impares) = contarParesImpares(lista)
    println("Cantidad de pares: $pares, cantidad de impares: $impares")
}

// Ejercicio 9
fun ejercicio9() {
    fun tablaMultiplicar(n: Int) {
        for (i in 1..10) {
            println("$n x $i = ${n * i}")
        }
    }

    println("Digite un número: ")
    val num = readln().toInt()

    tablaMultiplicar(num)
}

// Ejercicio 10
data class Estudiante(val nombre: String, val edad: Int, val componente: String)

fun ejercicio10() {
    println("¿Cuántos estudiantes desea registrar?: ")
    val cantidad = readln().toInt()

    val lista = mutableListOf<Estudiante>()

    for (i in 1..cantidad) {
        println("Digite el nombre del estudiante $i: ")
        val nombre = readln()

        println("Digite la edad del estudiante $i: ")
        val edad = readln().toInt()

        println("Digite el componente favorito del estudiante $i: ")
        val componente = readln()

        lista.add(Estudiante(nombre, edad, componente))
    }

    println("\n--- Lista de estudiantes registrados ---")
    for (est in lista) {
        println("Nombre: ${est.nombre}, Edad: ${est.edad}, Componente favorito: ${est.componente}")
    }
}
