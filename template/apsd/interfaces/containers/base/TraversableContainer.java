package apsd.interfaces.containers.base;

import apsd.classes.utilities.Box;
import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Accumulator;
import apsd.interfaces.traits.Predicate;

/** Interface: MembershipContainer con supporto all'attraversamento. */
public interface TraversableContainer<T extends TraversableContainer<T,Data>, Data> extends MembershipContainer<T,Data> {
  // Must extend MembershipContainer.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of TraversableContainer                        */
  /* ************************************************************************ */
  boolean TraverseForward(Predicate<Data> pred);

  boolean TraverseBackward(Predicate<Data> pred);

  default <Acc> Acc FoldForward(Accumulator<Data,Acc> fun, Acc ini) {
    if (fun == null) return ini;
    final Box<Acc> acc = new Box<>(ini);
    TraverseForward(dat -> { 
      acc.Set(fun.Apply(dat,acc.Get()));
      return false;
    });
    return acc.Get();
  }

  default <Acc> Acc FoldBackward(Accumulator<Data,Acc> fun, Acc ini) {
    if (fun == null) return ini;
    final Box<Acc> acc = new Box<>(ini);
    TraverseBackward(dat -> {
      acc.Set(fun.Apply(dat,acc.Get()));
      return false;
    });
    return acc.Get();
  }

  default Natural Multiplicity(Data dat) {
  return Natural.Of(FoldForward((cur, acc) -> {
    if ((cur == null && dat == null) || (cur != null && dat != null && cur.equals(dat))) {
      acc.Increment();
    }
    return acc;
  }, MutableNatural.Of(0L)));
}

  default boolean IsEqual(TraversableContainer<?,Data> con) {
    if (con == null) {
    return false;
  }
  if (con == this) {
    return true;
  }
  if (Size().compareTo(con.Size()) != 0) {
    return false;
  }
    return !TraverseForward(dat -> Multiplicity(dat).compareTo(con.Multiplicity(dat)) != 0);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */
  @Override 
  default Natural Size() {
    return Natural.Of(FoldForward((cur,acc) -> {
      acc.Increment();
      return acc;
     }
    , MutableNatural.Of(0L)));
  }

  /* ************************************************************************ */
  /* Override specific member functions from MembershipContainer              */
  /* ************************************************************************ */
  @Override
default boolean Exists(Data dat) {
    return TraverseForward(curr ->
      (curr == null && dat == null) || (curr != null && curr.equals(dat))
    );
  }

}
