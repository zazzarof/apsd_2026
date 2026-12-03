package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ReallocableContainer;

public interface Vector<T extends Vector<T,Data>, Data> extends ReallocableContainer<T>,MutableSequence<T,Data>{
  // Must extend ReallocableContainer and MutableSequence.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of Vector                                      */
  /* ************************************************************************ */

  default void ShiftLeft(Natural pos) {
    ShiftLeft(pos, Natural.ONE);
  }

  default void ShiftLeft(Natural pos,Natural num) {
    ExcIfOutOfBound(pos);
    ShiftLeft(pos, Size().Decrement(), num);
  }

  default void ShiftLeft(Natural srt, Natural end, Natural num) {
  if (num == null) {
    throw new NullPointerException("Natural cannot be null!");
  }
  long s = ExcIfOutOfBound(srt);
  long e = ExcIfOutOfBound(end);
  if (s > e) {
    throw new IllegalArgumentException("Start index cannot be greater than end index!");
  }

  long step = num.ToLong();
  if (step > 0L) {
    long w = Math.max(0L, s - step);
    long r = w + step;
    while (r <= e) {
      SetAt(GetAt(Natural.Of(r)), Natural.Of(w));
      w++;
      r++;
    }
    // azzera solo la parte dell'intervallo rimasta libera
    for (long i = Math.max(s, e - step + 1); i <= e; i++) {
      SetAt(null, Natural.Of(i));
    }
  }
}

  default void ShiftFirstLeft() {
    ShiftLeft(Natural.ZERO);
  }

  default void ShiftLastLeft() {
    if(IsEmpty()) {
      throw new IndexOutOfBoundsException("The vector is Empty");
    }
    ShiftLeft(Size().Decrement());
  }

  default void ShiftRight(Natural pos) {
    ShiftRight(pos, Natural.ONE);
  }

  default void ShiftRight(Natural pos,Natural num) {
    ExcIfOutOfBound(pos);
    ShiftRight(pos, Size().Decrement(), num);
  }
  
  default void ShiftRight(Natural srt, Natural end, Natural num) {
  if (num == null) {
    throw new NullPointerException("Natural cannot be null!");
  }
  long size = Size().ToLong();
  long s = ExcIfOutOfBound(srt);
  long e = ExcIfOutOfBound(end);
  if (s > e) {
    throw new IllegalArgumentException("Start index cannot be greater than end index!");
  }

  long step = num.ToLong();
  if (step > 0L) {
    // gli elementi con i + step >= size escono dal vettore e si perdono
    long last = Math.min(e, size - 1L - step);
    for (long i = last; i >= s; i--) {
      SetAt(GetAt(Natural.Of(i)), Natural.Of(i + step));
    }
    // azzera solo la parte dell'intervallo rimasta libera
    long clearEnd = (step <= e - s) ? s + step - 1L : e;
    for (long i = s; i <= clearEnd; i++) {
      SetAt(null, Natural.Of(i));
    }
  }
}

  default void ShiftFirstRight() {
    ShiftRight(Natural.ZERO);
  }

  default void ShiftLastRight() {
    if(IsEmpty()) {
      throw new IndexOutOfBoundsException("The vector is Empty");
    }
    ShiftRight(Size().Decrement());
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */
  @Override
  default Natural Size() {
    return Capacity();
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

  @Override
  default T SubSequence(Natural from, Natural to) {
    long  start = ExcIfOutOfBound(from);
    long end = ExcIfOutOfBound(to);
    if (start > end) { 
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
