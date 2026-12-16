package apsd.interfaces.containers.base.ordered;

import apsd.interfaces.containers.base.RemovableContainer;

/** Interface: OrderedContainer & RemovableContainer. */
public interface OrderedRemovableContainer<T extends OrderedRemovableContainer<T, Data>, Data extends Comparable<Data>> extends OrderedContainer<T, Data>, RemovableContainer<T, Data> {
  // Must extend OrderedContainer and RemovableContainer.
  // T must have a recursive bound.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Specific member functions of OrderedRemovableContainer                   */
  /* ************************************************************************ */
  default void RemoveMin() { }

  default Data MinNRemove() { }

  default void RemoveMax() { }
  
  default Data MaxNRemove() { }

  default void RemovePredecessor(Data dat) { }

  default Data PredecessorNRemove(Data dat) { }
  
  default void RemoveSuccessor(Data dat) { }

  default Data SuccessorNRemove(Data dat) { }

}
