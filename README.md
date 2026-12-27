# 性能对比

执行Jmh类

# 结果（测试结果会有波动）

具体可以自己进行测试

## Throughput (越大越好)

# JMH 基准测试结果对比

> 模式：`thrpt`（吞吐量，单位 ops/ms，越大越好）｜`Cnt = 10`

## 原始数据

| Benchmark | Mode | Cnt | Score | Error | Units |
|---|---|---|---|---|---|
| FlexJmhTest.getById | thrpt | 10 | 58.867 | ± 1.198 | ops/ms |
| FlexJmhTest.join | thrpt | 10 | 18.490 | ± 0.445 | ops/ms |
| FlexJmhTest.list | thrpt | 10 | 25.057 | ± 0.531 | ops/ms |
| FlexJmhTest.list300 | thrpt | 10 | 2.539 | ± 0.059 | ops/ms |
| FlexJmhTest.paging | thrpt | 10 | 1.149 | ± 0.080 | ops/ms |
| PlusJmhTest.getById | thrpt | 10 | 57.414 | ± 2.394 | ops/ms |
| PlusJmhTest.join | thrpt | 10 | 22.353 | ± 0.317 | ops/ms |
| PlusJmhTest.list | thrpt | 10 | 26.229 | ± 0.899 | ops/ms |
| PlusJmhTest.list300 | thrpt | 10 | 5.569 | ± 0.086 | ops/ms |
| PlusJmhTest.paging | thrpt | 10 | 1.074 | ± 0.034 | ops/ms |
| XbatisJmhTest.getById | thrpt | 10 | 61.763 | ± 1.369 | ops/ms |
| XbatisJmhTest.join | thrpt | 10 | 25.342 | ± 0.342 | ops/ms |
| XbatisJmhTest.list | thrpt | 10 | 33.752 | ± 1.207 | ops/ms |
| XbatisJmhTest.list300 | thrpt | 10 | 5.398 | ± 0.237 | ops/ms |
| XbatisJmhTest.paging | thrpt | 10 | 1.173 | ± 0.011 | ops/ms |

## 场景对比

| 场景 | Flex | Plus | Xbatis | 胜出 |
|---|---|---|---|---|
| getById | 58.867 | 57.414 | **61.763** | Xbatis |
| join | 18.490 | 22.353 | **25.342** | Xbatis |
| list | 25.057 | 26.229 | **33.752** | Xbatis |
| list300 | 2.539 | **5.569** | 5.398 | Plus（微弱） |
| paging | 1.149 | 1.074 | **1.173** | Xbatis（与 Flex 接近） |

## 关键观察

- **Xbatis 在 4/5 场景领先**。`list` 优势最明显：33.752 vs Plus 26.229（约 +29%）、vs Flex 25.057（约 +35%）。
- **`join` 场景**：Xbatis 25.342，比 Plus 高约 13%，比 Flex 高约 37%。
- **`list300`**：Plus 与 Xbatis 几乎持平（5.569 vs 5.398，误差范围内）；Flex 仅 2.539，不到前两者一半，存在明显批量瓶颈。
- **`paging`**：三者都在 1.07–1.17 ops/ms，误差区间重叠，无显著差异。
- **`getById`**：三者 57–62 ops/ms，同一量级，Xbatis 略高但优势有限。

## 解读注意

- 所有 `Cnt = 10`，样本量偏小；部分场景误差区间有重叠（如 `getById` 的 Plus ±2.394、Flex ±1.198），**getById 的排名不宜过度解读**。
- `list300` 和 `paging` 绝对吞吐远低于其他场景，符合预期（数据量大、分页涉及额外计算）。
- 建议增大 `Cnt`（如 20–30）并确认 warmup 充分后再下最终结论。

## AverageTime (越小越好)

| Benchmark | Flex          | Plus              | Xbatis            |
|-----------|---------------|-------------------|-------------------|
| getById   | 0.063 ± 0.004 | 0.067 ± 0.005     | 0.063 ± 0.005     |
| join      | 0.214 ± 0.014 | 0.179 ± 0.008     | **0.156 ± 0.012** |
| list      | 0.146 ± 0.004 | 0.152 ± 0.006     | **0.123 ± 0.004** |
| list300   | 1.433 ± 0.087 | **0.689 ± 0.031** | 0.740 ± 0.033     |
| paging    | 3.375 ± 0.215 | 3.524 ± 0.378     | **3.226 ± 0.098** |