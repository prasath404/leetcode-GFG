    class Solution {
        public String reverseWords(String s) {
            List<String> list = Arrays.asList(s.trim().split("\\s+"));
            return IntStream.range(0,list.size())
                .mapToObj(i->list.get(list.size()-1-i))
                .collect(Collectors.joining(" "));
        }
    }