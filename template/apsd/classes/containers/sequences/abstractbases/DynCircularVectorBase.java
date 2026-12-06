package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.DynVector;

/** Object: Abstract dynamic circular vector base implementation. */
abstract public class DynCircularVectorBase<T extends DynCircularVectorBase<T, Data>, Data> extends CircularVectorBase<T, Data> implements DynVector<T, Data> {
  // Must extend CircularVectorBase.
  // Must implement DynVector.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */
  protected long size = 0L;
  
  public DynCircularVectorBase() {}
  
  public DynCircularVectorBase(Natural inicapacity) {
    super(inicapacity);
  }
  public DynCircularVectorBase(TraversableContainer<?, Data> con) {
    super(con);
    size = con.Size().ToLong();
  }  

  /* ************************************************************************ */
  /* Specific member functions of DynCircularVectorBase                       */
  /* ************************************************************************ */
  @Override 
  protected void ArrayAlloc(Natural newCapacity) {
    if (newCapacity == null) {
      throw new NullPointerException("Natural cannot be null!");
    }
    final long MIN_CAPACITY = 1L;
    super.ArrayAlloc(newCapacity.ToLong() < MIN_CAPACITY ? Natural.Of(MIN_CAPACITY) : newCapacity);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */
  @Override
  public Natural Size() {
    return Natural.Of(size);
  }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */
  @Override
  public void Clear() {
    super.Clear();
    size = 0L;
    start = 0L;
  }

  /* ************************************************************************ */
  /* Override specific member functions from ReallocableContainer             */
  /* ************************************************************************ */
  @Override
  public void Realloc(Natural newCapacity) {
    super.Realloc(newCapacity);
    size = Math.min(size, newCapacity.ToLong());
  }

  /* ************************************************************************ */
  /* Override specific member functions from ResizableContainer               */
  /* ************************************************************************ */
  @Override
  public void Expand(Natural newSize) {
    DynVector.super.Grow(newSize);
    size += newSize.ToLong();
  }
  
  @Override
  public void Reduce(Natural newSize) {
    if (newSize == null) {
      throw new NullPointerException("Natural cannot be null!");
    }
    long newSizeLong = newSize.ToLong();
    if (newSizeLong > size) {
      throw new ArithmeticException("New size cannot be greater than current size!");
    }
    for (long i = size - newSizeLong; i < size; i++) {
      arr[(int) ((start + i) % arr.length)] = null;
    }
    size -= newSizeLong;
    DynVector.super.Shrink();
  }
}
