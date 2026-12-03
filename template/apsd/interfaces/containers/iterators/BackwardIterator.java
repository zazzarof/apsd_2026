package apsd.interfaces.containers.iterators;

import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Predicate;

/** Interface: Iteratore all'indietro. */
public interface BackwardIterator<Data> extends Iterator<Data> {
  // Must extend Iterator.

  /* ************************************************************************ */
  /* Specific member functions of BackwardIterator                            */
  /* ************************************************************************ */
  default void Prev() {
    DataNPrev();
  }

  default void Prev(long steps) {
    for(; steps > 0; --steps, Prev());
  }

  default void Prev(Natural steps) {
    if (steps == null) {
      throw new NullPointerException("Natural cannot be null");
    }
    Prev(steps.ToLong());
  }

  Data DataNPrev();

  default boolean ForEachBackward(Predicate<Data> pred) {
    if(pred != null) {
      while(IsValid()) {
        if(pred.Apply(DataNPrev())) {
          return true;
        }
      }
    }
    return false;
  }
  
}
