package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.RemovableContainer;

/** Interface: Sequence con supporto alla rimozione di un dato tramite posizione. */
public interface RemovableAtSequence<T extends RemovableAtSequence<T,Data>, Data> extends Sequence<T,Data>,RemovableContainer<T,Data>{
  // Must extend Sequence and RemovableContainer.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of RemovableAtSequence                         */
  /* ************************************************************************ */

  default void RemoveAt(Natural indx) {
    AtNRemove(indx);
  }

  Data AtNRemove(Natural indx);

  default void RemoveFirst() {
    RemoveAt(Natural.ZERO);
  }

  default Data FirstNRemove() {
    return AtNRemove(Natural.ZERO);
  }

  default void RemoveLast() {
    if (IsEmpty()) {
      throw new IndexOutOfBoundsException("The sequence is empty");
    }
    RemoveAt(Size().Decrement());
  }

  default Data LastNRemove() {
    if (IsEmpty()) {
      throw new IndexOutOfBoundsException("The sequence is empty");
    }
    return AtNRemove(Size().Decrement());
  }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableContainer               */
  /* ************************************************************************ */
  @Override 
  default boolean Remove(Data dat) {
    Natural indx = Search(dat);
    if (indx == null) {
      return false;
    }
    RemoveAt(indx);
    return true;
  }
}
