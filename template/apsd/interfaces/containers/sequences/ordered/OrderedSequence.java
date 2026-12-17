package apsd.interfaces.containers.sequences.ordered;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ordered.OrderedIterableContainer;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.sequences.Sequence;

/** Interface: Sequence & OrderedIterableContainer. */
public interface OrderedSequence<T extends OrderedSequence<T, Data>, Data extends Comparable<? super Data>> extends Sequence<T, Data>, OrderedIterableContainer<T, Data> {
  // Must extend Sequence and OrderedIterableContainer.
  // T must have a recursive bound.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Specific member functions of OrderedSequence                             */
  /* ************************************************************************ */
  default Natural SearchPredecessor(Data dat) {
    if (dat == null) return null;
    Data best = null;
    Natural pos = null;
    ForwardIterator<Data> fit = FIterator();
    for (long i = 0; fit.IsValid(); i++) {
      Data cur = fit.DataNNext();
      if (cur != null && cur.compareTo(dat) < 0 && (best == null || cur.compareTo(best) > 0)) {
        best = cur;
        pos = Natural.Of(i);
      }
    }
    return pos;
  }

  default Natural SearchSuccessor(Data dat) {
    if (dat == null) return null;
    Data best = null;
    Natural pos = null;
    ForwardIterator<Data> fit = FIterator();
    for (long i = 0; fit.IsValid(); i++) {
      Data cur = fit.DataNNext();
      if (cur != null && cur.compareTo(dat) > 0 && (best == null || cur.compareTo(best) < 0)) {
        best = cur;
        pos = Natural.Of(i);
      }
    }
    return pos;
  }
}
