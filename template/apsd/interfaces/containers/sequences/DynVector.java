package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ResizableContainer;

public interface DynVector<T extends DynVector<T,Data>, Data> extends ResizableContainer<T>,InsertableAtSequence<T,Data>,RemovableAtSequence<T,Data>,Vector<T,Data>{
  // Must extend ResizableContainer, InsertableAtSequence, RemovableAtSequence, and Vector.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Override specific member functions from InsertableAtSequence             */
  /* ************************************************************************ */
  @Override
  default void InsertAt(Data dat,Natural indx) {
    if (indx == null) {
      throw new NullPointerException("Natural cannot be null");
    }
    long pos = indx.ToLong();
    long size = Size().ToLong();
    if (pos > size) {
      throw new IndexOutOfBoundsException("Index out of bounds: " + pos);
    }
    Expand();
    if (pos < size) {
      ShiftRight(indx);
    }
    SetAt(dat, indx);
  }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableAtSequence              */
  /* ************************************************************************ */
  @Override 
  default Data AtNRemove(Natural indx) {
    long pos = ExcIfOutOfBound(indx);
    Data removed = GetAt(indx);
    long lastPos = Size().ToLong() - 1L;
    if (pos < lastPos) {
      ShiftLeft(Natural.Of(pos + 1L));
    } else {
      SetAt(null, indx);
    }
    Reduce();
    return removed;
    
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */
  @Override 
  Natural Size();

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */
  @Override   
  default T SubSequence(Natural from,Natural to) {
    long start = ExcIfOutOfBound(from);
    long end = ExcIfOutOfBound(to);
    if(start > end) {
      throw new IllegalArgumentException("From index cannot be greater than to index!");
    }
    long len = end - start + 1L;
    T sub = Empty();
    sub.Realloc(Natural.Of(len));
    for (long i = 0L; i < len; i++) {
      sub.SetAt(GetAt(Natural.Of(start + i)), Natural.Of(i));
    }
    return sub;
  }

}
