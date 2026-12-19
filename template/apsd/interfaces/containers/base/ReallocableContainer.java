package apsd.interfaces.containers.base;

import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Reallocable;

/** Interface: ClearableContainer che è anche Reallocable. */
public interface ReallocableContainer<T extends ReallocableContainer<T>> extends ClearableContainer<T>,Reallocable {
  // Must extend ClearableContainer and Reallocable.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of ReallocableContainer                        */
  /* ************************************************************************ */

  double GROW_FACTOR = 2.0; // Must be strictly greater than 1.
  double SHRINK_FACTOR = 2.0; // Must be strictly greater than 1.

  Natural Capacity();

  default void Grow() {
    Grow(Natural.ONE);
  }

  default void Grow(Natural dim) { 
    if (dim == null) { throw new NullPointerException("Natural cannot be null!"); }
    long newcap = (long) Math.ceil((Size().ToLong() + dim.ToLong()) * GROW_FACTOR); 
    Realloc(Natural.Of(newcap == 0 ? 1L : newcap));
  }

  default void Shrink() {
    Realloc(Natural.Of((long) ((Capacity().ToLong() / SHRINK_FACTOR))));
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */
  @Override
  default Natural Size() {
    return Capacity();
  }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */
  @Override 
  default void Clear() {
    Realloc(Natural.ZERO);
  }

}
