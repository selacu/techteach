package com.example.pic.util

import android.app.Application
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

object ArticleFileGenerator {
    private var isGenerated = false
    
    suspend fun generateAllArticles(application: Application) {
        if (isGenerated) return
        
        withContext(Dispatchers.IO) {
            val articlesDir = File(application.filesDir, "articles")
            if (!articlesDir.exists()) {
                articlesDir.mkdirs()
            }
            
            val articles = getArticleContents()
            articles.forEach { (fileName, content) ->
                val file = File(articlesDir, fileName)
                if (!file.exists()) {
                    file.writeText(content)
                }
            }
            
            isGenerated = true
        }
    }
    
    private fun getArticleContents(): Map<String, String> {
        return mapOf(
            "java_article_1.txt" to javaArticleContent,
            "kotlin_article_1.txt" to kotlinArticleContent,
            "python_article_1.txt" to pythonArticleContent,
            "javascript_article_1.txt" to javascriptArticleContent,
            "cpp_article_1.txt" to cppArticleContent,
            "csharp_article_1.txt" to csharpArticleContent,
            "go_article_1.txt" to goArticleContent,
            "swift_article_1.txt" to swiftArticleContent
        )
    }
    
    private val javaArticleContent = """
Java 基础入门教程

第一章：变量和数据类型

在 Java 中，变量是存储数据的基本单位。每个变量都有特定的类型，决定了它可以存储什么类型的数据。

1.1 基本数据类型

Java 有 8 种基本数据类型：
- 整数类型：byte、short、int、long
- 浮点类型：float、double
- 字符类型：char
- 布尔类型：boolean

示例代码：
public class VariablesExample {
    public static void main(String[] args) {
        int age = 25;
        double price = 19.99;
        char grade = 'A';
        boolean isStudent = true;
        
        System.out.println("年龄: " + age);
        System.out.println("价格: " + price);
    }
}

1.2 运算符

Java 提供了多种运算符：
- 算术运算符：+、-、*、/、%、++、--
- 关系运算符：==、!=、>、<、>=、<=
- 逻辑运算符：&&、||、!

第二章：控制流程

2.1 条件语句

if-else 语句：
int score = 85;
if (score >= 90) {
    System.out.println("优秀");
} else if (score >= 80) {
    System.out.println("良好");
} else if (score >= 60) {
    System.out.println("及格");
} else {
    System.out.println("不及格");
}

2.2 循环语句

for 循环：
for (int i = 1; i <= 5; i++) {
    System.out.println("第 " + i + " 次");
}

while 循环：
int count = 1;
while (count <= 5) {
    System.out.println("计数: " + count);
    count++;
}

总结

本章介绍了 Java 的基础知识，包括变量、数据类型、运算符和控制流程。这些是学习 Java 编程的基础，掌握好这些概念对于进一步学习 Java 至关重要。
    """.trimIndent(),
    
