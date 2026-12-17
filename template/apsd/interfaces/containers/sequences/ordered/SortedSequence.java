package apsd.interfaces.containers.sequences.ordered;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ordered.SortedIterableContainer;

/** Interface: OrderedSequence & SortedIterableContainer. */
public interface SortedSequence<T extends SortedSequence<T, Data>, Data extends Comparable<? super Data>> extends OrderedSequence<T, Data>, SortedIterableContainer<T, Data> {
  // Must extend OrderedSequence and SortedIterableContainer.
  // T must have a recursive bound.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Override specific member functions from MembershipContainer              */
  /* ************************************************************************ */
  @Override
  default boolean Exists(Data dat) {
    return Search(dat) != null;
  }

  /* ************************************************************************ */
  /* Override specific member functions from OrderedContainer                 */
  /* ************************************************************************ */
  @Override
  default Data Min() {
    return IsEmpty() ? null : GetFirst();
  }

  @Override
  default Data Max() {
    return IsEmpty() ? null : GetLast();
  }

  @Override
  default Data Predecessor(Data dat) {
    Natural pos = SearchPredecessor(dat);
    return pos == null ? null : GetAt(pos);
  }

  @Override
  default Data Successor(Data dat) {
    Natural pos = SearchSuccessor(dat);
    return pos == null ? null : GetAt(pos);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */
  @Override
  default Natural Search(Data dat) { 
    if (dat == null) {
      return null;
    }
    long sx = 0, dx = Size().ToLong() - 1;
    Natural pos = null;
    while (sx <= dx) {
      long md = sx + (dx - sx) / 2;
      int cmp = GetAt(Natural.Of(md)).compareTo(dat);
      if (cmp == 0) {
        pos = Natural.Of(md);
      }
      if (cmp < 0) {
        sx = md + 1;
      } else {
        dx = md - 1;
      }
    }
    return pos;
  }

  /* ************************************************************************ */
  /* Override specific member functions from OrderedSequence                  */
  /* ************************************************************************ */
  @Override
  default Natural SearchPredecessor(Data dat) {
    if (dat == null) {
      return null;
    }
    long sx = 0, dx = Size().ToLong() - 1;
    Natural pred = null;
    while (sx <= dx) {
      long md = sx + (dx - sx) / 2;
      if (GetAt(Natural.Of(md)).compareTo(dat) < 0) {
        pred = Natural.Of(md);
        sx = md + 1;
      } else {
        dx = md - 1;
      }
    }
    return pred;
  }

  @Override
  default Natural SearchSuccessor(Data dat) {
    if (dat == null) {
      return null;
    }
    long sx = 0, dx = Size().ToLong() - 1;
    Natural succ = null;
    while (sx <= dx) {
      long md = sx + (dx - sx) / 2;
      if (GetAt(Natural.Of(md)).compareTo(dat) > 0) {
        succ = Natural.Of(md);
        dx = md - 1;
      } else {
        sx = md + 1;
      }
    }
    return succ;
  }
}
