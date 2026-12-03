package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.MutableIterableContainer;
import apsd.interfaces.containers.iterators.MutableForwardIterator;

/** Interface: Sequence & MutableIterableContainer con supporto alla scrittura tramite posizione. */
public interface MutableSequence<T extends MutableSequence<T,Data>, Data> extends Sequence<T,Data>,MutableIterableContainer<T,Data>{
  // Must extend Sequence and MutableIterableContainer.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of MutableSequence                             */
  /* ************************************************************************ */

  default void SetAt(Data dat,Natural indx) {
    GetNSetAt(dat, indx);
  }

  default Data GetNSetAt(Data dat, Natural indx) {
    long pos = ExcIfOutOfBound(indx);
    MutableForwardIterator<Data> fit = FIterator();
    fit.Next(pos);
    Data old = fit.GetCurrent();
    fit.SetCurrent(dat);
    return old;
  }

  default void SetFirst(Data dat) {
    SetAt(dat,Natural.ZERO);
  }

  default Data GetNSetFirst(Data dat) {
    return GetNSetAt(dat,Natural.ZERO);
  }

  default void SetLast(Data dat) {
    if (IsEmpty()) {
      throw new IndexOutOfBoundsException("The sequence is empty");
    }
    SetAt(dat,Size().Decrement());
  }

  default Data GetNSetLast(Data dat) {
    if (IsEmpty()) {
      throw new IndexOutOfBoundsException("The sequence is empty");
    }
    return GetNSetAt(dat,Size().Decrement());
  }

  default void Swap(Natural indx1,Natural indx2) {
    long first = ExcIfOutOfBound(indx1);
    long second = ExcIfOutOfBound(indx2);
    if (first == second) {
      return;
    }
    Data dat = GetNSetAt(GetAt(indx1), indx2);
    SetAt(dat,indx1);
  }
}
