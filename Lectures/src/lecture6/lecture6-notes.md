## Accumulator methods
The lecture emphasizes that when writing methods on recursive data (like ancestry trees), you often need helper methods for two main reasons:

- To treat the root case differently from all the recursive cases
(e.g., count() excludes self, but recursive calls need to include self → solved with countHelp()).
- To pass extra information that the current object doesn’t have
(e.g., passing a child’s yob to parents in wellFormedHelp() so they can compare ages — this is the accumulator pattern).

When the straightforward recursive approach doesn’t quite work, or you want to access a field in the next recursive call, introduce a helper method (and possibly an accumulator) to handle the difference between the initial call and all the recursive ones.