package apsd.classes.containers.deqs;

import apsd.classes.containers.collections.concretecollections.VList;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.List;
import apsd.interfaces.containers.deqs.Stack;

/** Object: Wrapper stack implementation. */
public class WStack<Data> implements Stack<WStack<Data>, Data> {
  // Must implement Stack.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */
  protected final List<?, Data> lst;

  public WStack() {
    this.lst = new VList<>();
  }

  public WStack(List<?, Data> lst) {
    if(lst == null) {
      throw new NullPointerException("List cannot be null!");
    }
    this.lst = lst;
  }

  public WStack(TraversableContainer<?, Data> con) {
    if(con == null) {
      throw new NullPointerException("Container cannot be null!");
    }
    this.lst = new VList<>();
    con.TraverseForward(dat -> { Push(dat); return false; });
  }

  public WStack(List<?, Data> lst, TraversableContainer<?, Data> con) {
    if(lst == null) {
      throw new NullPointerException("List cannot be null!");
    }
    if(con == null) {
      throw new NullPointerException("Container cannot be null!");
    }
    this.lst = lst;
    con.TraverseForward(dat -> { Push(dat); return false; });
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */
  @Override
  public Natural Size() {
    return lst.Size();
  }

  @Override
  public WStack<Data> Empty() {
    return new WStack<>(lst.Empty());
  }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */
  @Override
  public void Clear() {
    lst.Clear();
  }

  /* ************************************************************************ */
  /* Override specific member functions from Stack                            */
  /* ************************************************************************ */
  @Override
  public Data Top() {
    return lst.IsEmpty() ? null : lst.GetFirst();
  }

  @Override
  public void Pop() {
    if (!lst.IsEmpty()) {
      lst.RemoveFirst();
    }
  }

  @Override
  public Data TopNPop() {
    return lst.IsEmpty() ? null : lst.FirstNRemove();
  }

  @Override
  public void SwapTop(Data dat) {
    if (dat == null) return;
    if (lst.IsEmpty()) {
      lst.InsertFirst(dat);
    } else {
      lst.SetFirst(dat);
    }
  }

  @Override
  public Data TopNSwap(Data dat) {
    if (lst.IsEmpty()) {
      lst.InsertFirst(dat);
      return null;
    }
    Data top = lst.GetFirst();
    if (dat != null) {
      lst.SetFirst(dat);
    }
    return top;
  }

  @Override
  public void Push(Data dat) {
    if (dat == null) return;
    lst.InsertFirst(dat);
  }
}
