/**
 * You can edit, run, and share this code.
 * play.kotlinlang.org
 */
/*
fun main() {
    println(saludoCumple("Mateo", 21))
    println(saludoCumple(nombre = "Mateo", edad = 22))
    println(saludoCumple(edad = 23, nombre = "Mateo"))
}

fun saludoCumple(nombre: String, edad: Int): String {
    val saludo = "Hola $nombre"
    val felicidades = "Felicidades, pasalo bonito en tus $edad"
    return "$saludo\n$felicidades"
}
*/
/*
fun main() {
    println(saludoCumple(edad = 20))
    println(saludoCumple("Jose", 21))
}

fun saludoCumple(nombre: String = "Mateo", edad: Int): String {
    val saludo = "Hola $nombre"
    val felicidades = "Felicidades, pasalo bonito en tus $edad"
    return "$saludo\n$felicidades"
}


*/
/*
//2. Impresión de mensajes
//¿Puedes escribir una función main() que imprima estos mensajes en cuatro líneas separadas?

fun main() {
    println("Use the val keyword when the value doesn't change.")
    println("Use the var keyword when the value can change.")
    println("When you define a function, you define the parameters that can be passed to it.")
    println("When you call a function, you pass arguments for the parameters.")
}
*/

/*
/* 3. Corrección de un error de compilación
 * ¿Puedes determinar la causa raíz de los errores de compilación de este programa y corregirlos?
 * ¿El código usa los símbolos apropiados para indicar la apertura y el cierre de la cadena y el argumento de la función?
 */

fun main() { 
    //println("New chat message from a friend'}
    println("New chat message from a friend")
}
*/

/*
/* 4. Plantillas de cadenas
 * ¿Puedes determinar la causa raíz de esos errores y corregirlos?
 * ¿Puedes determinar el resultado de este programa antes de ejecutar el código en Kotlin Playground?
 */ 
fun main() {
    //val discountPercentage: Int = 0
    //val offer: String = ""
    var discountPercentage: Int = 0
    var offer: String = ""
    val item = "Google Chromecast"
    discountPercentage = 20
    offer = "Sale - Up to $discountPercentage% discount on $item! Hurry up!"
    
    println(offer)
}
*/
/* 5. Concatenación de cadenas
 * Puedes determinar el resultado de este programa antes de ejecutar el código en Kotlin Playground?
 * ¿Puedes encontrar el problema del código y corregirlo de modo que imprima este resultado?
 */
/*
fun main() {
    //val numberOfAdults = "20"
    //val numberOfKids = "30"
    val numberOfAdults = 20
    val numberOfKids = 30
    val total = numberOfAdults + numberOfKids
    println("The total party size is: $total")
}
*/

/*
/* 6. Formato de mensajes
 * ¿Puedes determinar el resultado de este código antes de ejecutarlo en Kotlin Playground?
 * Cuando ejecutas el código en el Playground de Kotlin, ¿se imprime el resultado que esperabas?
 */
fun main() {
    val baseSalary = 5000
    val bonusAmount = 1000
    //val totalSalary = "$baseSalary + $bonusAmount"
    //println("Congratulations for your bonus! You will receive a total of $totalSalary (additional bonus).")
    val totalSalary = baseSalary + bonusAmount
    println("Congratulations for your bonus! You will receive a total of $$totalSalary.")
}
*/


/* 7. Implementación de operaciones matemáticas básicas
 *  ¿Puedes corregir el error de modo que el programa imprima este resultado?
 */
