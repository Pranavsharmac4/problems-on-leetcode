class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> on = new TreeSet<>();
        for (int x : bulbs)
            if (!on.remove(x))
                on.add(x);

        return new ArrayList<>(on);
    }
}