package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.InsertableContainer;

/** Interface: Sequence con supporto all'inserimento di un dato tramite posizione. */
public interface InsertableAtSequence<T extends InsertableAtSequence<T,Data>, Data> extends Sequence<T,Data>,InsertableContainer<T,Data>{
  // Must extend Sequence and InsertableContainer.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of InsertableAtSequence                        */
  /* ************************************************************************ */

  void InsertAt(Data dat,Natural indx);

  default void InsertFirst(Data dat) {
    InsertAt(dat, Natural.ZERO);
  }

  default void InsertLast(Data dat) {
    InsertAt(dat,Size());
  }

  /* ************************************************************************ */
  /* Override specific member functions from InsertableContainer              */
  /* ************************************************************************ */
  @Override
  default boolean Insert(Data dat) {
    InsertLast(dat);
    return true;
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */
  @Override 
  default T SubSequence(Natural from,Natural to) {
    long start = ExcIfOutOfBound(from);
    long end = ExcIfOutOfBound(to);
    if (start > end) {
      throw new IllegalArgumentException("Invalid range: from (" + start + ") > to (" + end + ")");
    }
    T sub = Empty();
    for (long i = start; i <= end; i++) {
      sub.InsertLast(GetAt(Natural.Of(i)));
    }
    return sub;
  }
}
