package apsd.interfaces.containers.base;

import apsd.classes.utilities.Natural;

/** Interface: ReallocableContainer che è espandibile e riducibile. */
public interface ResizableContainer<T extends ResizableContainer<T>> extends ReallocableContainer<T> {
  // T must have a recursive bound.
  // Must extend ReallocableContainer.

  /* ************************************************************************ */
  /* Specific member functions of ResizableContainer                          */
  /* ************************************************************************ */

  double THRESHOLD_FACTOR = 2.0; // Must be strictly greater than 1.

  default void Expand() {
    Expand(Natural.ONE);
  }

  void Expand(Natural nat);
  
  default void Reduce() {
    Reduce(Natural.ONE);
  }

  void Reduce(Natural nat);

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */
  @Override 
  Natural Size();

  /* ************************************************************************ */
  /* Override specific member functions from ReallocableContainer             */
  /* ************************************************************************ */
  @Override
  default void Grow(Natural dim) {
    if (dim == null) {
      throw new NullPointerException("Natural cannot be null");
    }
    if (Size().ToLong() + dim.ToLong() >= Capacity().ToLong()) {
      ReallocableContainer.super.Grow(dim);
    }
  }

  @Override
  default void Shrink() {
    if (Capacity().ToLong() > 0L && Size().ToLong() * THRESHOLD_FACTOR * SHRINK_FACTOR <= Capacity().ToLong()) {
      ReallocableContainer.super.Shrink();   
    }
  }
}