/*
fun main() {
    val firstNumber = 10
    val secondNumber = 5
    //faltaba result
    val result = firstNumber + secondNumber
    println("$firstNumber + $secondNumber = $result")
    println("$firstNumber+secondNumber")
}
*/
//¿Puedes definir la función add() de modo que el programa imprima este resultado?
//¿Puedes implementar la función subtract() de la misma manera en que implementaste la función add()?
/*
fun main() {
    val firstNumber = 10
    val secondNumber = 5
    val thirdNumber = 8
    
    val result = add(firstNumber, secondNumber)
    val anotherResult = add(firstNumber, thirdNumber)

    println("$firstNumber + $secondNumber = $result")
    println("$firstNumber + $thirdNumber = $anotherResult")
    
    val result2 = subtract(firstNumber, secondNumber)
    val anotherResult2 = subtract(firstNumber, thirdNumber)
    
    println("$firstNumber - $secondNumber = $result2")
    println("$firstNumber - $thirdNumber = $anotherResult2")
}
fun add(num1: Int, num2: Int): Int {
    return num1+num2
}
fun subtract(num1: Int, num2: Int): Int {
    return num1-num2
}
*/

/* 8. Parámetros predeterminados
 * ¿Puedes implementar la función displayAlertMessage() en este programa de modo que imprima el resultado que se muestra?
 */
/*
fun main() {
    val operatingSystem = "Chrome OS"
    val emailId = "sample@gmail.com"

    println(displayAlertMessage(operatingSystem, emailId))
}

fun displayAlertMessage(operatingSystem: String, emailId: String): String {
    return "There's a new sign-in request on $operatingSystem for your Google Account $emailId."
}
*/

// Usar Unknown OS en caso de no saber el SO
/*
fun main() {
    val firstUserEmailId = "user_one@gmail.com"

    // The following line of code assumes that you named your parameter as emailId. 
    // If you named it differently, feel free to update the name.
    println(displayAlertMessage(emailId = firstUserEmailId))
    println()

    val secondUserOperatingSystem = "Windows"
    val secondUserEmailId = "user_two@gmail.com"

    println(displayAlertMessage(secondUserOperatingSystem, secondUserEmailId))
    println()

    val thirdUserOperatingSystem = "Mac OS"
    val thirdUserEmailId = "user_three@gmail.com"

    println(displayAlertMessage(thirdUserOperatingSystem, thirdUserEmailId))
    println()
}
fun displayAlertMessage(operatingSystem: String = "Unknown OS", emailId: String): String {
    return "There's a new sign-in request on $operatingSystem for your Google Account $emailId."
}
*/

/* 9. Podómetro
 * ¿Puedes cambiar el nombre de las funciones, de los parámetros de las funciones y
 *  de las variables utilizados en este programa según las prácticas recomendadas?
 */
/*
fun main() {
    //val Steps = 4000
   // val caloriesBurned = PEDOMETERstepsTOcalories(Steps);
    val steps = 4000
    val caloriesBurned = pedometerStepsToCalories(steps);
    println("Walking $steps steps burns $caloriesBurned calories") 
}

fun pedometerStepsToCalories(numberOfSteps: Int): Double {
    val caloriesBurnedForEachStep = 0.04
    val totalCaloriesBurned = numberOfSteps * caloriesBurnedForEachStep
    return totalCaloriesBurned
}
*/

/* 10. Comparación de dos números
 * avisar si se uso más el celular hoy que ayer
 */
/*
fun main(){
    val time1 = 300
    val time2 = 250
    val time3 = 200
    val time4 = 220
    
    comparador(time1, time2)
    comparador(time1, time1)
    comparador(time3, time4)
}
fun comparador (t1: Int, t2: Int){
    if(t1>t2)
        println("Aviso, hoy usaste más tu celular que ayer\n")
    else
        println("Hoy aún no usaste más tu celular que ayer\n")
}
*/

/*11. Movimiento del código duplicado a una función
 */
/*
fun main(){
    climaCiudad("Ankara",27,31,82)
    climaCiudad("Tokyo",32,36,10)
    climaCiudad("Cape Town", 59,64,2)
    climaCiudad("Guatemala City",50,55,7)
}
fun climaCiudad (ciudad: String, temperaturaMin: Int, temperaturaMax: Int, probabilidadLluvia: Int){
    println("City: $ciudad")
    println("Low temperature: $temperaturaMin, High temperature: $temperaturaMax")
    println("Chance of rain: $probabilidadLluvia%")
    println()
}
*/