    private val kotlinArticleContent = """
Kotlin 协程详解

第一章：协程简介

协程（Coroutine）是 Kotlin 中用于处理异步编程的一种轻量级机制。与线程相比，协程更加高效，因为多个协程可以在一个线程中运行，大大减少了线程切换的开销。

1.1 为什么使用协程？

在 Android 开发中，我们经常需要处理异步操作，如网络请求、数据库操作、文件读写等。传统的方式有各自的局限性：
- Thread 会造成资源浪费
- AsyncTask 可能导致内存泄漏
- RxJava 学习曲线陡峭

协程提供了一种更简洁、更高效的方式来处理异步编程。

第二章：协程基础

2.1 启动协程

使用 GlobalScope.launch 启动协程：
GlobalScope.launch {
    println("协程运行在: ${Thread.currentThread().name}")
}

更推荐使用结构化并发：
val scope = CoroutineScope(Dispatchers.Main)
scope.launch {
    // 协程代码
}

2.2 协程作用域

常用的协程作用域：
- GlobalScope：全局作用域，生命周期与应用一致
- MainScope：主线程作用域
- viewModelScope：ViewModel 作用域（推荐）
- lifecycleScope：Lifecycle 作用域（推荐）

第三章：协程上下文和调度器

3.1 调度器类型

- Dispatchers.Main：主线程，用于更新 UI
- Dispatchers.IO：用于 IO 操作（网络、文件、数据库）
- Dispatchers.Default：用于 CPU 密集型任务
- Dispatchers.Unconfined：不限制线程

示例：
viewModelScope.launch(Dispatchers.Main) {
    val data = withContext(Dispatchers.IO) {
        fetchDataFromNetwork()
    }
    showData(data)
}

第四章：挂起函数

挂起函数使用 suspend 关键字标记：
suspend fun fetchData(): String {
    delay(1000)
    return "数据加载完成"
}

挂起函数的特点：
- 只能在协程或其他挂起函数中调用
- 不会阻塞线程，只是挂起协程
- 可以在不同的调度器之间切换

总结

Kotlin 协程是处理异步编程的强大工具，具有以下优势：
1. 轻量级：一个线程可以运行多个协程
2. 简洁：使用同步代码的方式编写异步代码
3. 结构化并发：作用域管理，自动取消
4. 灵活的调度器：轻松切换线程
    """.trimIndent(),
    
    private val pythonArticleContent = """
Python 数据科学入门

第一章：Python 简介

Python 是一种高级、解释型、通用的编程语言。它的设计哲学强调代码的可读性，使用显著的缩进。Python 支持多种编程范式，包括结构化、面向对象和函数式编程。

1.1 为什么选择 Python 进行数据科学？

- 简洁易读的语法
- 丰富的数据科学库生态
- 强大的社区支持
- 跨平台兼容性

第二章：NumPy 基础

NumPy 是 Python 中用于科学计算的核心库，提供了高性能的多维数组对象。

2.1 安装 NumPy

pip install numpy

2.2 创建数组

import numpy as np

# 从列表创建数组
arr1 = np.array([1, 2, 3, 4, 5])
print("一维数组:", arr1)

# 创建二维数组
arr2 = np.array([[1, 2, 3], [4, 5, 6]])

# 使用内置函数创建
zeros = np.zeros((3, 3))
ones = np.ones((2, 4))
eye = np.eye(3)

2.3 数组属性

arr = np.array([[1, 2, 3], [4, 5, 6]])
print("形状:", arr.shape)
print("维度:", arr.ndim)
print("元素个数:", arr.size)
print("数据类型:", arr.dtype)

第三章：Pandas 基础

Pandas 是 Python 中用于数据处理和分析的强大库。

3.1 安装 Pandas

pip install pandas

3.2 Series 对象

import pandas as pd

# 创建 Series
s = pd.Series([1, 3, 5, 6, 8])
print(s)

# 使用索引创建
s2 = pd.Series([1, 2, 3, 4], index=['a', 'b', 'c', 'd'])

3.3 DataFrame 对象

# 创建 DataFrame
data = {
    'Name': ['Alice', 'Bob', 'Charlie'],
    'Age': [25, 30, 35],
    'City': ['Beijing', 'Shanghai', 'Guangzhou']
}

df = pd.DataFrame(data)
print(df)

# 查看基本信息
print(df.head())
print(df.info())
print(df.describe())

总结

本章介绍了 Python 数据科学的三个核心库：

1. NumPy：高性能多维数组计算
   - 创建和操作数组
   - 数组索引和切片

2. Pandas：数据处理和分析
   - Series 和 DataFrame
   - 数据选择和过滤

掌握这些工具是进行数据科学工作的基础。
    """.trimIndent(),
    
