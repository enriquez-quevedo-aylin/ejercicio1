//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val resultados = numeros (a= 10,b=13 ,c=21)
    println(resultados)
}
fun numeros(a:Int, b:Int,c:Int):String {
    if (a == b && b == c){
        return "el valor de los tres son iguales $a"
    }else if(a ==b && a!=c) {
        return "el valor de $a y $b son iguales "
    }else if(b==c && a!=b) {
        return "el valor de $b y $c son iguales  hola"
    }else if (a==c && b!=c){
        return "el valor de $a y $c son iguales "
    }else if(a>b && a>c){
        return "$a es mayor"
    }else if (b>a && b>c){
        return "$b es mayor"
    }else if (c>a && c>b){
        return "$c es mayor"
    }else {
       return  "Hola 2"
    }
}

