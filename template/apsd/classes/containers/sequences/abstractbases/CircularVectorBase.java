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
  protected void ArrayAlloc(Natural size) {
    super.ArrayAlloc(size);
    start = 0L;
  }

  /* ************************************************************************ */
  /* Override specific member functions from ReallocableContainer             */
  /* ************************************************************************ */
  @Override
  public void Realloc(Natural newsize) {
    if(newsize == null) { 
      throw new NullPointerException("Natural cannot be null!");
    }
    Data[] oldarr = arr;
    long oldstart = start;
    long minsize = Math.min(Size().ToLong(), newsize.ToLong());
    ArrayAlloc(newsize);
    for (long i = 0; i < minsize; i++) {
      arr[(int) i] = oldarr[(int) ((oldstart + i) % oldarr.length)];
    }
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */
  @Override
  public Data GetAt(Natural indx) {
    return arr[(int) ((start + ExcIfOutOfBound(indx)) % arr.length)];
  }

  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */
  @Override
  public void SetAt(Data dat, Natural indx) {
    arr[(int) ((start + ExcIfOutOfBound(indx)) % arr.length)] = dat;
  } 

  /* ************************************************************************ */
  /* Specific member functions of Vector                                      */
  /* ************************************************************************ */
  @Override
  public void ShiftLeft(Natural pos, Natural num) {
    if (pos == null || num == null) { 
      throw new NullPointerException("Natural cannot be null!");
    }
    long idx = pos.ToLong();
    long len = num.ToLong();
    long size = Size().ToLong();
     if (size == 0L) {
      return;
    }   
    long wrk = (len < idx) ? idx : len;
    if (wrk < size - idx) {
      long wrt = idx - 1;
      long rdr = wrt - len;
      for (; 0 <= rdr; rdr--, wrt--) {
        Natural natrdr = Natural.Of(rdr);
        SetAt(GetAt(natrdr), Natural.Of(wrt));
      }
      for (wrt = 0L; wrt < len; wrt++) {
        SetAt(null, Natural.Of(wrt));
      }
      start = (start + num.ToLong()) % arr.length;
      for (wrt = size - len; wrt < size; wrt++) {
        SetAt(null, Natural.Of(wrt));
      }
    } else {
      super.ShiftLeft(pos, num);
    }
  }

  @Override
  public void ShiftRight(Natural pos, Natural num) {
    if (pos == null || num == null) { 
      throw new NullPointerException("Natural cannot be null!");
     }
    long idx = pos.ToLong();
    long len = num.ToLong();
    long size = Size().ToLong();
    if (size == 0L) {
      return;
    }     
    if (idx >= size) { 
      ExcIfOutOfBound(pos);
     }
    if (len == 0L) { 
      return; 
    }
    if (len > size - idx) { len = size - idx; }
    long wrk = (len < idx) ? idx : len;
    if (wrk < size - idx) {
      for (long wrt = size - len; wrt < size; wrt++) {
        SetAt(null, Natural.Of(wrt));
      }
      start = (start + arr.length - (len % arr.length)) % arr.length;
      for (long wrt = 0L, rdr = len; wrt < idx; wrt++, rdr++) {
        SetAt(GetAt(Natural.Of(rdr)), Natural.Of(wrt));
      }
      for (long wrt = idx; wrt < idx + len; wrt++) {
        SetAt(null, Natural.Of(wrt));
      }
    } else {
      super.ShiftRight(pos, num);
    }
  }
}