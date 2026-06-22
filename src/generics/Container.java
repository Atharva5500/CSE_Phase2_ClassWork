package generics;

public interface Container<T extends Number & Comparable<Integer>> {
	void add(T data);
	T get();
}