    private val javascriptArticleContent = """
JavaScript ES6+ 新特性

第一章：ES6 简介

ES6（ECMAScript 2015）是 JavaScript 的一个重大更新，引入了许多新特性，让 JavaScript 代码更加简洁、强大和现代化。

第二章：let 和 const

2.1 var 的问题

在 ES6 之前，使用 var 声明变量存在一些问题：

// 变量提升
console.log(a);  // undefined
var a = 10;

// 函数作用域而非块级作用域
for (var i = 0; i < 3; i++) {
    setTimeout(() => {
        console.log(i);  // 输出 3, 3, 3
    }, 1000);
}

2.2 let 声明

let 声明具有块级作用域：

// 块级作用域
{
    let x = 10;
    var y = 20;
}
console.log(x);  // ReferenceError
console.log(y);  // 20

// 解决循环问题
for (let i = 0; i < 3; i++) {
    setTimeout(() => {
        console.log(i);  // 输出 0, 1, 2
    }, 1000);
}

2.3 const 声明

const 用于声明常量：

const PI = 3.14159;
PI = 3.14;  // TypeError

// const 声明的对象可以修改属性
const person = { name: 'Alice' };
person.name = 'Bob';  // 允许
person = { name: 'Charlie' };  // 不允许

第三章：箭头函数

3.1 语法

// 传统函数
function add(a, b) {
    return a + b;
}

// 箭头函数
const add = (a, b) => a + b;

// 多行函数体
const multiply = (a, b) => {
    const result = a * b;
    return result;
};

// 单参数可以省略括号
const square = x => x * x;

3.2 this 绑定

箭头函数不会创建自己的 this，它会捕获外层作用域的 this：

const obj = {
    name: 'Alice',
    sayHello: function() {
        setTimeout(() => {
            console.log('Hello, ' + this.name);  // this.name 是 'Alice'
        }, 1000);
    }
};

总结

ES6+ 为 JavaScript 带来了许多强大的新特性：

1. let/const：块级作用域变量声明
2. 箭头函数：简洁的函数语法和正确的 this 绑定
3. 解构赋值：方便地从数组和对象中提取值
4. 模板字符串：支持多行和表达式嵌入

掌握这些新特性是现代 JavaScript 开发者的必备技能。
    """.trimIndent(),
    
    private val cppArticleContent = """
C++ 智能指针详解

第一章：为什么需要智能指针？

在 C++ 中，动态内存管理是一个常见的问题。传统的 new/delete 方式容易导致内存泄漏、重复释放、悬挂指针等问题。

1.1 传统内存管理的问题

// 问题1：内存泄漏
void function() {
    int* ptr = new int(10);
    if (someCondition) {
        return;  // 忘记 delete，内存泄漏！
    }
    delete ptr;
}

// 问题2：异常安全
void function() {
    int* ptr = new int(10);
    mayThrowException();  // 如果抛出异常，delete 不会执行
    delete ptr;
}

// 问题3：重复释放
int* ptr = new int(10);
delete ptr;
delete ptr;  // 未定义行为！

1.2 智能指针的优势

智能指针通过 RAII（资源获取即初始化）机制管理动态内存：
- 对象创建时获取资源
- 对象销毁时自动释放资源
- 不需要手动调用 delete

第二章：unique_ptr

unique_ptr 是一种独占所有权的智能指针。同一时间只能有一个 unique_ptr 指向同一个对象。

2.1 基本用法

#include <memory>
#include <iostream>

// 创建 unique_ptr
std::unique_ptr<int> ptr1(new int(10));
std::unique_ptr<int> ptr2 = std::make_unique<int>(20);

// 访问对象
std::cout << *ptr1 << std::endl;
std::cout << ptr1.get() << std::endl;

// 重置
ptr1.reset();
ptr1.reset(new int(30));

2.2 移动语义

// unique_ptr 不能复制，只能移动
std::unique_ptr<int> ptr1 = std::make_unique<int>(10);
// std::unique_ptr<int> ptr2 = ptr1;  // 编译错误！

// 使用移动语义
std::unique_ptr<int> ptr2 = std::move(ptr1);

第三章：shared_ptr

shared_ptr 是共享所有权的智能指针。多个 shared_ptr 可以指向同一个对象，使用引用计数跟踪有多少个指针共享对象。

3.1 基本用法

// 创建 shared_ptr
std::shared_ptr<int> ptr1(new int(10));
std::shared_ptr<int> ptr2 = std::make_shared<int>(20);

// 复制
std::shared_ptr<int> ptr3 = ptr1;

// 查看引用计数
std::cout << ptr1.use_count() << std::endl;

3.2 引用计数的工作原理

{
    std::shared_ptr<int> p1 = std::make_shared<int>(10);
    {
        std::shared_ptr<int> p2 = p1;
        std::cout << "Count: " << p1.use_count() << std::endl;  // 2
    }
    std::cout << "Count: " << p1.use_count() << std::endl;  // 1
}

第四章：weak_ptr

weak_ptr 是一种不控制对象生命周期的智能指针，它指向 shared_ptr 管理的对象，但不增加引用计数。

4.1 为什么需要 weak_ptr？

解决循环引用问题：

class A {
public:
    std::shared_ptr<A> partner;
    ~A() { std::cout << "A destroyed" << std::endl; }
};

// 循环引用导致内存泄漏！
void circularReference() {
    auto a1 = std::make_shared<A>();
    auto a2 = std::make_shared<A>();
    a1->partner = a2;
    a2->partner = a1;
}

4.2 使用 weak_ptr 解决循环引用

class B {
public:
    std::weak_ptr<B> partner;  // 使用 weak_ptr
    ~B() { std::cout << "B destroyed" << std::endl; }
};

void noLeak() {
    auto b1 = std::make_shared<B>();
    auto b2 = std::make_shared<B>();
    b1->partner = b2;
    b2->partner = b1;
}

总结

智能指针是 C++ 中管理动态内存的重要工具：

1. unique_ptr：
   - 独占所有权
   - 轻量级，无额外开销
   - 支持移动语义

2. shared_ptr：
   - 共享所有权
   - 引用计数管理
   - 线程安全

3. weak_ptr：
   - 不控制对象生命周期
   - 用于打破循环引用

使用智能指针的原则：
- 优先使用 unique_ptr，只有在需要共享时才使用 shared_ptr
- 避免使用裸指针，除非必要
    """.trimIndent(),
    
