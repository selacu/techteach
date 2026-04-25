package com.example.pic.data.model

data class QuizQuestion(
    val id: Int,
    val languageName: String,
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String
)

object MockQuizData {
    fun getQuestionsByLanguage(languageName: String): List<QuizQuestion> {
        return when (languageName) {
            "Java" -> getJavaQuestions()
            "Kotlin" -> getKotlinQuestions()
            "Python" -> getPythonQuestions()
            "JavaScript" -> getJavaScriptQuestions()
            "C++" -> getCppQuestions()
            else -> emptyList()
        }
    }
    
    private fun getJavaQuestions(): List<QuizQuestion> {
        return listOf(
            QuizQuestion(
                id = 1,
                languageName = "Java",
                question = "Java中，以下哪个关键字用于定义类？",
                options = listOf("struct", "class", "type", "define"),
                correctAnswerIndex = 1,
                explanation = "在Java中，使用class关键字来定义一个类。"
            ),
            QuizQuestion(
                id = 2,
                languageName = "Java",
                question = "Java中，main方法的正确签名是？",
                options = listOf(
                    "public void main(String[] args)",
                    "public static void main(String args)",
                    "public static void main(String[] args)",
                    "static public main(String[] args)"
                ),
                correctAnswerIndex = 2,
                explanation = "Java的main方法必须是public、static、void返回类型，参数为String数组。"
            ),
            QuizQuestion(
                id = 3,
                languageName = "Java",
                question = "以下哪个不是Java的基本数据类型？",
                options = listOf("int", "boolean", "String", "char"),
                correctAnswerIndex = 2,
                explanation = "String是Java中的引用类型（对象），不是基本数据类型。"
            ),
            QuizQuestion(
                id = 4,
                languageName = "Java",
                question = "Java中，用于继承的关键字是？",
                options = listOf("implements", "extends", "inherits", "colon"),
                correctAnswerIndex = 1,
                explanation = "在Java中，使用extends关键字来实现类的继承。"
            ),
            QuizQuestion(
                id = 5,
                languageName = "Java",
                question = "以下哪个循环结构在Java中不存在？",
                options = listOf("for", "while", "do-while", "foreach"),
                correctAnswerIndex = 3,
                explanation = "Java中没有foreach关键字，但有增强型for循环（for-each loop）语法。"
            )
        )
    }
    
    private fun getKotlinQuestions(): List<QuizQuestion> {
        return listOf(
            QuizQuestion(
                id = 1,
                languageName = "Kotlin",
                question = "Kotlin中，定义不可变变量使用哪个关键字？",
                options = listOf("var", "val", "const", "final"),
                correctAnswerIndex = 1,
                explanation = "在Kotlin中，val关键字用于定义不可变（只读）变量。"
            ),
            QuizQuestion(
                id = 2,
                languageName = "Kotlin",
                question = "Kotlin中，空安全运算符?.的作用是？",
                options = listOf(
                    "强制类型转换",
                    "安全调用，如果对象为null则返回null",
                    "非空断言",
                    "空合并操作"
                ),
                correctAnswerIndex = 1,
                explanation = "?.是安全调用运算符，对象不为null时调用方法/属性，否则返回null。"
            ),
            QuizQuestion(
                id = 3,
                languageName = "Kotlin",
                question = "以下哪个不是Kotlin的特性？",
                options = listOf("空安全", "数据类", "扩展函数", "指针操作"),
                correctAnswerIndex = 3,
                explanation = "Kotlin不支持指针操作，这是为了安全性考虑。"
            ),
            QuizQuestion(
                id = 4,
                languageName = "Kotlin",
                question = "Kotlin中，when表达式相当于Java中的？",
                options = listOf("if-else", "switch", "for循环", "try-catch"),
                correctAnswerIndex = 1,
                explanation = "Kotlin的when表达式类似于Java的switch语句，但功能更强大。"
            ),
            QuizQuestion(
                id = 5,
                languageName = "Kotlin",
                question = "Kotlin中，数据类用哪个关键字声明？",
                options = listOf("class", "data class", "value class", "enum class"),
                correctAnswerIndex = 1,
                explanation = "Kotlin使用data class关键字声明数据类，自动生成equals、hashCode、toString等方法。"
            )
        )
    }
    
