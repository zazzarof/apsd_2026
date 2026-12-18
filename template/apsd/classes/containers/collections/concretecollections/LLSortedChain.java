package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.LLChainBase;
import apsd.classes.containers.collections.concretecollections.bases.LLNode;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.ordered.SortedChain;
import apsd.interfaces.containers.iterators.ForwardIterator;

/** Object: Concrete sorted chain implementation on linked-list. */
public class LLSortedChain<Data extends Comparable<? super Data>> extends LLChainBase<LLSortedChain<Data>, Data> implements SortedChain<LLSortedChain<Data>, Data> {
  // Must extend LLChainBase.
  // Must implement SortedChain.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */
  public LLSortedChain() {}

  public LLSortedChain(LLSortedChain<Data> chn) {
    super(chn);
  }

  public LLSortedChain(TraversableContainer<?, Data> con) {
    super(con);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */
  @Override
  public LLSortedChain<Data> Empty() {
    return new LLSortedChain<>();
  }

  /* ************************************************************************ */
  /* Specific member functions of LLSortedChain                               */
  /* ************************************************************************ */
  protected Box<LLNode<Data>> PredFind(Data dat) {
    if (dat == null || IsEmpty()) {
      return null;
    }
    ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();
    long n = Size().ToLong();
    while (n > 0L) {
      long k = n >> 1;
      ForwardIterator<Box<LLNode<Data>>> midItr = new ListFRefIterator(itr.GetCurrent());
      midItr.Next(k);
      Box<LLNode<Data>> mid = midItr.GetCurrent();
      int cmp = mid.Get().Get().compareTo(dat);
      if (cmp > 0) {
        n = k;
      } else if (cmp < 0) {
        midItr.Next();
        itr = midItr;
        n = n - k - 1L;
      } else {
        return mid;
      }
    }
    return null;
  }

  protected Box<LLNode<Data>> PredPredFind(Data dat) {
    if (dat == null || IsEmpty()) {
      return null;
    }
    ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();
    Box<LLNode<Data>> pred = null;
    long n = Size().ToLong();
    while (n > 0L) {
      long k = n >> 1;
      ForwardIterator<Box<LLNode<Data>>> midItr = new ListFRefIterator(itr.GetCurrent());
      midItr.Next(k);
      Box<LLNode<Data>> mid = midItr.GetCurrent();
      if (mid.Get().Get().compareTo(dat) >= 0) {
        n = k;
      } else {
        pred = mid;
        midItr.Next();
        itr = midItr;
        n = n - k - 1L;
      }
    }
    return pred;
  }

  protected Box<LLNode<Data>> PredSuccFind(Data dat) {
    if (dat == null || IsEmpty()) {
      return null;
    }
    ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();
    Box<LLNode<Data>> succ = null;
    long n = Size().ToLong();
    while (n > 0L) {
      long k = n >> 1;
      ForwardIterator<Box<LLNode<Data>>> midItr = new ListFRefIterator(itr.GetCurrent());
      midItr.Next(k);
      Box<LLNode<Data>> mid = midItr.GetCurrent();
      if (mid.Get().Get().compareTo(dat) > 0) {
        succ = mid;
        n = k;
      } else {
        midItr.Next();
        itr = midItr;
        n = n - k - 1L;
      }
    }
    return succ;
  }

  /* ************************************************************************ */
  /* Override specific member functions from InsertableContainer              */
  /* ************************************************************************ */
  @Override
  public boolean Insert(Data dat) {
    if (dat == null) {
      return false;
    }
    Box<LLNode<Data>> pred = PredPredFind(dat);
    Box<LLNode<Data>> target = (pred == null) ? headref : pred.Get().GetNext();
    LLNode<Data> nextNode = target.Get();
    LLNode<Data> newNode = new LLNode<>(dat, nextNode);
    target.Set(newNode);
    if (nextNode == null) {
      tailref.Set(newNode);
    }
    size.Increment();
    return true;
  }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableContainer               */
  /* ************************************************************************ */
  @Override
  public boolean Remove(Data dat) {
    if (dat == null || IsEmpty()) {
      return false;
    }
    Box<LLNode<Data>> pred = PredPredFind(dat);
    Box<LLNode<Data>> target = (pred == null) ? headref : pred.Get().GetNext();
    LLNode<Data> node = target.Get();
    if (node != null && node.Get().compareTo(dat) == 0) {
      target.Set(node.GetNext().Get());
      if (tailref.Get() == node) {
        tailref.Set(pred == null ? null : pred.Get());
      }
      size.Decrement();
      return true;
    }
    return false;
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */
  @Override
  public Natural Search(Data dat) {
    if (dat == null || IsEmpty()) {
      return null;
    }
    Box<LLNode<Data>> cur = headref;
    long n = Size().ToLong();
    long offset = 0L;
    while (n > 0L) {
      long k = n >> 1;
      Box<LLNode<Data>> mid = cur;
      for (long i = 0L; i < k; i++) {
        mid = mid.Get().GetNext();
      }
      int cmp = mid.Get().Get().compareTo(dat);
      if (cmp > 0) {
        n = k;
      } else if (cmp < 0) {
        cur = mid.Get().GetNext();
        offset += k + 1L;
        n = n - k - 1L;
      } else {
        return Natural.Of(offset + k);
      }
    }
    return null;
  }

  /* ************************************************************************ */
  /* Override specific member functions from SortedSequence                   */
  /* ************************************************************************ */
  @Override
  public Natural SearchPredecessor(Data dat) {
     if (dat == null || IsEmpty()) {
      return null;
    }
    Box<LLNode<Data>> cur = headref;
    long n = Size().ToLong();
    long offset = 0L;
    long predIdx = -1L;
    while (n > 0L) {
      long k = n >> 1;
      Box<LLNode<Data>> mid = cur;
      for (long i = 0L; i < k; i++) {
        mid = mid.Get().GetNext();
      }
      if (mid.Get().Get().compareTo(dat) >= 0) {
        n = k;
      } else {
        predIdx = offset + k;
        cur = mid.Get().GetNext();
        offset += k + 1L;
        n = n - k - 1L;
      }
    }
    return (predIdx < 0L) ? null : Natural.Of(predIdx);
  }

  @Override
  public Natural SearchSuccessor(Data dat) {
    if (dat == null || IsEmpty()) {
      return null;
    }
    Box<LLNode<Data>> cur = headref;
    long n = Size().ToLong();
    long offset = 0L;
    long succIdx = -1L;
    while (n > 0L) {
      long k = n >> 1;
      Box<LLNode<Data>> mid = cur;
      for (long i = 0L; i < k; i++) {
        mid = mid.Get().GetNext();
      }
      if (mid.Get().Get().compareTo(dat) > 0) {
        succIdx = offset + k;
        n = k;
      } else {
        cur = mid.Get().GetNext();
        offset += k + 1L;
        n = n - k - 1L;
      }
    }
    return (succIdx < 0L) ? null : Natural.Of(succIdx);
  }

  /* ************************************************************************ */
  /* Override specific member functions from OrderedSet                       */
  /* ************************************************************************ */
  @Override
  public Data Predecessor(Data dat) {
    Box<LLNode<Data>> pred = PredPredFind(dat);
    return (pred == null) ? null : pred.Get().Get();
  }

  @Override
  public void RemovePredecessor(Data dat) {
    PredecessorNRemove(dat);
  }

  @Override
  public Data PredecessorNRemove(Data dat) {
    if (dat == null || IsEmpty()) {
      return null;
    }
    Box<LLNode<Data>> cur = headref;
    Box<LLNode<Data>> prevNodeBox = null;
    Box<LLNode<Data>> predBox = null;
    Box<LLNode<Data>> predPrevBox = null;
    long n = Size().ToLong();

    while (n > 0L) {
      long k = n >> 1;
      Box<LLNode<Data>> mid = cur;
      Box<LLNode<Data>> midPrev = prevNodeBox;
      for (long i = 0L; i < k; i++) {
        midPrev = mid;
        mid = mid.Get().GetNext();
      }
      if (mid.Get().Get().compareTo(dat) >= 0) {
        n = k;
      } else {
        predBox = mid;
        predPrevBox = midPrev;
        prevNodeBox = mid;
        cur = mid.Get().GetNext();
        n = n - k - 1L;
      }
    }
    if (predBox == null) {
      return null;
    }
    LLNode<Data> nodeToRemove = predBox.Get();
    predBox.Set(nodeToRemove.GetNext().Get());
    if (tailref.Get() == nodeToRemove) {
      tailref.Set(predPrevBox == null ? null : predPrevBox.Get());
    }
    size.Decrement();
    return nodeToRemove.Get();
  }

  @Override
  public Data Successor(Data dat) {
    Box<LLNode<Data>> succ = PredSuccFind(dat);
    return (succ == null) ? null : succ.Get().Get();
  }

  @Override
  public void RemoveSuccessor(Data dat) {
    SuccessorNRemove(dat);
  }

  @Override
  public Data SuccessorNRemove(Data dat) {
    if (dat == null || IsEmpty()) {
      return null;
    }
    Box<LLNode<Data>> cur = headref;
    Box<LLNode<Data>> prevNodeBox = null;
    Box<LLNode<Data>> succBox = null;
    Box<LLNode<Data>> succPrevBox = null;
    long n = Size().ToLong();

    while (n > 0L) {
      long k = n >> 1;
      Box<LLNode<Data>> mid = cur;
      Box<LLNode<Data>> midPrev = prevNodeBox;
      for (long i = 0L; i < k; i++) {
        midPrev = mid;
        mid = mid.Get().GetNext();
      }
      if (mid.Get().Get().compareTo(dat) > 0) {
        succBox = mid;
        succPrevBox = midPrev;
        n = k;
      } else {
        prevNodeBox = mid;
        cur = mid.Get().GetNext();
        n = n - k - 1L;
      }
    }
    if (succBox == null) {
      return null;
    }
    LLNode<Data> nodeToRemove = succBox.Get();
    succBox.Set(nodeToRemove.GetNext().Get());
    if (tailref.Get() == nodeToRemove) {
      tailref.Set(succPrevBox == null ? null : succPrevBox.Get());
    }
    size.Decrement();
    return nodeToRemove.Get();
  }

  /* ************************************************************************ */
  /* Override specific member functions from Chain                            */
  /* ************************************************************************ */
  @Override
  public boolean InsertIfAbsent(Data dat) {
    if (dat == null) {
      return false;
    }
    Box<LLNode<Data>> pred = PredPredFind(dat);
    Box<LLNode<Data>> target = (pred == null) ? headref : pred.Get().GetNext();
    LLNode<Data> nextNode = target.Get();
    if (nextNode != null && nextNode.Get().compareTo(dat) == 0) {
      return false;
    }
    LLNode<Data> newNode = new LLNode<>(dat, nextNode);
    target.Set(newNode);
    if (nextNode == null) {
      tailref.Set(newNode);
    }
    size.Increment();
    return true;
  }

  @Override
  public void RemoveOccurrences(Data dat) {
    if (dat == null || IsEmpty()) {
      return;
    }
    Box<LLNode<Data>> pred = PredPredFind(dat);
    Box<LLNode<Data>> target = (pred == null) ? headref : pred.Get().GetNext();
    ForwardIterator<Box<LLNode<Data>>> itr = new ListFRefIterator(target);
    long removed = 0L;
    while (itr.IsValid() && itr.GetCurrent().Get().Get().compareTo(dat) == 0) {
      itr.Next();
      removed++;
    }
    if (removed > 0L) {
      LLNode<Data> nextValid = itr.IsValid() ? itr.GetCurrent().Get() : null;
      target.Set(nextValid);
      if (nextValid == null) {
        tailref.Set(pred == null ? null : pred.Get());
      }
      size.Assign(size.ToLong() - removed);
    }
  }
}