    private val csharpArticleContent = """
C# ASP.NET Core Web API

第一章：ASP.NET Core 简介

ASP.NET Core 是一个跨平台、高性能、开源的框架，用于构建现代的、基于云的 Internet 连接应用程序。Web API 是 ASP.NET Core 的一个重要组件，用于构建 RESTful 服务。

1.1 为什么选择 ASP.NET Core Web API？

- 跨平台：支持 Windows、Linux、macOS
- 高性能：经过优化的运行时
- 统一编程模型：MVC 和 Web API 合并
- 依赖注入内置支持
- 可测试性强

第二章：创建第一个 Web API

2.1 使用命令行创建项目

dotnet new webapi -n TodoApi
cd TodoApi

2.2 Program.cs 详解

var builder = WebApplication.CreateBuilder(args);

// 添加服务到容器
builder.Services.AddControllers();
builder.Services.AddEndpointsApiExplorer();
builder.Services.AddSwaggerGen();

var app = builder.Build();

// 配置 HTTP 请求管道
if (app.Environment.IsDevelopment())
{
    app.UseSwagger();
    app.UseSwaggerUI();
}

app.UseHttpsRedirection();
app.UseAuthorization();
app.MapControllers();
app.Run();

第三章：模型和控制器

3.1 创建模型

namespace TodoApi.Models;

public class TodoItem
{
    public long Id { get; set; }
    public string? Name { get; set; }
    public bool IsComplete { get; set; }
}

3.2 创建控制器

using Microsoft.AspNetCore.Mvc;
using TodoApi.Models;

namespace TodoApi.Controllers;

[Route("api/[controller]")]
[ApiController]
public class TodoItemsController : ControllerBase
{
    // GET: api/TodoItems
    [HttpGet]
    public ActionResult<IEnumerable<TodoItem>> GetTodoItems()
    {
        // 返回待办事项列表
        return Ok();
    }

    // GET: api/TodoItems/5
    [HttpGet("{id}")]
    public ActionResult<TodoItem> GetTodoItem(long id)
    {
        // 返回单个待办事项
        return Ok();
    }

    // POST: api/TodoItems
    [HttpPost]
    public ActionResult<TodoItem> PostTodoItem(TodoItem todoItem)
    {
        // 创建新的待办事项
        return CreatedAtAction(nameof(GetTodoItem), new { id = todoItem.Id }, todoItem);
    }

    // PUT: api/TodoItems/5
    [HttpPut("{id}")]
    public IActionResult PutTodoItem(long id, TodoItem todoItem)
    {
        // 更新待办事项
        return NoContent();
    }

    // DELETE: api/TodoItems/5
    [HttpDelete("{id}")]
    public IActionResult DeleteTodoItem(long id)
    {
        // 删除待办事项
        return NoContent();
    }
}

第四章：路由和 HTTP 方法

4.1 路由说明

[Route("api/[controller]")]
// [controller] 会被替换为控制器名称
// 所以实际路由是：api/TodoItems

// HTTP 方法特性
[HttpGet]      // GET api/TodoItems
[HttpGet("{id}")]  // GET api/TodoItems/5
[HttpPost]     // POST api/TodoItems
[HttpPut("{id}")]  // PUT api/TodoItems/5
[HttpDelete("{id}")]  // DELETE api/TodoItems/5

第五章：依赖注入

5.1 服务注册

// Program.cs
builder.Services.AddScoped<ITodoService, TodoService>();
builder.Services.AddSingleton<ILogger, Logger>();
builder.Services.AddTransient<IEmailService, EmailService>();

// 服务生命周期：
// - Transient：每次请求都创建新实例
// - Scoped：每个请求创建一个实例
// - Singleton：应用程序生命周期内只有一个实例

5.2 构造函数注入

public class TodoItemsController : ControllerBase
{
    private readonly ITodoService _todoService;
    private readonly ILogger<TodoItemsController> _logger;

    public TodoItemsController(
        ITodoService todoService,
        ILogger<TodoItemsController> logger)
    {
        _todoService = todoService;
        _logger = logger;
    }
}

总结

ASP.NET Core Web API 是构建 RESTful 服务的强大框架：

1. 项目结构：
   - Controllers：处理 HTTP 请求
   - Models：数据模型
   - Program.cs：应用入口和配置

2. 核心概念：
   - 路由：定义 URL 模式
   - 模型绑定：自动解析请求数据
   - 依赖注入：管理服务生命周期

3. 最佳实践：
   - 使用异步操作提高性能
   - 实现全局异常处理
   - 添加 API 文档（Swagger）
    """.trimIndent(),
    
