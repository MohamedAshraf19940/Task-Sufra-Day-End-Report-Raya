# sufra-report · Week 4 Weekly Task

Sufra's end-of-day report: read the app's orders export, skip the bad and repeated lines, and report revenue, customers, the biggest orders and the open orders. The full steps and the expected output are in the task handout (PDF) on the LMS.

## Run it

- IntelliJ IDEA: File > Open > this folder (the one with `pom.xml`). IntelliJ ships its own Maven: use the Maven tool window, Lifecycle > test.
- Terminal with Maven installed: `mvn test`

On the starter, Maven compiles the project and the three tests in `GivenTest` fail. That is expected: you make them pass in Steps 2 to 5.

Run the report with the green arrow next to `main()` in `App.java`.

## What you change

| File | Step |
|---|---|
| `Customer.java` | 2: `equals()` and `hashCode()` |
| `Order.java` | 3: the checks, the delivery fee and the total; 5: `BIGGEST_FIRST` |
| `OrderParser.java` | 4 |
| `DayEndReport.java` | 4 and 5 |
| `Lists.java` | 5 |
| `src/test/java/...` | 6: your own tests, next to `GivenTest` |

Do not change `SampleData.java`, `App.java`, `Zone.java`, `Status.java`, `Money.java` or `CustomerCount.java`.

Money is always a `long` number of piastres (EGP 1 = 100 piastres). No `double`.
