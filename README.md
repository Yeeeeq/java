# BooklistSystem

小组作业

## License

依据AGPL-3.0开源

## Progress

| 流程                | 完成情况 |
|-------------------|------|
| 初始化仓库以及接口         | √    |
| 数据库设计             | √    |
| 持久层设计（Repository） | √    |
| 业务层设计（Service）    | √    |
| 控制器设计（Controller） | √    |
| 前端页面设计            | √    |
| 联合调试              | √    |

## Manual

### 项目结构

```txt
BooklistSystem
├─ ......
|
├─docs
|   └─sql
|       └─bs.sql
|
├─src
|  └─main
|     ├─java
|     |  └─club.redux
|     |      └─BooklistSystem
|     |          ├─controller
|     |          ├─dao
|     |          ├─entity
|     |          ├─service
|     |          ├─filter
|     |          └─util
|     └─resources
|         └─static
```

### 项目规范

#### 注意事项

+ 每次自己写代码之前记得先更新代码，避免冲突
+ 注意每次更新sql文件有没有变动，如果有变动，请重新导入sql文件
+ 在导入数据库之前请先分配`test`用户，具体请参考`src/main/resources/application.properties`文件

#### 命名

+ `Booklist`其中的L小写
+ 类型名：从属种类加自身类型`ServiceBook`
+ 类型名大驼峰`LogPrinter`
+ 变量名小驼峰`entityBooklist`
+ 数据库各项名统一使用小写加下划线`booklist_id`

#### 语法

+ 成员变量调用时一律加上this`this.id`
+ 所有的字段访问类型修饰符都要写明`private int id`、`public static final int id`
+ 不允许使用字段注入，使用构造函数注入

```java
/**
 * <p>构造函数注入</p>
 */
public class ServiceUser {

    private final RepositoryUser repositoryUser;

    @Autowired
    public ServiceUser(RepositoryUser repositoryUser) {
        this.repositoryUser = repositoryUser;
    }
}
```

#### 注释

> 每个类必须按照规范写注释  
> 可以参考本项目中util.LogPrinter这个类的注释  
> 输入`/**`然后回车可以自动生成注释模板

##### 类注释

```java
/**
 * <p>这是一个用于演示的类注释示例。</p>
 *
 * <p>该类提供了一些有用的功能，如计算平均值、查找最大值等。</p>
 *
 */
public class ExampleClass {
    // 类体...
}
```

##### 方法注释

```java
class example {
    /**
     * <p>计算给定整数数组的平均值，并指定是否排除数组中的最大值和最小值。</p>
     *
     * <p>如果数组为空，则返回0。</p>
     *
     * @param numbers 要计算平均值的整数数组。
     * @param excludeMax 是否在计算平均值时排除数组中的最大值。
     * @param excludeMin 是否在计算平均值时排除数组中的最小值。
     * @return 整数数组的平均值，或者在数组为空时返回0。
     * @throws IllegalArgumentException 如果输入的数组为null。
     */
    public double calculateAverage(int[] numbers, boolean excludeMax, boolean excludeMin) throws IllegalArgumentException {
        // 方法体...
    }
}
```

#### git

+ 提交信息主要使用中文，并描述清楚本次提交的内容
+ 修改完成之后及时提交并推送

### 其他

#### LogPrinter

> 用于打印日志

```java
class example {
    void test() {
        LogPrinter.Err.printLine("错误信息");
        LogPrinter.Err.printLine("标题", "错误信息");

        LogPrinter.Out.printLine("普通信息");
        LogPrinter.Out.printLine("标题", "普通信息");
    }
}
```

### 相关文档

[Bootstrap](https://v5.bootcss.com/docs/getting-started/introduction/)