    private val goArticleContent = """
Go 并发编程指南

第一章：Go 并发简介

Go 语言在设计之初就将并发编程作为核心特性。Go 的并发模型基于 Communicating Sequential Processes（CSP）理论，通过 goroutine 和 channel 实现简洁而强大的并发编程。

1.1 为什么选择 Go 进行并发编程？

- 轻量级：goroutine 初始栈只有 2KB，可动态增长
- 简洁语法：go 关键字启动协程
- 内置支持：channel、select、sync 包
- 高效调度：M:N 调度模型
- 无需回调地狱：同步代码风格编写异步逻辑

第二章：Goroutine

Goroutine 是 Go 中并发执行的最小单位，由 Go 运行时调度。

2.1 启动 Goroutine

package main

import (
    "fmt"
    "time"
)

func sayHello() {
    fmt.Println("Hello from goroutine")
}

func main() {
    // 使用 go 关键字启动 goroutine
    go sayHello()
    
    // 或者使用匿名函数
    go func(msg string) {
        fmt.Println(msg)
    }("Hello from anonymous")
    
    time.Sleep(time.Second)
    fmt.Println("Main function done")
}

2.2 Goroutine 与线程的区别

| 特性 | Goroutine | 线程 |
|------|----------|------|
| 栈大小 | 初始 2KB，动态增长 | 固定 MB 级别 |
| 创建销毁 | 轻量级，用户态 | 重量级，内核态 |
| 数量 | 轻松支持十万级 | 千级就有压力 |

第三章：Channel

Channel 是 Go 中用于 goroutine 之间通信的原语。

3.1 基本用法

// 创建 channel
ch := make(chan int)          // 无缓冲 channel
chBuffered := make(chan int, 5)  // 带缓冲 channel

// 发送数据
ch <- 42

// 接收数据
value := <-ch

// 关闭 channel
close(ch)

// 检查 channel 是否关闭
value, ok := <-ch
if !ok {
    fmt.Println("Channel is closed")
}

3.2 Range 和 Close

// 使用 range 遍历 channel
func main() {
    ch := make(chan int, 5)
    
    go func() {
        for i := 0; i < 5; i++ {
            ch <- i
        }
        close(ch)
    }()
    
    for num := range ch {
        fmt.Println(num)
    }
}

第四章：Select 语句

select 语句用于同时等待多个 channel 操作。

4.1 基本用法

select {
case value := <-ch1:
    fmt.Println("From ch1:", value)
case value := <-ch2:
    fmt.Println("From ch2:", value)
case ch3 <- 42:
    fmt.Println("Sent to ch3")
default:
    fmt.Println("No communication ready")
}

4.2 超时处理

func main() {
    ch := make(chan int)
    
    go func() {
        time.Sleep(2 * time.Second)
        ch <- 42
    }()
    
    select {
    case value := <-ch:
        fmt.Println("Received:", value)
    case <-time.After(1 * time.Second):
        fmt.Println("Timeout!")
    }
}

第五章：Sync 包

sync 包提供了传统的同步原语。

5.1 WaitGroup

// WaitGroup 用于等待一组 goroutine 完成
func main() {
    var wg sync.WaitGroup
    jobs := []string{"job1", "job2", "job3"}
    
    for _, job := range jobs {
        wg.Add(1)
        
        go func(j string) {
            defer wg.Done()
            fmt.Println("Processing:", j)
            time.Sleep(time.Second)
        }(job)
    }
    
    wg.Wait()
    fmt.Println("All jobs done")
}

5.2 Mutex

// 互斥锁用于保护共享资源
type Counter struct {
    mu    sync.Mutex
    value int
}

func (c *Counter) Increment() {
    c.mu.Lock()
    defer c.mu.Unlock()
    c.value++
}

func (c *Counter) Value() int {
    c.mu.Lock()
    defer c.mu.Unlock()
    return c.value
}

总结

Go 并发编程的核心概念：

1. Goroutine：
   - 轻量级并发执行单元
   - 使用 go 关键字启动
   - 由 Go 运行时调度

2. Channel：
   - goroutine 之间的通信机制
   - 支持同步和异步通信

3. Select：
   - 多路复用多个 channel
   - 支持超时和非阻塞操作

4. Sync 包：
   - WaitGroup：等待一组 goroutine
   - Mutex：互斥锁
   - Once：只执行一次
    """.trimIndent(),
    
