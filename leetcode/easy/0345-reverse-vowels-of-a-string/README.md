# Reverse Vowels of a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s`, reverse only all the vowels in the string and return it.

The vowels are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`, and they can appear in both lower and upper cases, more than once.

 

Original
Java
 **Example 1:** 

 **Input:** s = "IceCreAm"

 **Output:** "AceCreIm"

 **Explanation:** 

The vowels in `s` are `['I', 'e', 'e', 'A']`. On reversing the vowels, s becomes `"AceCreIm"`.

 **Example 2:** 

 **Input:** s = "leetcode"

 **Output:** "leotcede"

 

 **Constraints:** 

- `1 <= s.length <= 3 * 105`
- `s` consist of **printable ASCII** characters.

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 65.09%)  
**Memory:** 46.1 MB (beats 60.89%)  
**Submitted:** 2026-12-27T06:45:43.614Z  

```java
class Solution {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();

        int left=0; 
        int right=arr.length-1;

        while(left<right){

            while(left<right && ! isVowel(arr[left])){
                left++;
            }
            while(left<right && ! isVowel(arr[right])){
                right--;
            }
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    
    return new String(arr);

    }

    private boolean isVowel(char ch){
        return "aeiouAEIOU".indexOf(ch)!=-1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/reverse-vowels-of-a-string/)