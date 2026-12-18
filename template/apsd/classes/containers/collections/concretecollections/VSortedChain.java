package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.VChainBase;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.ordered.SortedChain;

/** Object: Concrete set implementation via (dynamic circular) vector. */
public class VSortedChain<Data extends Comparable<? super Data>> extends VChainBase<VSortedChain<Data>, Data> implements SortedChain<VSortedChain<Data>, Data> {
  // Must extend VChainBase.
  // Must implement SortedChain.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */
  public VSortedChain() {}

  public VSortedChain(TraversableContainer<?, Data> con) {
    super(con);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */
  @Override
  public VSortedChain<Data> Empty() {
    return new VSortedChain<>();
  }

  /* ************************************************************************ */
  /* Override specific member functions from InsertableContainer              */
  /* ************************************************************************ */
  @Override
  public boolean Insert(Data dat) {
    if (dat == null) {
      return false;
    }
    Natural pos = SearchSuccessor(dat);  
    vec.InsertAt(dat, pos == null ? Size() : pos);
    return true;
  }

  /* ************************************************************************ */
  /* Override specific member functions from Chain                            */
  /* ************************************************************************ */
  @Override
  public boolean InsertIfAbsent(Data dat) {
      if (dat == null || Exists(dat)) {
        return false;
      }
    return Insert(dat);
  }

  @Override
  public void RemoveOccurrences(Data dat) {
      if (dat == null) {
        return;
      }
    Filter(cur -> cur.compareTo(dat) != 0);
  }
}
