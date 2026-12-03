package apsd.interfaces.containers.iterators;

import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Predicate;

/** Interface: Iteratore in avanti. */
public interface ForwardIterator<Data> extends Iterator<Data> {
  // Must extend Iterator.

  /* ************************************************************************ */
  /* Specific member functions of ForwardIterator                             */
  /* ************************************************************************ */

  default void Next() {
    DataNNext();
  }

  default void Next(long steps) {
    for (;steps > 0; --steps, Next()) {}
  }

  default void Next(Natural steps) {
    if (steps == null) {
      throw new NullPointerException("Natural cannot be null");
    }
    Next(steps.ToLong());
  }

  Data DataNNext();

  default boolean ForEachForward(Predicate<Data> pred) {
    if(pred != null) {
      while(IsValid()) {
        if(pred.Apply(DataNNext())) {
          return true;
        }
      }
    }
    return false;
  }
}
