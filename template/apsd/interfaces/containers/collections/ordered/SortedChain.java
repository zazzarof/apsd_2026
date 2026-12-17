package apsd.interfaces.containers.collections.ordered;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.sequences.ordered.SortedRemovableAtSequence;

public interface SortedChain<T extends SortedChain<T, Data>, Data extends Comparable<? super Data>> extends OrderedChain<T, Data>, SortedRemovableAtSequence<T, Data> {
  // Must extend OrderedChain and SortedRemovableAtSequence.
  // T must have a recursive bound.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Specific member functions of SortedChain                                 */
  /* ************************************************************************ */
  default void Intersection(SortedChain<?, Data> chn) {
    if (chn == null) { 
      Clear(); return; 
    }
    if (chn == this) { 
      return;
    }
    Natural i = Natural.ZERO;   
    Natural j = Natural.ZERO;   
    while (IsInBound(i)) {
      Data dat = GetAt(i);
      while (chn.IsInBound(j) && chn.GetAt(j).compareTo(dat) < 0) j = j.Increment();
      if (chn.IsInBound(j) && chn.GetAt(j).compareTo(dat) == 0) i = i.Increment();
      else RemoveAt(i);
    }
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */
  @Override
  default Natural Search(Data dat) { 
    return SortedRemovableAtSequence.super.Search(dat);
  }

}
