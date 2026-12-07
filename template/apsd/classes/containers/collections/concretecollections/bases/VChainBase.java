package apsd.classes.containers.collections.concretecollections.bases;

import apsd.classes.containers.sequences.DynCircularVector;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.Chain;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.containers.sequences.DynVector;
import apsd.interfaces.traits.Predicate;

/** Object: Abstract list base implementation on (dynamic circular) vector. */
abstract public class VChainBase<T extends VChainBase<T, Data>, Data> implements Chain<T, Data> {
  // Must implement Chain.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */
  protected DynVector<?, Data> vec = new DynCircularVector<>();

  public VChainBase() {}

  public VChainBase(TraversableContainer<?, Data> con) {
    if (con == null) { 
      throw new NullPointerException("TraversableContainer cannot be null!"); 
    }
    con.TraverseForward(dat -> { Insert(dat); return false; });
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */
  @Override
  public Natural Size() { return vec.Size(); }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */
  @Override
  public void Clear() { vec.Clear(); }

  /* ************************************************************************ */
  /* Override specific member functions from IterableContainer                */
  /* ************************************************************************ */
  @Override
  public ForwardIterator<Data> FIterator() { return vec.FIterator(); }

  @Override
  public BackwardIterator<Data> BIterator() { return vec.BIterator(); }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */
  @Override
  public Data GetAt(Natural pos) { return vec.GetAt(pos); }

  @Override
  public T SubSequence(Natural from, Natural to) {
    T chain = Empty();
    chain.vec = vec.SubSequence(from, to);
    return chain;
  }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableAtSequence              */
  /* ************************************************************************ */
  @Override
  public Data AtNRemove(Natural pos) {
    return vec.AtNRemove(pos);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Collection                       */
  /* ************************************************************************ */
  @Override
  public boolean Filter(Predicate<Data> fun) {
    long del = 0;
    if (fun != null) {
      MutableForwardIterator<Data> wrt = vec.FIterator();
      MutableForwardIterator<Data> rdr = vec.FIterator();
      for (; rdr.IsValid(); rdr.Next()) {
        Data dat = rdr.GetCurrent();
        if (fun.Apply(dat)) {
          wrt.SetCurrent(dat);   // lo tengo: lo scrivo nella prossima posizione libera
          wrt.Next();
        } else {
          del++;                 // lo scarto: scrivo solo il conteggio
        }
      }
      if (del > 0) {
        vec.Reduce(Natural.Of(del));   // accorcio il vettore degli elementi scartati in fondo
      }
    }
    return (del > 0);
  }
}
