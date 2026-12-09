package apsd.classes.containers.collections.concretecollections.bases;

import java.util.Objects;

import apsd.classes.containers.sequences.Vector;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.Chain;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.traits.Predicate;

/** Object: Abstract chain base implementation on linked-list. */
abstract public class LLChainBase<T extends LLChainBase<T, Data>, Data> implements Chain<T, Data> {
  // Must implement Chain.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */
  protected final MutableNatural size = new MutableNatural();
  
  protected final Box<LLNode<Data>> headref = new Box<>();
  
  protected final Box<LLNode<Data>> tailref = new Box<>();
   
  public LLChainBase() {}

  public LLChainBase(TraversableContainer<?, Data> con) {
     con.TraverseForward(dat -> { Insert(dat); return false; });
  }

  /* ************************************************************************ */
  /* Specific member functions of LLChainBase                                 */
  /* ************************************************************************ */
   protected class ListFRefIterator implements ForwardIterator<Box<LLNode<Data>>> {

    protected Box<LLNode<Data>> cur = headref;

    public ListFRefIterator() {}

    public ListFRefIterator(Box<LLNode<Data>> cur) { 
      this.cur = cur; 
    }

    @Override 
    public boolean IsValid() {
      return !cur.IsNull();
    }

    @Override 
    public void Reset() {
      cur = headref; 
    }

    @Override 
    public Box<LLNode<Data>> GetCurrent() {
      if(!IsValid()) {
        throw new IllegalStateException("Iterator terminated!");
      }
      return cur;
    }

    @Override 
    public void Next() {
      if(!IsValid()) {
        throw new IllegalStateException("Iterator terminated!");
      }
      cur = cur.Get().GetNext();
    }

    @Override 
    public Box<LLNode<Data>> DataNNext() {
      if(!IsValid()) {
        throw new IllegalStateException("Iterator terminated!");
      }
      Box<LLNode<Data>> oldcur = cur;
      cur = cur.Get().GetNext();
      return oldcur;
    }
    
  }

  protected ForwardIterator<Box<LLNode<Data>>> FRefIterator() {
    return new ListFRefIterator();
  }
  
  protected class ListBRefIterator implements BackwardIterator<Box<LLNode<Data>>> {

    protected long cur = -1L;
    protected Vector<Box<LLNode<Data>>> arr = null;

    public ListBRefIterator() {
       Reset(); 
    }

    public ListBRefIterator(ListBRefIterator itr) {
      cur = itr.cur;
      arr = (itr.arr == null) ? null : new Vector<>(itr.arr);
    }

    @Override 
    public boolean IsValid() { 
      return (cur >= 0 && cur < Size().ToLong()); 
    }

    @Override
    public void Reset() {
      cur = -1L;
      if (Size().IsZero()) {
        arr = null;
      } else {
        arr = new Vector<>(Size());
        for (Box<LLNode<Data>> ref = headref; !ref.IsNull(); ref= ref.Get().GetNext()) {
          arr.SetAt(ref, Natural.Of(++cur));
        }
      }
    }

    @Override 
    public Box<LLNode<Data>> GetCurrent() {
      if(!IsValid()) {
        throw new IllegalStateException("Iterator terminated!");
      }
      return arr.GetAt(Natural.Of(cur));
    }

    @Override 
    public void Prev(){
      if(!IsValid()) {
        throw new IllegalStateException("Iterator terminated!");
      }
      cur--;
    }

    @Override 
    public Box<LLNode<Data>> DataNPrev() {
      if(!IsValid()) {
        throw new IllegalStateException("Iterator terminated!");
      }
      return arr.GetAt(Natural.Of(cur--));
    }

  }

