package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.IterableContainer;
import apsd.interfaces.containers.iterators.ForwardIterator;

/** Interface: IterableContainer con supporto alla lettura e ricerca tramite posizione. */
public interface Sequence<T extends Sequence<T,Data>, Data> extends IterableContainer<T,Data> {
  // Must extend IterableContainer.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of Sequence                                    */
  /* ************************************************************************ */

  default Data GetAt(Natural num) {
    long indx = ExcIfOutOfBound(num);
    ForwardIterator<Data> fit = FIterator();
    fit.Next(indx);
    return fit.GetCurrent();
  }

  default Data GetFirst() {
    return GetAt(Natural.ZERO);
  }

  default Data GetLast() {
    if (IsEmpty()) {
      throw new IndexOutOfBoundsException("The sequence is empty");
    }
    return GetAt(Size().Decrement());
  }

  default Natural Search(Data dat) {
    Box<Natural> indx = new Box<>(Natural.ZERO);
    boolean found = TraverseForward(cur -> {
      if((cur == null && dat == null) || (cur != null && cur.equals(dat))) {
        return true;
      }
      indx.Set(indx.Get().Increment());
      return false;
    });
    return found ? indx.Get() : null;
  }

  default boolean IsInBound(Natural num) {
    if (num == null) {
      throw new NullPointerException("Natural cannot be null");
    }
    return num.ToLong() < Size().ToLong();
  }

  default long ExcIfOutOfBound(Natural num) {
    if(!IsInBound(num)) {
      throw new IndexOutOfBoundsException("Index out of bounds: " + num);
    }
    return num.ToLong();
  }

  default boolean IsEqual(Sequence<?,Data> seq) {
    if (seq == null) {
      return false;
    }
    if (seq == this) {
    return true;
    }
    if (Size().compareTo(seq.Size()) != 0) {
    return false;
    }
    ForwardIterator<Data> fit = seq.FIterator();
    return !TraverseForward(d1 -> {
      Data d2 = fit.DataNNext();
      return !((d1 == null && d2 == null) || (d1 != null && d1.equals(d2)));
    });
  }

  T SubSequence(Natural from, Natural to);

}
