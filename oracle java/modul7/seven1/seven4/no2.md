## Jawaban Nomor 2, 3, 6, 7, dan 8 (JF 7-4: Praktik)

### 2. Diagram UML Sederhana — Pohon (`Tree`) dan Huruf (`A`–`F`)

#### A. Hirarki `Tree`
* `Tree` (superclass)
  * `Hardwood` (`extends Tree`)
    * `Birch` (`extends Hardwood`)
    * `Ash` (`extends Hardwood`)
  * `Softwood` (`extends Tree`)
    * `Cedar` (`extends Softwood`)
    * `Pine` (`extends Softwood`)
      * `Red Pine` (`extends Pine`)[cite: 1]

```text
          +----------+
          |   Tree   |
          +----------+
           /        \
          /          \
+------------+    +------------+
|  Hardwood  |    |  Softwood  |
+------------+    +------------+
   /      \          /        \
  /        \        /          \
+-----+  +-----+ +-------+   +------+
|Birch|  | Ash | | Cedar |   | Pine |
+-----+  +-----+ +-------+   +------+
                                |
                           +----------+
                           | Red Pine |
                           +----------+