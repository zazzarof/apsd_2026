package apsd.interfaces.containers.base.ordered;

import apsd.interfaces.containers.base.TraversableContainer;

/** Interface: OrderedContainer & TraversableContainer. */
public interface OrderedTraversableContainer<T extends OrderedTraversableContainer<T, Data>, Data extends Comparable<? super Data>> extends OrderedContainer<T, Data>, TraversableContainer<T, Data> {
  // Must extend OrderedContainer and TraversableContainer.
  // T must have a recursive bound.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Specific member functions of OrderedTraversableContainer                 */
  /* ************************************************************************ */
  default Data Min() {
    return FoldForward((cur, best) ->
    (cur != null && (best == null || cur.compareTo(best) < 0)) ? cur : best,
    null);
  }

  default Data Max() {
    return FoldForward((cur, best) ->
    (cur != null && (best == null || cur.compareTo(best) > 0)) ? cur : best,
    null);
  }
  
  default Data Predecessor(Data dat) {
    if (dat == null) {
      return null;
    }
    return FoldForward((cur, best) ->
    (cur != null && cur.compareTo(dat) < 0 && (best == null || cur.compareTo(best) > 0)) ? cur : best,
    null);
  }
  
  default Data Successor(Data dat) {
    if (dat == null) {
      return null;
    }
    return FoldForward((cur, best) ->
    (cur != null && cur.compareTo(dat) > 0 && (best == null || cur.compareTo(best) < 0)) ? cur : best,
    null);
  }
}
