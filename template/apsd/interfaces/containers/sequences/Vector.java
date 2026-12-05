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
    ShiftLeft(pos, Size(), num);
  }

  default void ShiftLeft(Natural srt, Natural end, Natural num) {
    if (end == null || num == null) {
      throw new NullPointerException("Natural cannot be null!");
    }
    long size = Size().ToLong();
    long s = ExcIfOutOfBound(srt);
    long e = end.ToLong();              // end può valere size
    if (e > size) {
      throw new IndexOutOfBoundsException("End index out of bounds: " + e);
    }
    if (s > e) {
      throw new IllegalArgumentException("Start index cannot be greater than end index!");
    }
    long step = Math.min(num.ToLong(), size);
    for (long r = Math.max(s, step); r < e; r++) {
      SetAt(GetAt(Natural.Of(r)), Natural.Of(r - step));
    }
    for (long i = Math.max(s, e - step); i < e; i++) {
      SetAt(null, Natural.Of(i));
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
    ShiftRight(pos, Size(), num);
  }
  
  default void ShiftRight(Natural srt, Natural end, Natural num) {
    if (end == null || num == null) {
      throw new NullPointerException("Natural cannot be null!");
    }
    long size = Size().ToLong();
    long s = ExcIfOutOfBound(srt);
    long e = end.ToLong();
    if (e > size) {
      throw new IndexOutOfBoundsException("End index out of bounds: " + e);
    }
    if (s > e) {
      throw new IllegalArgumentException("Start index cannot be greater than end index!");
    }
    long step = Math.min(num.ToLong(), size);
    for (long i = Math.min(e - 1L, size - 1L - step); i >= s; i--) {
      SetAt(GetAt(Natural.Of(i)), Natural.Of(i + step));
    }
    for (long i = s; i < Math.min(e, s + step); i++) {
      SetAt(null, Natural.Of(i));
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
