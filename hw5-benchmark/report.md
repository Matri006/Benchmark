# Результат бенчмарк-тестов

## Сравнение способов вызова метода Student.name()

|       Benchmark       | Mode | Cnt | Score | Error  | Units |
|-----------------------|------|-----|-------|--------|-------|
| **Прямой вызов**      | avgt | 5   | 0,466 | 0,097  | ns/op |
| **Reflection**        | avgt | 5   | 5,762 | 0,826  | ns/op |
| **MethodHandles**     | avgt | 5   | 4,393 | 13,400 | ns/op |
| **LambdaMetafactory** | avgt | 5   | 2,387 | 0,063  | ns/op |

