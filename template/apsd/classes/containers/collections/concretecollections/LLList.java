package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.LLChainBase;
import apsd.classes.containers.collections.concretecollections.bases.LLNode;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.List;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;

/** Object: Concrete list implementation on linked-list. */
public class LLList<Data> extends LLChainBase<LLList<Data>, Data> implements List<LLList<Data>, Data> {
  // Must extend LLChainBase.
  // Must implement List.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */
  public LLList() {}

  public LLList(TraversableContainer<?, Data> con) {
    super(con);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */
  @Override 
  public LLList<Data> Empty() {
    return new LLList<>();
  }

  /* ************************************************************************ */
  /* Override specific member functions from MutableIterableContainer         */
  /* ************************************************************************ */
  @Override
  public MutableForwardIterator<Data> FIterator() { 
    return new ListFIterator(); 
  }

  @Override
  public MutableBackwardIterator<Data> BIterator() { 
    return new ListBIterator(); 
  }

  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */
  @Override 
  public void SetAt(Data dat, Natural indx) {
    
  }

  @Override
  public void SetFirst(Data dat) {
    if (dat == null) return;
    if (IsEmpty()) throw new IndexOutOfBoundsException("List is empty!");
    headref.Get().Set(dat);
  }

   @Override
  public void SetLast(Data dat) {
    if (dat == null) return;
    if (IsEmpty()) throw new IndexOutOfBoundsException("List is empty!");
    tailref.Get().Set(dat);
  }

  /* ************************************************************************ */
  /* Override specific member functions from InsertableAtSequence             */
  /* ************************************************************************ */
  public void InsertAt(Data dat, Natural pos) {
    if (dat == null) return;
    if (pos == null) throw new NullPointerException("Natural cannot be null!");
    long idx = pos.ToLong();
    long len = Size().ToLong();
    if (idx > len) throw new IndexOutOfBoundsException("Index out of bounds: " + pos + "!");
    if (idx == 0) {
      InsertFirst(dat);
    } else if (idx == len) {
      InsertLast(dat);
    } else {
      ForwardIterator<Box<LLNode<Data>>> it = FRefIterator();
      it.Next(idx);
      Box<LLNode<Data>> cur = it.GetCurrent();
      cur.Set(new LLNode<>(dat, cur.Get()));
      size.Increment();
    }
  }

   @Override
  public void InsertFirst(Data dat) {
    if (dat == null) return;
    headref.Set(new LLNode<>(dat, headref.Get()));
    if (tailref.IsNull()) tailref.Set(headref.Get());
    size.Increment();
  }

  @Override
  public void InsertLast(Data dat) {
    if (dat == null) return;
    LLNode<Data> node = new LLNode<>(dat, null);
    if (IsEmpty()) {
      headref.Set(node);
    } else {
      tailref.Get().SetNext(node);
    }
    tailref.Set(node);
    size.Increment();
  }
}
