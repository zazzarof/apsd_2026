package apsd.interfaces.containers.sequences.ordered;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ordered.SortedIterableContainer;

/** Interface: OrderedSequence & SortedIterableContainer. */
public interface SortedSequence<T extends SortedSequence<T, Data>, Data extends Comparable<Data>> extends OrderedSequence<T, Data>, SortedIterableContainer<T, Data> {
  // Must extend OrderedSequence and SortedIterableContainer.
  // T must have a recursive bound.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Override specific member functions from MembershipContainer              */
  /* ************************************************************************ */
  @Override
  default boolean Exists(Data dat) {}

  /* ************************************************************************ */
  /* Override specific member functions from OrderedContainer                 */
  /* ************************************************************************ */
  @Override
  default Data Min() {}

  @Override
  default Data Max() {}

  @Override
  default Data Predecessor(Data dat) {}

  @Override
  default Data Successor(Data dat) {}

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */
  @Override
  default Natural Search(Data dat) { }

  /* ************************************************************************ */
  /* Override specific member functions from OrderedSequence                  */
  /* ************************************************************************ */
  @Override
  default Natural SearchPredecessor(Data dat) {}

  @Override
  default Natural SearchSuccessor(Data dat) {}
}
