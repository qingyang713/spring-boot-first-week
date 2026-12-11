package com.example.first_week;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Practice {
    public static void main(String[] args) {
        // 1. List 增删改查 + 遍历
        List<String> names = new ArrayList<>();
        names.add("Tom");
        names.add("Jack");
        names.add("Tom");
        System.out.println(names.get(0));       // 取第一个
        System.out.println(names.size());       // 大小
        for (String n : names) System.out.println(n);  // 增强 for 遍历

        // 2. Set 去重
        Set<String> set = new HashSet<>(names);
        System.out.println(set);                // 只剩 Tom, Jack

        // 3. Map 存取
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Tom", 90);
        System.out.println(scores.get("Tom"));  // 90

        // 4. Stream 流水线
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> result = nums.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 2)
                .collect(Collectors.toList());
        System.out.println(result);             // [4, 8, 12]

        // 5. Optional
        String name = null;
        System.out.println(Optional.ofNullable(name).orElse("默认名字"));

        // 6
        List<String> words = Arrays.asList("apple", "banana", "cat");
        List<String> ans = words.stream()
                .filter(n -> n.length() >= 4)
                .map(n -> n.toUpperCase())
                .collect(Collectors.toList());
        System.out.println(ans);

        // 7
        String sentence = "hello world hello".toLowerCase();
        Map<String, Integer> counts = new HashMap<>();
        for (String word : sentence.split(" ")) {
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        };
        System.out.println(counts);

        // 8
        char[] chars = sentence.toCharArray();
        int left = 0, right = sentence.length() - 1;
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left ++;
            right --;
        }
        System.out.println(chars);
    }
}
