# Treasure Hunt

A Java map-search program. It starts at S and uses depth-first search to find reachable treasure while avoiding X walls.

## Run

With JDK 17 or newer, run from this folder:

```text
mkdir build
javac -encoding UTF-8 -d build src/*.java
java -cp build TreasureHunt
```

The sample maps are in `src/Input.txt`. The first line is a map count (1-10). Each map has a `rows columns` line followed by exact-width rows. Use spaces for open cells and T for treasure.

An alternative file can be passed after `TreasureHunt`. Results use one-based coordinates and include search time. The search finds reachable treasure; it does not calculate a shortest path. Recursive search is intended for small maps.
