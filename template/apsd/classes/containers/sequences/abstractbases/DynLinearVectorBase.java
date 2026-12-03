package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.DynVector;

/** Object: Abstract dynamic linear vector base implementation. */
abstract public class DynLinearVectorBase<T extends DynLinearVectorBase<T, Data>, Data> extends LinearVectorBase<T, Data> implements DynVector<T, Data> {
  // Must extend LinearVectorBase.
  // Must implement DynVector.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  protected long size = 0L;

  public DynLinearVectorBase() {}
  
  public DynLinearVectorBase(Natural iniCapacity) {
    super(iniCapacity);
  }

  public DynLinearVectorBase(TraversableContainer<?, Data> con) {
    super(con);
    size = con.Size().ToLong();
  }

  /* ************************************************************************ */
  /* Specific member functions of DynLinearVectorBase                         */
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
  }

  /* ************************************************************************ */
  /* Override specific member functions from ReallocableContainer             */
  /* ************************************************************************ */
  @Override 
  public void Realloc(Natural newCapacity) {
    if (newCapacity == null) {
      throw new NullPointerException("Natural cannot be null!");
    }
    super.Realloc(newCapacity);
    size = Math.min(size, newCapacity.ToLong());
  }


  /* ************************************************************************ */
  /* Override specific member functions from ResizableContainer               */
  /* ************************************************************************ */
  @Override
  public void Expand(Natural newSize) {
    if (newSize == null) {
      throw new NullPointerException("Natural cannot be null!");
    }
    Grow(newSize);              
    size += newSize.ToLong();
  }

  @Override
  public void Reduce(Natural newSize) {
    if (newSize == null) {
    throw new NullPointerException("Natural cannot be null!");
    }
    long n = newSize.ToLong();
    if (n > size) {
      throw new IllegalArgumentException("Cannot reduce more than the current size!");
    }
    for (long i = size - n; i < size; i++) {
      arr[(int) i] = null;  // cancella gli elementi rimossi
    }
    size -= n;
    Shrink();
  }
}
