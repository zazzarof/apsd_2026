package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;

/** Object: Abstract (static) linear vector base implementation. */
abstract public class LinearVectorBase<T extends LinearVectorBase<T, Data>, Data> extends VectorBase<T, Data> {
  // Must extend VectorBase.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */
  public LinearVectorBase() {}

  public LinearVectorBase(Natural inisize) {
    super(inisize);
  }

  public LinearVectorBase(TraversableContainer<?, Data> con) {
    super(con);
  }

  /* ************************************************************************ */
  /* Override specific member functions from ReallocableContainer             */
  /* ************************************************************************ */
  @Override 
  public void Realloc(Natural newSize) {
    if (newSize == null) {
      throw new NullPointerException("Natural cannot be null!");
    }
    Data[] oldarr = arr;
    long minsize = Math.min(oldarr.length, newSize.ToLong());
    ArrayAlloc(newSize);
    System.arraycopy(oldarr, 0, arr, 0, (int) minsize);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */
  @Override 
  public Data GetAt(Natural indx) {
    return arr[(int) ExcIfOutOfBound(indx)];
  }

  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */
  @Override
  public void SetAt(Data dat, Natural indx) {
    arr[(int) ExcIfOutOfBound(indx)] = dat;
  }
}
