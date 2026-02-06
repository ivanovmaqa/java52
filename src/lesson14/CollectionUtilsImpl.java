package lesson14;

import java.util.*;

public class CollectionUtilsImpl implements CollectionUtils {
    @Override
    public Collection<Integer> union(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }

        Collection<Integer> result = new ArrayList<>();
        result.addAll(a);
        result.addAll(b);
        return result;
    }

    @Override
    public Collection<Integer> intersection(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }

        Collection<Integer> result = new ArrayList<>();

        for (Integer num : a) {
            if (b.contains(num)) {
                result.add(num);
            }
        }

        for (Integer num : b) {
            if (a.contains(num)) {
                result.add(num);
            }
        }

        return result;
    }

    @Override
    public Set<Integer> unionWithoutDuplicate(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }

        Set<Integer> set = new TreeSet<>();
        set.addAll(a);
        set.addAll(b);
        return set;
    }

    @Override
    public Set<Integer> intersectionWithoutDuplicate(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }

        Set<Integer> set = new TreeSet<>();

        for (Integer num : a) {
            if (b.contains(num)) {
                set.add(num);
            }
        }

        return set;
    }


    @Override
    public Collection<Integer> difference(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }

        Collection<Integer> result = new ArrayList<>();

        for (Integer num : a) {
            if (!b.contains(num)) {
                result.add(num);
            }
        }

        for (Integer num : b) {
            if (!a.contains(num)) {
                result.add(num);
            }
        }

        return result;
    }
}
