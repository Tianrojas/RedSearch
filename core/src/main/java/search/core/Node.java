package search.core;
public record Node<S,A>(S state, Node<S,A> parent, A action, double pathCost, int depth) {
    public static <S,A> Node<S,A> root(S s){ return new Node<>(s, null, null, 0.0, 0); }
}

