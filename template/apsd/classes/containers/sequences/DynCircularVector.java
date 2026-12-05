package apsd.classes.containers.sequences;

import apsd.classes.containers.sequences.abstractbases.DynCircularVectorBase;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;

/** Object: Concrete dynamic circular vector implementation. */
public class DynCircularVector<Data> extends DynCircularVectorBase<DynCircularVector<Data>, Data> {
  // Must extend DynCircularVectorBase.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */
  public DynCircularVector() {}

  public DynCircularVector(Natural iniCapacity) {
    super(iniCapacity);
  }

  public DynCircularVector(TraversableContainer<?, Data> con) {
    super(con);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */
  @Override
  public DynCircularVector<Data> Empty() {
    return new DynCircularVector<>();
  }
}
