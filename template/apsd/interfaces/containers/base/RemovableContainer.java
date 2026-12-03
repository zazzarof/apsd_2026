package apsd.interfaces.containers.base;

/** Interface: Container con supporto alla rimozione di un dato. */
public interface RemovableContainer<T extends RemovableContainer<T,Data>, Data> extends Container<T> {
  // Must extend Container.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of RemovableContainer                          */
  /* ************************************************************************ */

  boolean Remove(Data dat);

  default boolean AllRemoved(TraversableContainer<?,Data> con) {
    if (con == null) {
      return false;
    }
    return con.FoldForward((dat, acc) -> Remove(dat) && acc, true);
  }
  
  default boolean SomeRemoved(TraversableContainer<?,Data> con) {
    if (con == null) {
      return false;
    }
    return con.FoldForward((dat, acc) -> Remove(dat) || acc, false);
  }

}