    private val swiftArticleContent = """
SwiftUI 入门教程

第一章：SwiftUI 简介

SwiftUI 是 Apple 在 2019 年推出的声明式 UI 框架，用于构建 iOS、macOS、watchOS 和 tvOS 应用。与传统的 UIKit 相比，SwiftUI 采用了全新的编程范式，让界面开发更加简洁高效。

1.1 SwiftUI 的优势

- 声明式语法：描述界面应该是什么样子，而不是如何构建
- 代码量少：相比 UIKit，相同功能代码量减少约 70%
- 实时预览：Xcode 预览画布实时显示界面效果
- 跨平台：一套代码适配所有 Apple 平台
- 自动布局：内置强大的布局系统

第二章：基础组件

2.1 Text 文本

import SwiftUI

struct ContentView: View {
    var body: some View {
        Text("Hello, SwiftUI!")
            .font(.largeTitle)
            .fontWeight(.bold)
            .foregroundColor(.blue)
            .padding()
    }
}

// 文本样式
Text("Styled Text")
    .font(.system(size: 24, weight: .medium, design: .rounded))
    .foregroundColor(.orange)
    .italic()
    .underline()
    .strikethrough()
    .lineLimit(2)
    .multilineTextAlignment(.center)

2.2 Image 图片

// 系统图标
Image(systemName: "star.fill")
    .font(.largeTitle)
    .foregroundColor(.yellow)

// 资源图片
Image("logo")
    .resizable()
    .aspectRatio(contentMode: .fit)
    .frame(width: 200, height: 100)
    .clipped()
    .cornerRadius(10)

2.3 Button 按钮

// 基本按钮
Button("Click Me") {
    print("Button tapped")
}

// 自定义按钮样式
Button {
    print("Tapped")
} label: {
    Text("Custom Button")
        .font(.headline)
        .foregroundColor(.white)
        .padding()
        .background(Color.blue)
        .cornerRadius(10)
}

// 按钮角色
Button("Delete", role: .destructive) {
    print("Deleting...")
}

Button("Cancel", role: .cancel) {
    print("Cancelled")
}

第三章：布局系统

3.1 基础容器

// VStack：垂直排列
VStack(alignment: .center, spacing: 20) {
    Text("Top")
    Text("Middle")
    Text("Bottom")
}
.padding()

// HStack：水平排列
HStack(alignment: .firstTextBaseline, spacing: 10) {
    Image(systemName: "star")
    Text("Title")
    Spacer()
    Image(systemName: "chevron.right")
}
.padding()

// ZStack：层叠排列
ZStack {
    Color.blue
        .frame(width: 200, height: 200)
    
    Text("Foreground")
        .foregroundColor(.white)
        .font(.title)
}

3.2 Spacer 和 Padding

// Spacer：填充可用空间
HStack {
    Text("Left")
    Spacer()
    Text("Right")
}

// padding：内边距
Text("Padded")
    .padding()
    .padding(10)
    .padding(.leading, 20)

第四章：状态管理

4.1 @State

// @State 用于存储视图的本地状态
struct CounterView: View {
    @State private var count = 0
    
    var body: some View {
        VStack {
            Text("Count: \(count)")
                .font(.largeTitle)
            
            Button("Increment") {
                count += 1
            }
        }
    }
}

4.2 @Binding

// @Binding 用于在视图之间传递状态
struct ChildView: View {
    @Binding var value: Int
    
    var body: some View {
        Button("Add 10") {
            value += 10
        }
    }
}

struct ParentView: View {
    @State private var count = 0
    
    var body: some View {
        VStack {
            Text("Count: \(count)")
            ChildView(value: $count)
        }
    }
}

4.3 @StateObject 和 @ObservedObject

// 对于外部数据模型
class ViewModel: ObservableObject {
    @Published var items = [String]()
    
    func addItem(_ item: String) {
        items.append(item)
    }
}

struct ContentView: View {
    @StateObject private var viewModel = ViewModel()
    
    var body: some View {
        VStack {
            ForEach(viewModel.items, id: \.self) { item in
                Text(item)
            }
            
            Button("Add Item") {
                viewModel.addItem("New Item")
            }
        }
    }
}

第五章：导航

5.1 NavigationStack

// 使用 NavigationStack 进行导航
struct HomeView: View {
    var body: some View {
        NavigationStack {
            List {
                NavigationLink("Go to Detail") {
                    DetailView()
                }
            }
            .navigationTitle("Home")
        }
    }
}

struct DetailView: View {
    var body: some View {
        Text("Detail View")
            .navigationTitle("Detail")
    }
}

总结

SwiftUI 是构建 Apple 平台界面的现代框架：

1. 核心组件：
   - Text：显示文本
   - Image：显示图片
   - Button：处理用户交互

2. 布局系统：
   - VStack/HStack/ZStack：容器视图
   - Spacer：填充空间
   - padding：内边距

3. 状态管理：
   - @State：本地状态
   - @Binding：状态绑定
   - @StateObject/@ObservedObject：外部数据模型

4. 导航：
   - NavigationStack：导航堆栈
   - NavigationLink：导航链接

掌握 SwiftUI 是现代 iOS 开发者的必备技能。
    """.trimIndent()
)

