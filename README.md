# Java Sorting Algorithms

Colección de algoritmos de ordenamiento clásicos implementados en Java, con benchmark comparativo.

## Algoritmos incluidos

| Algoritmo      | Mejor caso | Caso medio | Peor caso | Espacio |
|----------------|-----------|------------|-----------|---------|
| Bubble Sort    | O(n)      | O(n²)      | O(n²)     | O(1)    |
| Insertion Sort | O(n)      | O(n²)      | O(n²)     | O(1)    |
| Merge Sort     | O(n log n)| O(n log n) | O(n log n)| O(n)    |
| Quick Sort     | O(n log n)| O(n log n) | O(n²)     | O(log n)|

## Estructura

```
src/main/java/com/sorting/
├── BubbleSort.java
├── InsertionSort.java
├── MergeSort.java
├── QuickSort.java
└── SortingBenchmark.java   ← runner comparativo
```

## Compilar y ejecutar

```bash
# Compilar todos los archivos
javac src/main/java/com/sorting/*.java -d out/

# Ejecutar el benchmark
java -cp out com.sorting.SortingBenchmark

# Ejecutar un algoritmo individual (ejemplo)
java -cp out com.sorting.MergeSort
```

## Resultado esperado del benchmark

```
=== Sorting Algorithms Benchmark (10000 elements) ===

Bubble Sort          →   ~80.000 ms
Insertion Sort       →   ~15.000 ms
Merge Sort           →    ~2.000 ms
Quick Sort           →    ~1.500 ms
Arrays.sort          →    ~1.000 ms
```

## Generado por

Orquestador IA Dev/Ops — CodeAgent  
Proyecto de prueba de integración.
