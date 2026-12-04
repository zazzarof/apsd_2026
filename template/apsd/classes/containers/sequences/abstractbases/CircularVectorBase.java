package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;

/** Object: Abstract (static) circular vector base implementation. */
abstract public class CircularVectorBase<T extends CircularVectorBase<T, Data>, Data> extends VectorBase<T, Data> {
  // Must extend VectorBase.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  protected long start = 0L;
  public CircularVectorBase() {}
  
  public CircularVectorBase(Natural inisize) { 
    super(inisize); 
  }
    
  public CircularVectorBase(TraversableContainer<?, Data> con) {
    super(con);
  }

  /* ************************************************************************ */
  /* Specific member functions of CircularVectorBase                          */
  /* ************************************************************************ */
  @Override 
  public void ArrayAlloc(Natural size) {
    super.ArrayAlloc(size);
    start = 0L;
  }

  /* ************************************************************************ */
  /* Override specific member functions from ReallocableContainer             */
  /* ************************************************************************ */
  @Override 
  public void Realloc(Natural size) {
    if (size == null) {
      throw new NullPointerException("Natural cannot be null!");
    }
    Data[] oldarr = arr;
    ArrayAlloc(size);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */
  /*@Override
  public Data GetAt(long indx) {
    
  }

  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */
  /*@Override
  public void SetAt(long indx, Data value) {
  
  }  */

  /* ************************************************************************ */
  /* Specific member functions of Vector                                      */
  /* ************************************************************************ */
  @Override
  public void ShiftLeft(Natural pos, Natural num) {

  }

  @Override
  public void ShiftRight(Natural pos, Natural num) {

  }

}