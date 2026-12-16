package apsd.interfaces.containers.sequences.ordered;

import apsd.classes.utilities.Natural;

/** Interface: RemovableAtSequence & OrderedSequence. */
public interface SortedRemovableAtSequence<T extends SortedRemovableAtSequence<T, Data>, Data extends Comparable<Data>> extends SortedSequence<T, Data>, OrderedRemovableAtSequence<T, Data> {
  // Must extend SortedSequence and OrderedRemovableAtSequence.
  // T must have a recursive bound.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Override specific member functions from OrderedRemovableContainer        */
  /* ************************************************************************ */
  @Override
  default Data MinNRemove() {}

  @Override
  default Data MaxNRemove() {}
  
  @Override
  default Data PredecessorNRemove(Data dat) {}

  @Override
  default Data SuccessorNRemove(Data dat) {}
}
