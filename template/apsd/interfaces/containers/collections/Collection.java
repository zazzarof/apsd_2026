package apsd.interfaces.containers.collections;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ClearableContainer;
import apsd.interfaces.containers.base.InsertableContainer;
import apsd.interfaces.containers.base.IterableContainer;
import apsd.interfaces.containers.base.RemovableContainer;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.traits.Predicate;

public interface Collection<T extends Collection<T, Data>, Data> extends ClearableContainer<T>, InsertableContainer<T, Data>, RemovableContainer<T, Data>, IterableContainer<T, Data> {
  // Must extend ClearableContainer, InsertableContainer, RemovableContainer, and IterableContainer.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of Collection                                  */
  /* ************************************************************************ */
  default boolean InsertIfAbsent(Data dat) {
    if (Exists(dat)) {
      return false;
    }
    return Insert(dat);
  }

  default void RemoveOccurrences(Data dat) {
     while (Remove(dat)) { }
  }

  default boolean Filter(Predicate<Data> fun) {
    boolean modified = false;
    if (fun != null) {
      ForwardIterator<Data> it = FIterator();
      while (it.IsValid()) {
        Data dat = it.DataNNext();
        if (!fun.Apply(dat)) {
          if (Remove(dat)) {
            modified = true;
            it.Reset();
          }
        }
      }
    }
    return modified;
  }

  default void Union(Collection<?, Data> col) {
     if (col != null && col != this) {
      col.TraverseForward(dat -> {
        InsertIfAbsent(dat);
        return false;
      });
    }
  }
  
  default void Difference(Collection<?, Data> col) {
    if (col == this) {
      Clear();
    } else if (col != null) {
      col.TraverseForward(dat -> {
        Remove(dat);
        return false;
      });
    }
  }

  default void Intersection(Collection<?, Data> col) {
  if (col == null) {
    Clear();
  } else {
    Filter(dat -> col.Exists(dat));
  }
}

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */
  @Override
  default void Clear() {
    while (!IsEmpty()) {
      Remove(FIterator().GetCurrent());
    }
  }
}
