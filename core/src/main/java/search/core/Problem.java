package search.core;
import java.util.List;

public interface Problem<S,A> {
    S initialState();
    boolean isGoal(S s);
    List<A> actions(S s);
    S result(S s, A a);
    double stepCost(S s, A a, S t);
}

