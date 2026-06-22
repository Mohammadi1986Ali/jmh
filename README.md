# JMH Benchmark Examples

A small Java project for experimenting with the [Java Microbenchmark Harness (JMH)](https://openjdk.org/projects/code-tools/jmh/). It includes an executable benchmark runner and several examples that demonstrate common microbenchmark patterns, including returning a computed value, consuming a value with a `Blackhole`, and avoiding constant folding with benchmark state.

## Included benchmarks

The examples in `BenchmarkCase` use average execution time measured in nanoseconds, with one warmup iteration, one measurement iteration, and one fork.

- `doNothing` and `objectCreation` provide simple method bodies for experimentation.
- `returnObject` returns a newly allocated object to JMH.
- `blackHole` sends a newly allocated object to a JMH `Blackhole`.
- `foldedLog` calculates `Math.log` from a constant local value.
- `log` reads its input from benchmark state before calculating `Math.log`.

## Project structure

```text
src/main/java/com/nexora/software/jmh/
|-- Application.java             # JMH command-line entry point
`-- util/BenchmarkCase.java      # Example benchmarks
src/main/resources/logback.xml   # Console and rolling-file logging
src/test/java/                    # JUnit tests
```
## Measurement note

The sample benchmark methods currently log every invocation. Logging usually dominates very small operations and can substantially distort their measured cost. Remove or disable per-invocation logging before using these examples for meaningful performance comparisons.
