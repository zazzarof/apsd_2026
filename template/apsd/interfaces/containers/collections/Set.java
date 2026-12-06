package apsd.interfaces.containers.collections;

import apsd.interfaces.containers.base.TraversableContainer;

public interface Set<T extends Set<T, Data>, Data> extends Collection<T, Data> {
  // Must extend Collection.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of Set                                         */
  /* ************************************************************************ */
  default boolean IsEqual(Set<?, Data> set) { 
    if (set == null) {
      return false;
    }
    if (set == this) {
      return true;
    }
    if (!Size().equals(set.Size())) {
      return false;
    }
    return !TraverseForward(dat -> !set.Exists(dat));
  }

  /* ************************************************************************ */
  /* Override specific member functions from TraversableContainer             */
  /* ************************************************************************ */
  @Override
  default boolean IsEqual(TraversableContainer<?, Data> con) {
    if (con instanceof Set<?, ?>) {
      return IsEqual((Set<?, Data>) con);
    }
    return Collection.super.IsEqual(con);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Collection                       */
  /* ************************************************************************ */
  @Override 
  default void Intersection(Collection<?, Data> col) {
       if (col == null) {
      Clear();
    } else if (this != col) {
      Filter(dat -> col.Exists(dat));
    }
  }
}
