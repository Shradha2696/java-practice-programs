package Tier2;

import java.io.CharConversionException;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Practice template for String coding questions 31-45.
 *
 * Replace the placeholder code inside each method with your own logic.
 * The main method already contains test data and calls every method.
 */
public class StringCodingPractice {


    // 31. Reverse a String without using built-in reverse.
    public String reverseString(String input) {


        return IntStream.range(0, input.length())
                .mapToObj(i -> String.valueOf(input.charAt(input.length() - 1 - i)))
                .collect(Collectors.joining());
    }

    // 32. Reverse each word of a sentence.
    // Example: "Java is fun" -> "avaJ si nuf"
    public String reverseEachWord(String sentence) {

        return Arrays.stream(sentence.split(" "))
                .map(i -> new StringBuilder(i).reverse()).collect(Collectors.joining(" "));
    }

    // 33. Reverse the order of words in a sentence.
    // Example: "Java is fun" -> "fun is Java"
    public String reverseWordOrder(String sentence) {

        List<String> words = Arrays.stream(sentence.trim().split("\\s+"))
                .collect(Collectors.toList());

        Collections.reverse(words);

        return words.stream()
                .collect(Collectors.joining(" "));
    }

    // 34. Check whether a String is a palindrome.
    public boolean isPalindrome(String input) {
        return IntStream.range(0, input.length()/2).
                allMatch(i->input.charAt(i)==input.charAt(input.length()-i-1));
    }

    // 35. Check whether two Strings are anagrams.
    public boolean areAnagrams(String first, String second) {
        String s1=first.chars().sorted().mapToObj(a->String.valueOf((char)a)).collect(Collectors.joining());
        String s2= second.chars().sorted().mapToObj(a->String.valueOf((char)a)).collect(Collectors.joining());
        return s1.equals(s2);
    }

    // 36. Find the first character that occurs only once.
    // Return null if no unique character exists.
    public Character findFirstUniqueCharacter(String input) {

       char ch= input.chars().mapToObj(c->(char) c).
                collect(Collectors.groupingBy
                        (Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().
               filter(entry -> entry.getValue() == 1).map(Map.Entry::getKey)
               .findFirst().orElse(null);
        return ch;
    }

    // 37. Find the longest substring containing no repeated characters.
    public String findLongestSubstringWithoutRepeatingCharacters(String input) {
        // TODO: Write your logic here.
        return "";
    }

    // 38. Find the longest common prefix in an array of Strings.
    public String findLongestCommonPrefix(String[] words) {
        // TODO: Write your logic here.
        return "";
    }

    // 39. Count vowels and consonants.
    // Suggested result: {vowels=3, consonants=7}
    public Map<String, Long> countVowelsAndConsonants(String input) {
        List<Character> list=List.of('a','e','i','o','u');
        Map<String, Long> counts = new LinkedHashMap<>();
        long value=input.chars().mapToObj(c->(char)c).filter(s->list.contains(s)).count();
        counts.put("vowels", value);
        counts.put("consonants", input.length()-value-1);
        return counts;
    }

    // 40. Remove duplicate characters while preserving original order.
    public String removeDuplicateCharacters(String input) {
        return input.chars().distinct().mapToObj(c->String.valueOf((char)c)).
                collect(Collectors.joining());
    }

    // 41. Return only duplicate characters and their occurrence counts.
    // Suggested result for "programming": {r=2, g=2, m=2}
    public Map<Character, Long> findDuplicateCharactersAndCounts(String input) {
        Map<Character, Long> frequencyMap =  input.chars().mapToObj(c->(char) c).
                collect(Collectors.groupingBy
                        (Function.identity(),LinkedHashMap::new,Collectors.counting()));
        return frequencyMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (oldValue, newValue) -> oldValue,
                        LinkedHashMap::new
                ));

    }

    // 42. Check whether one String is a rotation of another.
    public boolean isRotation(String first, String second) {
        return first.length() == second.length()
                && (first + first).contains(second);
    }

    // 43. Compress consecutive characters.
    // Example: "aaabbcccc" -> "a3b2c4"
    public String compressString(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        int count = 1;

        for (int i = 1; i <= input.length(); i++) {
            if (i < input.length() && input.charAt(i) == input.charAt(i - 1)) {
                count++;
            } else {
                result.append(input.charAt(i - 1));
                if (count > 1) {
                    result.append(count);
                }
                count = 1;
            }
        }

        return result.toString();
    }

    // 44. Find the most frequently occurring character.
    // Return null for an empty String.
    public Character findMostFrequentCharacter(String input) {
       return input.chars().mapToObj(c->(char)c).
                collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().max(Comparator.comparingLong(Map.Entry::getValue)).map(Map.Entry::getKey).orElse(null);

    }

    // 45. Find all permutations of a String.
    public List<String> findAllPermutations(String input) {
        // TODO: Write your logic here.
        return Collections.emptyList();
    }
    // 46. Check whether one String is a rotation of another.
    public String stringRotation(String first, int n) {
        n=n% first.length();
        return first.substring(n) + first.substring(0, n);
    }

    public static void main(String[] args) {
        StringCodingPractice practice = new StringCodingPractice();

        System.out.println("31. Reversed string: "
                + practice.reverseString("Hello Java"));

        System.out.println("32. Reversed words: "
                + practice.reverseEachWord("Java makes coding fun"));

        System.out.println("33. Reversed word order: "
                + practice.reverseWordOrder("Java makes coding fun"));

        System.out.println("34. Is palindrome: "
                + practice.isPalindrome("madam"));

        System.out.println("35. Are anagrams: "
                + practice.areAnagrams("listen", "silent"));

        System.out.println("36. First unique character: "
                + practice.findFirstUniqueCharacter("swiss"));

        System.out.println("37. Longest substring without repeating characters: "
                + practice.findLongestSubstringWithoutRepeatingCharacters("abcabcbb"));

        String[] words = {"flower", "flow", "flight"};
        System.out.println("38. Longest common prefix: "
                + practice.findLongestCommonPrefix(words));

        System.out.println("39. Vowel and consonant counts: "
                + practice.countVowelsAndConsonants("Hello World"));

        System.out.println("40. After removing duplicate characters: "
                + practice.removeDuplicateCharacters("programming"));

        System.out.println("41. Duplicate characters and counts: "
                + practice.findDuplicateCharactersAndCounts("programming"));

        System.out.println("42. Is string rotation: "
                + practice.isRotation("waterbottle", "erbottlewat"));

        System.out.println("43. Compressed string: "
                + practice.compressString("abbcccc"));

        System.out.println("44. Most frequently occurring character: "
                + practice.findMostFrequentCharacter("successes"));

        System.out.println("45. All permutations: "
                + practice.findAllPermutations("ABC"));
        System.out.println("46. String rotation: "
                + practice.stringRotation("Shradha", 8));
    }
}
