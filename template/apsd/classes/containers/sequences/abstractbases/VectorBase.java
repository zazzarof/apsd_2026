package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.containers.sequences.Vector;

/** Object: Abstract vector base implementation. */
abstract public class VectorBase<T extends VectorBase<T,Data>, Data> implements Vector<T,Data> {
  // Must implement Vector.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  protected Data[] arr = null;
  
  public VectorBase() {
    ArrayAlloc(Natural.ZERO);
  }
  public VectorBase(Natural inisize) {
    ArrayAlloc(inisize);
  }

  public VectorBase(TraversableContainer<?, Data> con) {
    if(con == null) {
      throw new NullPointerException("Container cannot be null!");
    }
    ArrayAlloc(con.Size());
    final MutableNatural indx = new MutableNatural();
    con.TraverseForward(dat -> {
      SetAt(dat, indx.GetNIncrement());
      return false;
    });
  }

  /* ************************************************************************ */
  /* Specific member functions of VectorBase                                  */
  /* ************************************************************************ */
  @SuppressWarnings("unchecked")
  protected void ArrayAlloc(Natural newSize) {
    if (newSize == null) {
    throw new NullPointerException("Natural cannot be null!");
  }
    long size = newSize.ToLong();
    if (size > Integer.MAX_VALUE) {
      throw new ArithmeticException("Overflow: size cannot exceed Integer.MAX_VALUE");
    }
    arr = (Data[]) new Object[(int) size];
  }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */
  @Override 
  public void Clear() {
    ArrayAlloc(Natural.ZERO);
  }

  /* ************************************************************************ */
  /* Override specific member functions from ResizableContainer               */
  /* ************************************************************************ */
  @Override
  public Natural Capacity() {
    return Natural.Of(arr.length);
  }

  /* ************************************************************************ */
  /* Override specific member functions from IterableContainer                */
  /* ************************************************************************ */

  // VectorFIterator
  // FIterator
  // VectorBIterator
  // BIterator

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */
  @Override
  abstract public Data GetAt(Natural nat);

  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */
  @Override
  abstract public void SetAt(Data dat, Natural nat);

}
