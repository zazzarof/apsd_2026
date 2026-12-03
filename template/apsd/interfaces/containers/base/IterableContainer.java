package apsd.interfaces.containers.base;

import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.traits.Predicate;

/** Interface: TraversableContainer con supporto all'iterazione. */
public interface IterableContainer<T extends IterableContainer<T,Data>, Data> extends TraversableContainer<T,Data> {
  // Must extend TraversableContainer.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of IterableContainer                           */
  /* ************************************************************************ */
  ForwardIterator<Data> FIterator();

  BackwardIterator<Data> BIterator();

  /* ************************************************************************ */
  /* Override specific member functions from TraversableContainer             */
  /* ************************************************************************ */
  @Override 
  default boolean TraverseForward(Predicate<Data> pred) {
    if(pred == null) {
      return false;
    } 
    ForwardIterator<Data> fit = FIterator();   
    return fit != null && fit.ForEachForward(pred);
  }

  @Override 
  default boolean TraverseBackward(Predicate<Data> pred) {
        if(pred == null) {
      return false;
    } 
    BackwardIterator<Data> bit = BIterator();   
    return bit != null && bit.ForEachBackward(pred);
  }
}