  protected BackwardIterator<Box<LLNode<Data>>> BRefIterator() { 
    return new ListBRefIterator();
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */
  @Override 
  public Natural Size() { 
    return size.ToNatural(); 
  }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */
  @Override 
  public void Clear() { 
    headref.Set(null);
    tailref.Set(null);
    size.Zero();
  }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableContainer               */
  /* ************************************************************************ */
  @Override 
  public boolean Remove(Data dat) {
    if (dat == null) return false;
    final Box<LLNode<Data>> prev = new Box<>();
    return FRefIterator().ForEachForward(cur -> {
      LLNode<Data> node = cur.Get();
      if (Objects.equals(node.Get(), dat)) {
        cur.Set(node.GetNext().Get());
        if (tailref.Get() == node) { 
          tailref.Set(prev.Get()); 
        }
        size.Decrement();
        return true;
      }
      prev.Set(node);
      return false;
   });
  }

  /* ************************************************************************ */
  /* Override specific member functions from IterableContainer                */
  /* ************************************************************************ */
  protected class ListFIterator implements MutableForwardIterator<Data> {
    protected final ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();

    public ListFIterator() {}

    @Override
    public boolean IsValid() { 
      return itr.IsValid(); 
    }

    @Override
    public void Reset() {
      itr.Reset(); 
    }

    @Override
    public Data GetCurrent() { 
      return itr.GetCurrent().Get().Get(); 
    }

    @Override
    public void SetCurrent(Data dat) {
      if (dat == null) return;
      itr.GetCurrent().Get().Set(dat);
    }

    @Override
    public void Next() {
      itr.Next(); 
    }

    @Override
    public Data DataNNext() { 
      return itr.DataNNext().Get().Get(); 
    }
  }
  
  @Override 
  public ForwardIterator<Data> FIterator() {
    return new ListFIterator();
  }

  protected class ListBIterator implements MutableBackwardIterator<Data> {
    protected final BackwardIterator<Box<LLNode<Data>>> itr = BRefIterator();

    public ListBIterator() {}

    @Override
    public boolean IsValid() { 
      return itr.IsValid(); 
    }

    @Override
    public void Reset() {
      itr.Reset(); 
    }

    @Override
    public Data GetCurrent() { 
      return itr.GetCurrent().Get().Get(); 
    }

    @Override
    public void SetCurrent(Data dat) {
      if (dat == null) return;
      itr.GetCurrent().Get().Set(dat);
    }

    @Override
    public void Prev() { 
      itr.Prev(); 
    }

    @Override
    public Data DataNPrev() { 
      return itr.DataNPrev().Get().Get(); 
    }
  }
  
  @Override 
  public BackwardIterator<Data> BIterator() { 
    return new ListBIterator();
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */
  @Override 
  public Data GetFirst() {
    if (IsEmpty()) {
      throw new IndexOutOfBoundsException("Chain is empty!");
    }
    return headref.Get().Get();
  }

  @Override
  public Data GetLast() {
    if (IsEmpty()) {
      throw new IndexOutOfBoundsException("Chain is empty!");
    }
    return tailref.Get().Get();
  }

  @Override 
  public T SubSequence(Natural from, Natural to) {
    long start = ExcIfOutOfBound(from);
    long end = ExcIfOutOfBound(to);
    if (start > end) {
      throw new IllegalArgumentException("From index cannot be greater than to index!");
    }
    T sub = Empty();
    ForwardIterator<Data> itr = FIterator();
    itr.Next(start);
    for (long i = start; i <= end; i++) {
      sub.Insert(itr.DataNNext());
    }
    return sub;
  }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableAtSequence              */
  /* ************************************************************************ */
  @Override
  public Data AtNRemove(Natural indx) {
    long pos = ExcIfOutOfBound(indx);
    if (pos == 0L) {
      return FirstNRemove();
    }
    ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();
    itr.Next(pos - 1L);
    LLNode<Data> prev = itr.GetCurrent().Get();
    Box<LLNode<Data>> cur = prev.GetNext();
    LLNode<Data> node = cur.Get();
    cur.Set(node.GetNext().Get());
    if (tailref.Get() == node) { 
      tailref.Set(prev); 
    }
    size.Decrement();
    return node.Get();
  }

  @Override
  public Data FirstNRemove() { 
    if (IsEmpty()) {
      throw new IndexOutOfBoundsException("Chain is empty!");
    }
    LLNode<Data> node = headref.Get();
    headref.Set(node.GetNext().Get());
    if (tailref.Get() == node) { 
      tailref.Set(null);
    }
    size.Decrement();
    return node.Get();
  }

  @Override 
  public Data LastNRemove() {
    if (IsEmpty()) {
      throw new IndexOutOfBoundsException("Chain is empty!");
    }
    return AtNRemove(Size().Decrement());
  }

  /* ************************************************************************ */
  /* Override specific member functions from Collection                       */
  /* ************************************************************************ */
  @Override
  public boolean Filter(Predicate<Data> fun) {
    boolean removed = false;
    if (fun != null) {
      final Box<LLNode<Data>> prev = new Box<>();
      Box<LLNode<Data>> cur = headref;
      while (!cur.IsNull()) {
        LLNode<Data> node = cur.Get();
        if (!fun.Apply(node.Get())) {
          cur.Set(node.GetNext().Get());
          if (tailref.Get() == node) { tailref.Set(prev.Get()); }
          size.Decrement();       
          removed = true;
        } else {
          prev.Set(node);
          cur = node.GetNext();
        }
      }
    }
    return removed;
  }

}
