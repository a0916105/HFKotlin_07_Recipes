//資料類別沒有內文的話，可以省略{}
data class Recipe(val title: String,
                  val mainIngredient: String,
                  val isVegetarian: Boolean = false,    //預設參數值
                  val difficulty: String = "Easy"   //預設參數值
) {
    //var mainIngredient = "" //在資料類別內文的屬性，不是在建構式裡面，所以equals之類的函式會忽略它
}

class Mushroom(val size: Int, val isMagic: Boolean) {
    //副建構式使用constructor關鍵字
    constructor(isMagicParam: Boolean) : this(0, isMagicParam) {    //使用this()呼叫主建構式
        //Code that runs when the secondary constructor is called
    }
}

//函式也可以使用預設值
fun findRecipes(
    title: String = "",
    ingredient: String = "",
    isVegetarian: Boolean = false,
    difficulty: String = ""
): Array<Recipe> {
    //Code to find recipes
    return arrayOf(Recipe(title, ingredient, isVegetarian, difficulty))
}

//多載函式：回傳型態可能不同，但不能只改回傳型態，除非回傳型態是超類別的子型態，但引數必須更改才是多載
fun addNumbers(a: Int, b: Int): Int {
    return a + b
}

fun addNumbers(a: Double, b: Double): Double {
    return a + b
}

fun main(args: Array<String>) {
    /*val r1 = Recipe("Chicken Bhuna", false)
    val r2 = Recipe("Chicken Bhuna", false)
    //==或equals在一般類別是比較是否同物件，如果要比較相同內容，需宣告成資料類別
    println(r1 == r2)
    println(r1.equals(r2))
    //資料類別也覆寫了Any超類別的hashCode和toString
    //相同內容會回傳相同的hashCode值
    println(r1.hashCode())
    println(r2.hashCode())
    //toString會回傳各個屬性的值
    println(r1.toString())
    println(r2.toString())
    //使用copy來複製資料物件，用來修改部分內容
    val r3 = r1.copy(isVegetarian = true)
    println(r3.toString())
    //資料類別有componentN函式，取得按宣告順序屬性的值
    val title3 = r3.component1() //val title = r3.title
    println(title3)
    //componentN函式可用來快速解構資料物件來指派給其他變數
    val (title, vegetarian) = r3    //val title = r3.component1()； val vegetarian = r3.component2()
    println("title = $title, vegetarian = $vegetarian")
    //用===確保物件是否一致
    println(r3 === r1)
    println(r1 === r2)*/
    //用書整理的程式碼梳理一下剛剛所學
    //有預設參數值可以組成多種建構式，但請注意如果沒指定使用具名引數，要照宣告順序傳值
    val rI = Recipe("Thai Curry", "Chicken")
    //rI.mainIngredient = "Chicken"    //在資料類別內文的屬性，不是在建構式裡面，所以equals之類的函式會忽略它
    val rII = Recipe(title = "Thai Curry", mainIngredient = "Chicken")
    //rII.mainIngredient = "Duck"  //在資料類別內文的屬性，不是在建構式裡面，所以equals之類的函式會忽略它
    val rIII = rI.copy(title = "Chicken Bhuna")
    val rIV = Recipe("Spaghetti Bolognese", "Tofu", true)
    val rV = Recipe(mainIngredient = "Beef", title = "Spaghetti Bolognese", difficulty = "Moderate")
    println("rI hash code: ${rI.hashCode()}")
    println("rII hash code: ${rII.hashCode()}")
    println("rIII hash code: ${rIII.hashCode()}")
    println("rIV hash code: ${rIV.hashCode()}")
    println("rV hash code: ${rV.hashCode()}")
    println("rI toString: ${rI.toString()}")
    println("rIV toString: ${rIV.toString()}")
    println("rV toString: ${rV.toString()}")
    println("rI == rII? ${rI == rII}")
    println("rI === rII? ${rI === rII}")
    println("rI == rIII? ${rI == rIII}")
    val (titleI, mainIngredient, vegetarianI, difficulty) = rI
    println("titleI is $titleI and vegetarianI is $vegetarianI")

    //在資料類別內文的屬性，不是在建構式裡面，所以equals之類的函式會忽略它
    //println(rI == rII)

    //用有副建構式的類別來建立物件
    val m1 = Mushroom(6, false) //使用主建構式來建立
    println("m1 size is ${m1.size} and isMagic is ${m1.isMagic}")
    val m2 = Mushroom(true) //使用副建構式來建立
    println("m2 size is ${m2.size} and isMagic is ${m2.isMagic}")

    //函式也可以使用預設值
    val recipes = findRecipes("Thai Curry")
    println(recipes[0])

    //多載函式
    println(addNumbers(2, 5))
    println(addNumbers(1.6, 7.3))
}