    private fun getPythonQuestions(): List<QuizQuestion> {
        return listOf(
            QuizQuestion(
                id = 1,
                languageName = "Python",
                question = "Python中，定义函数使用哪个关键字？",
                options = listOf("function", "def", "func", "define"),
                correctAnswerIndex = 1,
                explanation = "在Python中，使用def关键字来定义函数。"
            ),
            QuizQuestion(
                id = 2,
                languageName = "Python",
                question = "以下哪个数据类型在Python中是不可变的？",
                options = listOf("list", "dict", "tuple", "set"),
                correctAnswerIndex = 2,
                explanation = "Python中的tuple（元组）是不可变的，一旦创建就不能修改。"
            ),
            QuizQuestion(
                id = 3,
                languageName = "Python",
                question = "Python中，注释使用哪个符号？",
                options = listOf("//", "/* */", "#", "--"),
                correctAnswerIndex = 2,
                explanation = "Python中使用#符号来进行单行注释。"
            ),
            QuizQuestion(
                id = 4,
                languageName = "Python",
                question = "以下哪个不是Python的正确变量命名？",
                options = listOf("my_var", "_private", "123abc", "camelCase"),
                correctAnswerIndex = 2,
                explanation = "Python变量名不能以数字开头，123abc是非法的变量名。"
            ),
            QuizQuestion(
                id = 5,
                languageName = "Python",
                question = "Python中，用于捕获异常的关键字是？",
                options = listOf("catch", "except", "try", "error"),
                correctAnswerIndex = 1,
                explanation = "Python中使用try-except语句捕获异常，except关键字用于捕获异常。"
            )
        )
    }
    
    private fun getJavaScriptQuestions(): List<QuizQuestion> {
        return listOf(
            QuizQuestion(
                id = 1,
                languageName = "JavaScript",
                question = "JavaScript中，声明常量使用哪个关键字？",
                options = listOf("var", "let", "const", "final"),
                correctAnswerIndex = 2,
                explanation = "ES6引入了const关键字用于声明常量，值不能被重新赋值。"
            ),
            QuizQuestion(
                id = 2,
                languageName = "JavaScript",
                question = "以下哪个方法用于向数组末尾添加元素？",
                options = listOf("pop()", "push()", "shift()", "unshift()"),
                correctAnswerIndex = 1,
                explanation = "push()方法向数组末尾添加一个或多个元素，并返回新的长度。"
            ),
            QuizQuestion(
                id = 3,
                languageName = "JavaScript",
                question = "JavaScript中，===和==的区别是？",
                options = listOf(
                    "没有区别",
                    "===比较值，==比较类型",
                    "===比较值和类型，==只比较值",
                    "===用于字符串，==用于数字"
                ),
                correctAnswerIndex = 2,
                explanation = "===是严格相等，比较值和类型；==是抽象相等，只比较值（会进行类型转换）。"
            ),
            QuizQuestion(
                id = 4,
                languageName = "JavaScript",
                question = "以下哪个不是JavaScript的数据类型？",
                options = listOf("undefined", "null", "boolean", "integer"),
                correctAnswerIndex = 3,
                explanation = "JavaScript中只有number类型，没有单独的integer类型。"
            ),
            QuizQuestion(
                id = 5,
                languageName = "JavaScript",
                question = "箭头函数() => {}的this指向是？",
                options = listOf(
                    "函数自身",
                    "全局对象",
                    "定义时的外层作用域",
                    "调用时的对象"
                ),
                correctAnswerIndex = 2,
                explanation = "箭头函数不绑定自己的this，它会捕获定义时所在的外层作用域的this值。"
            )
        )
    }
    
    private fun getCppQuestions(): List<QuizQuestion> {
        return listOf(
            QuizQuestion(
                id = 1,
                languageName = "C++",
                question = "C++中，用于动态内存分配的关键字是？",
                options = listOf("malloc", "alloc", "new", "create"),
                correctAnswerIndex = 2,
                explanation = "C++中使用new关键字进行动态内存分配，对应使用delete释放。"
            ),
            QuizQuestion(
                id = 2,
                languageName = "C++",
                question = "以下哪个是C++中的引用符号？",
                options = listOf("*", "&", "@", "$"),
                correctAnswerIndex = 1,
                explanation = "在C++中，&符号用于声明引用，同时也用于取地址操作。"
            ),
            QuizQuestion(
                id = 3,
                languageName = "C++",
                question = "C++中，纯虚函数的声明形式是？",
                options = listOf(
                    "virtual void func() = 0;",
                    "abstract void func();",
                    "pure virtual void func();",
                    "virtual void func() abstract;"
                ),
                correctAnswerIndex = 0,
                explanation = "C++中纯虚函数通过在虚函数声明后加= 0来表示，包含纯虚函数的类是抽象类。"
            ),
            QuizQuestion(
                id = 4,
                languageName = "C++",
                question = "以下哪个不是C++的访问修饰符？",
                options = listOf("public", "private", "protected", "internal"),
                correctAnswerIndex = 3,
                explanation = "internal是C#的访问修饰符，C++的访问修饰符是public、private、protected。"
            ),
            QuizQuestion(
                id = 5,
                languageName = "C++",
                question = "C++中，析构函数的特点是？",
                options = listOf(
                    "可以有参数",
                    "可以被重载",
                    "不能有返回值",
                    "与类名相同，前面加~"
                ),
                correctAnswerIndex = 3,
                explanation = "C++析构函数名与类名相同，前面加~，没有参数，不能重载，没有返回值。"
            )
        )
    }
}
