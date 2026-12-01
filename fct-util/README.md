# fct-util

FCT 的基础工具模块，提供框架运行所需的底层能力，无 GUI 依赖。

文案是我让AI写的，懒得洗文案。

## 工具类

- `Util`：反射实例化（`newInstance`）、UUID 哈希（`turn`）、条件匹配（`match` / `cond`）、空消费者

## 锁

- `Lock`：以 `nanoTime + currentTimeMillis` 唯一标识的锁对象，配合 `synchronized` 使用

## 标记与注解

- `ApiSign`：API 标记注解（`SignInterface` / `Dangerous` / `NotRecommended` / `InternalApi`）
- `Copyable`：浅拷贝接口
- `Initializable`：初始化生命周期接口（`initialize` / `dispose` / `isInit`）

## 函数式接口与异常

- `ListTask` / `Return` / `HasTraversalTasks`
- `CopyFailedException`
