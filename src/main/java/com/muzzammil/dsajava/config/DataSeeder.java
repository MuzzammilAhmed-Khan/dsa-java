package com.muzzammil.dsajava.config;

import com.muzzammil.dsajava.domain.Problem;
import com.muzzammil.dsajava.domain.Progress;
import com.muzzammil.dsajava.domain.Solution;
import com.muzzammil.dsajava.domain.Topic;
import com.muzzammil.dsajava.domain.enums.Category;
import com.muzzammil.dsajava.domain.enums.Difficulty;
import com.muzzammil.dsajava.repository.ProblemRepository;
import com.muzzammil.dsajava.repository.ProgressRepository;
import com.muzzammil.dsajava.repository.SolutionRepository;
import com.muzzammil.dsajava.repository.TopicRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final TopicRepository topicRepository;
    private final ProblemRepository problemRepository;
    private final SolutionRepository solutionRepository;
    private final ProgressRepository progressRepository;

    @Override
    public void run(String... args) {
        if (topicRepository.count() > 0) {
            return;
        }

        log.info("Seeding initial DSA topics and problems...");

        List<Topic> topics = topicRepository.saveAll(List.of(
                topic("Arrays", "Contiguous memory, index-based access. Core of most interview problems.", Category.LINEAR),
                topic("Strings", "Character sequences — manipulation, pattern matching, parsing.", Category.LINEAR),
                topic("Linked Lists", "Dynamic node-based structures: singly, doubly, circular.", Category.LINEAR),
                topic("Stacks", "LIFO structure — used for expression evaluation, DFS, backtracking.", Category.LINEAR),
                topic("Queues", "FIFO structure — used for BFS, scheduling, sliding window.", Category.LINEAR),
                topic("Binary Trees", "Hierarchical node structure with at most two children.", Category.NON_LINEAR),
                topic("Binary Search Trees", "Ordered binary tree: left < root < right.", Category.NON_LINEAR),
                topic("Heaps", "Complete binary tree with heap property — used for priority queues.", Category.NON_LINEAR),
                topic("Graphs", "Nodes and edges — directed, undirected, weighted.", Category.NON_LINEAR),
                topic("Tries", "Prefix tree for efficient string storage and lookup.", Category.NON_LINEAR),
                topic("Sorting Algorithms", "Bubble, Selection, Insertion, Merge, Quick, Heap sort.", Category.ALGORITHM),
                topic("Searching Algorithms", "Linear search, Binary search and variants.", Category.ALGORITHM),
                topic("Dynamic Programming", "Optimal substructure + overlapping subproblems. Memoization vs Tabulation.", Category.ALGORITHM),
                topic("Greedy Algorithms", "Locally optimal choices leading to a global optimum.", Category.ALGORITHM),
                topic("Backtracking", "Explore all possibilities by building solutions incrementally.", Category.ALGORITHM),
                topic("Two Pointers", "Efficient traversal using two indices — shrinking window or same direction.", Category.ALGORITHM),
                topic("Sliding Window", "Fixed or variable window over a sequence for subarray/substring problems.", Category.ALGORITHM),
                topic("Recursion", "Functions that call themselves — base case + recursive case.", Category.ALGORITHM)
        ));

        Topic arrays           = topics.get(0);
        Topic strings          = topics.get(1);
        Topic linkedLists      = topics.get(2);
        Topic stacks           = topics.get(3);
        Topic queues           = topics.get(4);
        Topic binaryTrees      = topics.get(5);
        Topic bsts             = topics.get(6);
        Topic heaps            = topics.get(7);
        Topic graphs           = topics.get(8);
        Topic tries            = topics.get(9);
        Topic sorting          = topics.get(10);
        Topic searching        = topics.get(11);
        Topic dp               = topics.get(12);
        Topic greedy           = topics.get(13);
        Topic backtracking     = topics.get(14);
        Topic twoPointers      = topics.get(15);
        Topic slidingWindow    = topics.get(16);
        Topic recursion        = topics.get(17);

        // ── ARRAYS ────────────────────────────────────────────────────────────
        seed(arrays,
                "Two Sum",
                "Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target. You may assume that each input would have exactly one solution, and you may not use the same element twice.",
                Difficulty.EASY,
                "https://leetcode.com/problems/two-sum/",
                "Input: nums = [2,7,11,15], target = 9\nOutput: [0,1]\nExplanation: nums[0] + nums[1] = 2 + 7 = 9.\n\nInput: nums = [3,2,4], target = 6\nOutput: [1,2]",
                "2 <= nums.length <= 10^4\n-10^9 <= nums[i] <= 10^9\n-10^9 <= target <= 10^9\nOnly one valid answer exists.",
                "Think about using a HashMap to store visited elements and their indices. For each number, check if its complement (target - num) already exists in the map.",
                "HashMap Complement Lookup: Iterate once through the array. For each element, compute complement = target - nums[i]. If complement exists in the map, return its index and the current index. Otherwise, store nums[i] -> i in the map.",
                """
                class Solution {
                    public int[] twoSum(int[] nums, int target) {
                        Map<Integer, Integer> map = new HashMap<>();
                        for (int i = 0; i < nums.length; i++) {
                            int complement = target - nums[i];
                            if (map.containsKey(complement)) {
                                return new int[]{map.get(complement), i};
                            }
                            map.put(nums[i], i);
                        }
                        return new int[]{};
                    }
                }
                """,
                "O(n)",
                "O(n)");

        seed(arrays,
                "Maximum Subarray",
                "Given an integer array nums, find the subarray with the largest sum, and return its sum.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/maximum-subarray/",
                "Input: nums = [-2,1,-3,4,-1,2,1,-5,4]\nOutput: 6\nExplanation: The subarray [4,-1,2,1] has the largest sum 6.\n\nInput: nums = [1]\nOutput: 1",
                "1 <= nums.length <= 10^5\n-10^4 <= nums[i] <= 10^4",
                "Use Kadane's Algorithm. At each index, decide whether to extend the current subarray or start a new one. The current subarray sum is max(nums[i], currentSum + nums[i]).",
                "Kadane's Algorithm: Maintain a running currentSum and a globalMax. For each element, currentSum = max(element, currentSum + element). Update globalMax = max(globalMax, currentSum). This captures the maximum subarray ending at each position.",
                """
                class Solution {
                    public int maxSubArray(int[] nums) {
                        int currentSum = nums[0];
                        int maxSum = nums[0];
                        for (int i = 1; i < nums.length; i++) {
                            currentSum = Math.max(nums[i], currentSum + nums[i]);
                            maxSum = Math.max(maxSum, currentSum);
                        }
                        return maxSum;
                    }
                }
                """,
                "O(n)",
                "O(1)");

        seed(arrays,
                "Best Time to Buy and Sell Stock",
                "You are given an array prices where prices[i] is the price of a given stock on the ith day. You want to maximize your profit by choosing a single day to buy and a later day to sell. Return the maximum profit you can achieve. If you cannot achieve any profit, return 0.",
                Difficulty.EASY,
                "https://leetcode.com/problems/best-time-to-buy-and-sell-stock/",
                "Input: prices = [7,1,5,3,6,4]\nOutput: 5\nExplanation: Buy on day 2 (price=1), sell on day 5 (price=6), profit=5.\n\nInput: prices = [7,6,4,3,1]\nOutput: 0",
                "1 <= prices.length <= 10^5\n0 <= prices[i] <= 10^4",
                "Track the minimum price seen so far as you iterate. For each day, the best profit is currentPrice - minPrice. Keep updating the global maximum profit.",
                "Single Pass with Min Price Tracking: Keep track of minPrice (initialized to Integer.MAX_VALUE) and maxProfit (initialized to 0). For each price, update minPrice if current price is lower, then update maxProfit with price - minPrice.",
                """
                class Solution {
                    public int maxProfit(int[] prices) {
                        int minPrice = Integer.MAX_VALUE;
                        int maxProfit = 0;
                        for (int price : prices) {
                            if (price < minPrice) {
                                minPrice = price;
                            } else if (price - minPrice > maxProfit) {
                                maxProfit = price - minPrice;
                            }
                        }
                        return maxProfit;
                    }
                }
                """,
                "O(n)",
                "O(1)");

        seed(arrays,
                "Product of Array Except Self",
                "Given an integer array nums, return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i]. You must write an algorithm that runs in O(n) time and without using the division operation.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/product-of-array-except-self/",
                "Input: nums = [1,2,3,4]\nOutput: [24,12,8,6]\n\nInput: nums = [-1,1,0,-3,3]\nOutput: [0,0,9,0,0]",
                "2 <= nums.length <= 10^5\n-30 <= nums[i] <= 30\nThe product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.",
                "Use prefix and suffix product arrays. answer[i] = (product of all elements left of i) × (product of all elements right of i). You can do this in two passes without division.",
                "Prefix × Suffix Products Without Division: First pass builds prefix products into the result array (result[i] = product of nums[0..i-1]). Second pass multiplies each position by the suffix product (accumulated from the right), updating in-place with a running suffix variable.",
                """
                class Solution {
                    public int[] productExceptSelf(int[] nums) {
                        int n = nums.length;
                        int[] result = new int[n];

                        // First pass: prefix products
                        result[0] = 1;
                        for (int i = 1; i < n; i++) {
                            result[i] = result[i - 1] * nums[i - 1];
                        }

                        // Second pass: multiply by suffix products
                        int suffix = 1;
                        for (int i = n - 1; i >= 0; i--) {
                            result[i] *= suffix;
                            suffix *= nums[i];
                        }

                        return result;
                    }
                }
                """,
                "O(n)",
                "O(1)");

        // ── STRINGS ───────────────────────────────────────────────────────────
        seed(strings,
                "Valid Anagram",
                "Given two strings s and t, return true if t is an anagram of s, and false otherwise. An anagram is a word or phrase formed by rearranging the letters of a different word or phrase, using all the original letters exactly once.",
                Difficulty.EASY,
                "https://leetcode.com/problems/valid-anagram/",
                "Input: s = \"anagram\", t = \"nagaram\"\nOutput: true\n\nInput: s = \"rat\", t = \"car\"\nOutput: false",
                "1 <= s.length, t.length <= 5 * 10^4\ns and t consist of lowercase English letters.",
                "Since we only have lowercase English letters, use an integer array of size 26 as a frequency counter. Increment for each char in s, decrement for each char in t, then check all zeros.",
                "Character Frequency Array: Use int[26] where index = char - 'a'. Increment for chars in s, decrement for chars in t. If any count is non-zero, the strings are not anagrams. Early exit if lengths differ.",
                """
                class Solution {
                    public boolean isAnagram(String s, String t) {
                        if (s.length() != t.length()) return false;
                        int[] count = new int[26];
                        for (int i = 0; i < s.length(); i++) {
                            count[s.charAt(i) - 'a']++;
                            count[t.charAt(i) - 'a']--;
                        }
                        for (int c : count) {
                            if (c != 0) return false;
                        }
                        return true;
                    }
                }
                """,
                "O(n)",
                "O(1)");

        seed(strings,
                "Longest Substring Without Repeating Characters",
                "Given a string s, find the length of the longest substring without repeating characters.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/longest-substring-without-repeating-characters/",
                "Input: s = \"abcabcbb\"\nOutput: 3\nExplanation: The answer is \"abc\", with length 3.\n\nInput: s = \"bbbbb\"\nOutput: 1\n\nInput: s = \"pwwkew\"\nOutput: 3",
                "0 <= s.length <= 5 * 10^4\ns consists of English letters, digits, symbols and spaces.",
                "Use a sliding window approach with a HashMap storing the last seen index of each character. When a duplicate is found, move the left pointer past the previous occurrence.",
                "Sliding Window + HashMap: Maintain a window [left, right]. Use a HashMap to store the most recent index of each character. When s[right] was seen at index prev and prev >= left, shrink the window by setting left = prev + 1. Always update maxLength = max(maxLength, right - left + 1).",
                """
                class Solution {
                    public int lengthOfLongestSubstring(String s) {
                        Map<Character, Integer> map = new HashMap<>();
                        int maxLength = 0;
                        int left = 0;
                        for (int right = 0; right < s.length(); right++) {
                            char c = s.charAt(right);
                            if (map.containsKey(c) && map.get(c) >= left) {
                                left = map.get(c) + 1;
                            }
                            map.put(c, right);
                            maxLength = Math.max(maxLength, right - left + 1);
                        }
                        return maxLength;
                    }
                }
                """,
                "O(n)",
                "O(min(n,m))");

        seed(strings,
                "Valid Palindrome",
                "A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Given a string s, return true if it is a palindrome, or false otherwise.",
                Difficulty.EASY,
                "https://leetcode.com/problems/valid-palindrome/",
                "Input: s = \"A man, a plan, a canal: Panama\"\nOutput: true\n\nInput: s = \"race a car\"\nOutput: false\n\nInput: s = \" \"\nOutput: true",
                "1 <= s.length <= 2 * 10^5\ns consists only of printable ASCII characters.",
                "Use two pointers starting from both ends. Skip non-alphanumeric characters. Compare lowercase versions of alphanumeric characters. If they ever mismatch, return false.",
                "Two Pointers, Alphanumeric Only: Place left pointer at start and right pointer at end. Skip non-alphanumeric chars on both sides. Compare Character.toLowerCase() of both. Move pointers inward. Return true if all comparisons pass.",
                """
                class Solution {
                    public boolean isPalindrome(String s) {
                        int left = 0, right = s.length() - 1;
                        while (left < right) {
                            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) left++;
                            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;
                            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                                return false;
                            }
                            left++;
                            right--;
                        }
                        return true;
                    }
                }
                """,
                "O(n)",
                "O(1)");

        // ── LINKED LISTS ──────────────────────────────────────────────────────
        seed(linkedLists,
                "Reverse Linked List",
                "Given the head of a singly linked list, reverse the list, and return the reversed list.",
                Difficulty.EASY,
                "https://leetcode.com/problems/reverse-linked-list/",
                "Input: head = [1,2,3,4,5]\nOutput: [5,4,3,2,1]\n\nInput: head = [1,2]\nOutput: [2,1]",
                "The number of nodes in the list is in the range [0, 5000].\n-5000 <= Node.val <= 5000",
                "Use three pointers: prev (initially null), curr (initially head), and next. At each step: save next = curr.next, point curr.next = prev, advance prev = curr, advance curr = next.",
                "Iterative 3-Pointer Reversal: Maintain prev=null and curr=head. In each iteration, store next = curr.next, reverse the link (curr.next = prev), then advance both pointers. When curr becomes null, prev is the new head.",
                """
                // Definition for singly-linked list:
                // public class ListNode {
                //     int val;
                //     ListNode next;
                //     ListNode() {}
                //     ListNode(int val) { this.val = val; }
                //     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
                // }
                class Solution {
                    public ListNode reverseList(ListNode head) {
                        ListNode prev = null;
                        ListNode curr = head;
                        while (curr != null) {
                            ListNode next = curr.next;
                            curr.next = prev;
                            prev = curr;
                            curr = next;
                        }
                        return prev;
                    }
                }
                """,
                "O(n)",
                "O(1)");

        seed(linkedLists,
                "Linked List Cycle",
                "Given head, the head of a linked list, determine if the linked list has a cycle in it. There is a cycle if some node can be reached again by continuously following the next pointer. Return true if there is a cycle, otherwise false.",
                Difficulty.EASY,
                "https://leetcode.com/problems/linked-list-cycle/",
                "Input: head = [3,2,0,-4], pos = 1\nOutput: true\nExplanation: Tail connects to node at index 1.\n\nInput: head = [1,2], pos = 0\nOutput: true\n\nInput: head = [1], pos = -1\nOutput: false",
                "The number of nodes in the list is in the range [0, 10^4].\n-10^5 <= Node.val <= 10^5\npos is -1 or a valid index in the linked list.",
                "Use Floyd's cycle detection (tortoise and hare). Move slow pointer by 1 step and fast pointer by 2 steps. If they ever meet, there's a cycle. If fast reaches null, no cycle.",
                "Floyd's Slow/Fast Pointers: Initialize slow = head and fast = head. Advance slow by 1 and fast by 2 each iteration. If fast or fast.next is null, return false (no cycle). If slow == fast, return true (cycle detected).",
                """
                // Definition for singly-linked list:
                // class ListNode {
                //     int val;
                //     ListNode next;
                //     ListNode(int x) { val = x; next = null; }
                // }
                public class Solution {
                    public boolean hasCycle(ListNode head) {
                        ListNode slow = head;
                        ListNode fast = head;
                        while (fast != null && fast.next != null) {
                            slow = slow.next;
                            fast = fast.next.next;
                            if (slow == fast) return true;
                        }
                        return false;
                    }
                }
                """,
                "O(n)",
                "O(1)");

        seed(linkedLists,
                "Merge Two Sorted Lists",
                "You are given the heads of two sorted linked lists list1 and list2. Merge the two lists into one sorted list. The list should be made by splicing together the nodes of the first two lists. Return the head of the merged linked list.",
                Difficulty.EASY,
                "https://leetcode.com/problems/merge-two-sorted-lists/",
                "Input: list1 = [1,2,4], list2 = [1,3,4]\nOutput: [1,1,2,3,4,4]\n\nInput: list1 = [], list2 = []\nOutput: []\n\nInput: list1 = [], list2 = [0]\nOutput: [0]",
                "The number of nodes in both lists is in the range [0, 50].\n-100 <= Node.val <= 100\nBoth list1 and list2 are sorted in non-decreasing order.",
                "Use a dummy head node to simplify edge cases. Maintain a current pointer. At each step, attach the smaller of the two list heads to current, then advance that list. When one list is exhausted, attach the remainder of the other.",
                "Iterative Merge with Dummy Head: Create a dummy node and a current pointer. Compare list1.val and list2.val; attach the smaller node to current.next and advance the corresponding list pointer. After the loop, attach any remaining nodes. Return dummy.next.",
                """
                // Definition for singly-linked list:
                // public class ListNode {
                //     int val;
                //     ListNode next;
                //     ListNode() {}
                //     ListNode(int val) { this.val = val; }
                //     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
                // }
                class Solution {
                    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
                        ListNode dummy = new ListNode(0);
                        ListNode current = dummy;
                        while (list1 != null && list2 != null) {
                            if (list1.val <= list2.val) {
                                current.next = list1;
                                list1 = list1.next;
                            } else {
                                current.next = list2;
                                list2 = list2.next;
                            }
                            current = current.next;
                        }
                        current.next = (list1 != null) ? list1 : list2;
                        return dummy.next;
                    }
                }
                """,
                "O(m+n)",
                "O(1)");

        // ── STACKS ────────────────────────────────────────────────────────────
        seed(stacks,
                "Valid Parentheses",
                "Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid. An input string is valid if every open bracket is closed by the same type of bracket in the correct order.",
                Difficulty.EASY,
                "https://leetcode.com/problems/valid-parentheses/",
                "Input: s = \"()\"\nOutput: true\n\nInput: s = \"()[]{}\"\nOutput: true\n\nInput: s = \"(]\"\nOutput: false",
                "1 <= s.length <= 10^4\ns consists of parentheses only '()[]{}'.",
                "Push opening brackets onto a stack. For closing brackets, check if the top of the stack is the matching opening bracket. If not, or if the stack is empty, return false. At the end, the stack must be empty.",
                "Stack Push/Pop: For each character, if it's an opening bracket, push it. If it's a closing bracket, check if the stack is non-empty and the top matches the expected opening bracket. If either condition fails, return false. Return stack.isEmpty() at the end.",
                """
                class Solution {
                    public boolean isValid(String s) {
                        Deque<Character> stack = new ArrayDeque<>();
                        for (char c : s.toCharArray()) {
                            if (c == '(' || c == '{' || c == '[') {
                                stack.push(c);
                            } else {
                                if (stack.isEmpty()) return false;
                                char top = stack.pop();
                                if (c == ')' && top != '(') return false;
                                if (c == '}' && top != '{') return false;
                                if (c == ']' && top != '[') return false;
                            }
                        }
                        return stack.isEmpty();
                    }
                }
                """,
                "O(n)",
                "O(n)");

        seed(stacks,
                "Min Stack",
                "Design a stack that supports push, pop, top, and retrieving the minimum element in constant time. Implement the MinStack class with push(val), pop(), top(), and getMin() operations all in O(1) time.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/min-stack/",
                "Input: [\"MinStack\",\"push\",\"push\",\"push\",\"getMin\",\"pop\",\"top\",\"getMin\"]\n       [[],[-2],[0],[-3],[],[],[],[]]\nOutput: [null,null,null,null,-3,null,0,-2]",
                "At most 3 * 10^4 calls will be made to push, pop, top, and getMin.\npop, top and getMin operations will always be called on non-empty stacks.",
                "Maintain two stacks: a main stack and an auxiliary min-stack. The min-stack stores the current minimum at each level. When pushing, push min(val, minStack.peek()) onto the min-stack.",
                "Auxiliary Min-Stack: Maintain a regular stack and a minStack in parallel. On push(val): push val to main stack; push min(val, minStack.isEmpty() ? val : minStack.peek()) to minStack. On pop(): pop from both stacks. getMin() returns minStack.peek().",
                """
                class MinStack {
                    private Deque<Integer> stack;
                    private Deque<Integer> minStack;

                    public MinStack() {
                        stack = new ArrayDeque<>();
                        minStack = new ArrayDeque<>();
                    }

                    public void push(int val) {
                        stack.push(val);
                        int currentMin = minStack.isEmpty() ? val : Math.min(val, minStack.peek());
                        minStack.push(currentMin);
                    }

                    public void pop() {
                        stack.pop();
                        minStack.pop();
                    }

                    public int top() {
                        return stack.peek();
                    }

                    public int getMin() {
                        return minStack.peek();
                    }
                }
                """,
                "O(1) per operation",
                "O(n)");

        seed(stacks,
                "Daily Temperatures",
                "Given an array of integers temperatures representing daily temperatures, return an array answer such that answer[i] is the number of days you have to wait after the ith day to get a warmer temperature. If there is no future day with a warmer temperature, keep answer[i] = 0.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/daily-temperatures/",
                "Input: temperatures = [73,74,75,71,69,72,76,73]\nOutput: [1,1,4,2,1,1,0,0]\n\nInput: temperatures = [30,40,50,60]\nOutput: [1,1,1,0]",
                "1 <= temperatures.length <= 10^5\n30 <= temperatures[i] <= 100",
                "Use a monotonic decreasing stack that stores indices. For each temperature, pop all indices from the stack that have a lower temperature. The answer for a popped index i is currentIndex - i.",
                "Monotonic Decreasing Stack: Maintain a stack of indices where temperatures are in decreasing order. For each day i, while the stack is non-empty and temperatures[i] > temperatures[stack.peek()], pop the index j and set answer[j] = i - j. Push i onto the stack.",
                """
                class Solution {
                    public int[] dailyTemperatures(int[] temperatures) {
                        int n = temperatures.length;
                        int[] answer = new int[n];
                        Deque<Integer> stack = new ArrayDeque<>(); // stores indices
                        for (int i = 0; i < n; i++) {
                            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                                int j = stack.pop();
                                answer[j] = i - j;
                            }
                            stack.push(i);
                        }
                        return answer;
                    }
                }
                """,
                "O(n)",
                "O(n)");

        // ── QUEUES ────────────────────────────────────────────────────────────
        seed(queues,
                "Implement Queue using Stacks",
                "Implement a first in first out (FIFO) queue using only two stacks. The implemented queue should support all the functions of a normal queue: push, peek, pop, and empty.",
                Difficulty.EASY,
                "https://leetcode.com/problems/implement-queue-using-stacks/",
                "Input: [\"MyQueue\",\"push\",\"push\",\"peek\",\"pop\",\"empty\"]\n       [[],[1],[2],[],[],[]]\nOutput: [null,null,null,1,1,false]",
                "1 <= x <= 9\nAt most 100 calls will be made to push, pop, peek, and empty.\nAll the calls to pop and peek are valid.",
                "Use two stacks: an input stack and an output stack. Push always goes to the input stack. Pop/peek transfer all elements from input to output only when the output stack is empty (lazy transfer).",
                "Two Stacks, Lazy Transfer: inputStack receives all pushes. When pop() or peek() is called and outputStack is empty, pour all elements from inputStack into outputStack (reversing order). Pop/peek from outputStack. This gives O(1) amortized cost.",
                """
                class MyQueue {
                    private Deque<Integer> inputStack;
                    private Deque<Integer> outputStack;

                    public MyQueue() {
                        inputStack = new ArrayDeque<>();
                        outputStack = new ArrayDeque<>();
                    }

                    public void push(int x) {
                        inputStack.push(x);
                    }

                    public int pop() {
                        transfer();
                        return outputStack.pop();
                    }

                    public int peek() {
                        transfer();
                        return outputStack.peek();
                    }

                    public boolean empty() {
                        return inputStack.isEmpty() && outputStack.isEmpty();
                    }

                    private void transfer() {
                        if (outputStack.isEmpty()) {
                            while (!inputStack.isEmpty()) {
                                outputStack.push(inputStack.pop());
                            }
                        }
                    }
                }
                """,
                "O(1) amortized push/pop",
                "O(n)");

        seed(queues,
                "Design Circular Queue",
                "Design your implementation of the circular queue. The circular queue is a linear data structure in which the operations are performed based on FIFO principle, and the last position is connected back to the first position to make a circle. Implement MyCircularQueue(k), enQueue(value), deQueue(), Front(), Rear(), isEmpty(), isFull().",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/design-circular-queue/",
                "Input: [\"MyCircularQueue\",\"enQueue\",\"enQueue\",\"enQueue\",\"enQueue\",\"Rear\",\"isFull\",\"deQueue\",\"enQueue\",\"Rear\"]\n       [[3],[1],[2],[3],[4],[],[],[],[4],[]]\nOutput: [null,true,true,true,false,3,true,true,true,4]",
                "1 <= k <= 1000\n0 <= value <= 1000\nAt most 3000 calls will be made to enQueue, deQueue, Front, Rear, isEmpty, isFull.",
                "Use a fixed-size array with head and tail pointers and a size counter. Enqueue advances tail with modulo wrap. Dequeue advances head with modulo wrap. Size tracks current elements.",
                "Array with Head/Tail/Size: Allocate int[k]. head points to the front element, tail points to the next insertion position, size tracks count. enQueue: if full return false, else data[tail] = val, tail = (tail+1)%k, size++. deQueue: if empty return false, else head = (head+1)%k, size--.",
                """
                class MyCircularQueue {
                    private int[] data;
                    private int head;
                    private int tail;
                    private int size;
                    private int capacity;

                    public MyCircularQueue(int k) {
                        data = new int[k];
                        capacity = k;
                        head = 0;
                        tail = 0;
                        size = 0;
                    }

                    public boolean enQueue(int value) {
                        if (isFull()) return false;
                        data[tail] = value;
                        tail = (tail + 1) % capacity;
                        size++;
                        return true;
                    }

                    public boolean deQueue() {
                        if (isEmpty()) return false;
                        head = (head + 1) % capacity;
                        size--;
                        return true;
                    }

                    public int Front() {
                        return isEmpty() ? -1 : data[head];
                    }

                    public int Rear() {
                        return isEmpty() ? -1 : data[(tail - 1 + capacity) % capacity];
                    }

                    public boolean isEmpty() {
                        return size == 0;
                    }

                    public boolean isFull() {
                        return size == capacity;
                    }
                }
                """,
                "O(1)",
                "O(k)");

        // ── BINARY TREES ──────────────────────────────────────────────────────
        seed(binaryTrees,
                "Maximum Depth of Binary Tree",
                "Given the root of a binary tree, return its maximum depth. A binary tree's maximum depth is the number of nodes along the longest path from the root node down to the farthest leaf node.",
                Difficulty.EASY,
                "https://leetcode.com/problems/maximum-depth-of-binary-tree/",
                "Input: root = [3,9,20,null,null,15,7]\nOutput: 3\n\nInput: root = [1,null,2]\nOutput: 2",
                "The number of nodes in the tree is in the range [0, 10^4].\n-100 <= Node.val <= 100",
                "Use DFS recursion. The depth of a tree is 1 + max(depth of left subtree, depth of right subtree). Base case: null node has depth 0.",
                "DFS Recursion: maxDepth(root) returns 0 if root is null. Otherwise returns 1 + max(maxDepth(root.left), maxDepth(root.right)). This naturally recurses through every node and bubbles up the maximum depth.",
                """
                // Definition for a binary tree node:
                // public class TreeNode {
                //     int val;
                //     TreeNode left;
                //     TreeNode right;
                //     TreeNode() {}
                //     TreeNode(int val) { this.val = val; }
                //     TreeNode(int val, TreeNode left, TreeNode right) {
                //         this.val = val; this.left = left; this.right = right;
                //     }
                // }
                class Solution {
                    public int maxDepth(TreeNode root) {
                        if (root == null) return 0;
                        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
                    }
                }
                """,
                "O(n)",
                "O(h)");

        seed(binaryTrees,
                "Binary Tree Level Order Traversal",
                "Given the root of a binary tree, return the level order traversal of its nodes' values (i.e., from left to right, level by level).",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/binary-tree-level-order-traversal/",
                "Input: root = [3,9,20,null,null,15,7]\nOutput: [[3],[9,20],[15,7]]\n\nInput: root = [1]\nOutput: [[1]]\n\nInput: root = []\nOutput: []",
                "The number of nodes in the tree is in the range [0, 2000].\n-1000 <= Node.val <= 1000",
                "Use BFS with a queue. At each level, record the current size of the queue (that's how many nodes are on this level). Process exactly that many nodes, adding their children to the queue for the next level.",
                "BFS with Queue: Initialize a queue with root. While queue is non-empty, record levelSize = queue.size(). Process levelSize nodes: poll each, add its value to a level list, and enqueue its non-null children. Add the level list to the result.",
                """
                // Definition for a binary tree node:
                // public class TreeNode {
                //     int val;
                //     TreeNode left;
                //     TreeNode right;
                //     TreeNode() {}
                //     TreeNode(int val) { this.val = val; }
                //     TreeNode(int val, TreeNode left, TreeNode right) {
                //         this.val = val; this.left = left; this.right = right;
                //     }
                // }
                class Solution {
                    public List<List<Integer>> levelOrder(TreeNode root) {
                        List<List<Integer>> result = new ArrayList<>();
                        if (root == null) return result;
                        Queue<TreeNode> queue = new LinkedList<>();
                        queue.offer(root);
                        while (!queue.isEmpty()) {
                            int levelSize = queue.size();
                            List<Integer> level = new ArrayList<>();
                            for (int i = 0; i < levelSize; i++) {
                                TreeNode node = queue.poll();
                                level.add(node.val);
                                if (node.left != null) queue.offer(node.left);
                                if (node.right != null) queue.offer(node.right);
                            }
                            result.add(level);
                        }
                        return result;
                    }
                }
                """,
                "O(n)",
                "O(n)");

        seed(binaryTrees,
                "Diameter of Binary Tree",
                "Given the root of a binary tree, return the length of the diameter of the tree. The diameter of a binary tree is the length of the longest path between any two nodes in a tree. This path may or may not pass through the root.",
                Difficulty.EASY,
                "https://leetcode.com/problems/diameter-of-binary-tree/",
                "Input: root = [1,2,3,4,5]\nOutput: 3\nExplanation: The longest path is [4,2,1,3] or [5,2,1,3] with length 3.\n\nInput: root = [1,2]\nOutput: 1",
                "The number of nodes in the tree is in the range [1, 10^4].\n-100 <= Node.val <= 100",
                "Use DFS to compute the height of each subtree. For each node, the diameter through that node is leftHeight + rightHeight. Track the maximum diameter seen across all nodes using an instance variable.",
                "DFS, Track Max Depth: Use a helper dfs(node) that returns the height of the subtree. At each node, compute leftH = dfs(left) and rightH = dfs(right). Update maxDiameter = max(maxDiameter, leftH + rightH). Return 1 + max(leftH, rightH) as the height.",
                """
                // Definition for a binary tree node:
                // public class TreeNode {
                //     int val;
                //     TreeNode left;
                //     TreeNode right;
                //     TreeNode() {}
                //     TreeNode(int val) { this.val = val; }
                //     TreeNode(int val, TreeNode left, TreeNode right) {
                //         this.val = val; this.left = left; this.right = right;
                //     }
                // }
                class Solution {
                    private int maxDiameter = 0;

                    public int diameterOfBinaryTree(TreeNode root) {
                        dfs(root);
                        return maxDiameter;
                    }

                    private int dfs(TreeNode node) {
                        if (node == null) return 0;
                        int leftHeight = dfs(node.left);
                        int rightHeight = dfs(node.right);
                        maxDiameter = Math.max(maxDiameter, leftHeight + rightHeight);
                        return 1 + Math.max(leftHeight, rightHeight);
                    }
                }
                """,
                "O(n)",
                "O(h)");

        // ── BINARY SEARCH TREES ───────────────────────────────────────────────
        seed(bsts,
                "Validate Binary Search Tree",
                "Given the root of a binary tree, determine if it is a valid binary search tree (BST). A valid BST is defined as: the left subtree contains only nodes with keys less than the node's key; the right subtree contains only nodes with keys greater than the node's key; both subtrees must also be binary search trees.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/validate-binary-search-tree/",
                "Input: root = [2,1,3]\nOutput: true\n\nInput: root = [5,1,4,null,null,3,6]\nOutput: false\nExplanation: Root node's value is 5 but right child's value is 4.",
                "The number of nodes in the tree is in the range [1, 10^4].\n-2^31 <= Node.val <= 2^31 - 1",
                "Use recursive DFS with min and max bounds. When going left, the current node value becomes the new upper bound. When going right, the current node value becomes the new lower bound. Use Long.MIN_VALUE and Long.MAX_VALUE as initial bounds.",
                "Recursive with Min/Max Bounds: validate(node, min, max) returns false if node.val <= min or node.val >= max. Recurse with validate(node.left, min, node.val) and validate(node.right, node.val, max). Use Long bounds to handle Integer.MIN/MAX_VALUE edge cases.",
                """
                // Definition for a binary tree node:
                // public class TreeNode {
                //     int val;
                //     TreeNode left;
                //     TreeNode right;
                //     TreeNode() {}
                //     TreeNode(int val) { this.val = val; }
                //     TreeNode(int val, TreeNode left, TreeNode right) {
                //         this.val = val; this.left = left; this.right = right;
                //     }
                // }
                class Solution {
                    public boolean isValidBST(TreeNode root) {
                        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
                    }

                    private boolean validate(TreeNode node, long min, long max) {
                        if (node == null) return true;
                        if (node.val <= min || node.val >= max) return false;
                        return validate(node.left, min, node.val) &&
                               validate(node.right, node.val, max);
                    }
                }
                """,
                "O(n)",
                "O(h)");

        seed(bsts,
                "Kth Smallest Element in a BST",
                "Given the root of a binary search tree, and an integer k, return the kth smallest value (1-indexed) of all the values of the nodes in the tree.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/kth-smallest-element-in-a-bst/",
                "Input: root = [3,1,4,null,2], k = 1\nOutput: 1\n\nInput: root = [5,3,6,2,4,null,null,1], k = 3\nOutput: 3",
                "The number of nodes in the tree is n.\n1 <= k <= n <= 10^4\n0 <= Node.val <= 10^4",
                "Inorder traversal of a BST yields elements in sorted ascending order. Use iterative inorder traversal with a stack. Decrement k for each visited node. When k reaches 0, the current node is the answer.",
                "Iterative Inorder with Counter: Use a stack for iterative inorder traversal. Push left children until null. Pop and decrement k. If k == 0, return the node's value. Then move to the right child. This avoids storing all elements.",
                """
                // Definition for a binary tree node:
                // public class TreeNode {
                //     int val;
                //     TreeNode left;
                //     TreeNode right;
                //     TreeNode() {}
                //     TreeNode(int val) { this.val = val; }
                //     TreeNode(int val, TreeNode left, TreeNode right) {
                //         this.val = val; this.left = left; this.right = right;
                //     }
                // }
                class Solution {
                    public int kthSmallest(TreeNode root, int k) {
                        Deque<TreeNode> stack = new ArrayDeque<>();
                        TreeNode curr = root;
                        while (curr != null || !stack.isEmpty()) {
                            while (curr != null) {
                                stack.push(curr);
                                curr = curr.left;
                            }
                            curr = stack.pop();
                            k--;
                            if (k == 0) return curr.val;
                            curr = curr.right;
                        }
                        return -1;
                    }
                }
                """,
                "O(n)",
                "O(h)");

        // ── HEAPS ─────────────────────────────────────────────────────────────
        seed(heaps,
                "Kth Largest Element in an Array",
                "Given an integer array nums and an integer k, return the kth largest element in the array. Note that it is the kth largest element in the sorted order, not the kth distinct element.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/kth-largest-element-in-an-array/",
                "Input: nums = [3,2,1,5,6,4], k = 2\nOutput: 5\n\nInput: nums = [3,2,3,1,2,4,5,5,6], k = 4\nOutput: 4",
                "1 <= k <= nums.length <= 10^5\n-10^4 <= nums[i] <= 10^4",
                "Use a min-heap of size k. Iterate through all numbers. Add each to the heap. If heap size exceeds k, remove the minimum. At the end, the heap's minimum is the kth largest element.",
                "Min-Heap of Size k: Maintain a PriorityQueue (min-heap) of capacity k. For each num, offer it. If size > k, poll (removes smallest). After processing all nums, peek() gives the kth largest — all k items in the heap are larger than everything else.",
                """
                class Solution {
                    public int findKthLargest(int[] nums, int k) {
                        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
                        for (int num : nums) {
                            minHeap.offer(num);
                            if (minHeap.size() > k) {
                                minHeap.poll();
                            }
                        }
                        return minHeap.peek();
                    }
                }
                """,
                "O(n log k)",
                "O(k)");

        seed(heaps,
                "Top K Frequent Elements",
                "Given an integer array nums and an integer k, return the k most frequent elements. You may return the answer in any order.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/top-k-frequent-elements/",
                "Input: nums = [1,1,1,2,2,3], k = 2\nOutput: [1,2]\n\nInput: nums = [1], k = 1\nOutput: [1]",
                "1 <= nums.length <= 10^5\n-10^4 <= nums[i] <= 10^4\nk is in the range [1, the number of unique elements in the array]\nIt is guaranteed that the answer is unique.",
                "First count frequencies with a HashMap. Then use a min-heap of size k ordered by frequency. This keeps only the k most frequent elements. The heap's peek is always the least frequent among the top-k.",
                "HashMap + Min-Heap: Build a frequency map. Use a PriorityQueue ordered by frequency (ascending). For each entry, add to heap; if size > k, poll. Extract remaining elements from heap into result array.",
                """
                class Solution {
                    public int[] topKFrequent(int[] nums, int k) {
                        Map<Integer, Integer> freqMap = new HashMap<>();
                        for (int num : nums) {
                            freqMap.merge(num, 1, Integer::sum);
                        }

                        PriorityQueue<Integer> minHeap =
                            new PriorityQueue<>((a, b) -> freqMap.get(a) - freqMap.get(b));

                        for (int num : freqMap.keySet()) {
                            minHeap.offer(num);
                            if (minHeap.size() > k) {
                                minHeap.poll();
                            }
                        }

                        int[] result = new int[k];
                        for (int i = 0; i < k; i++) {
                            result[i] = minHeap.poll();
                        }
                        return result;
                    }
                }
                """,
                "O(n log k)",
                "O(n)");

        // ── GRAPHS ────────────────────────────────────────────────────────────
        seed(graphs,
                "Number of Islands",
                "Given an m x n 2D binary grid which represents a map of '1's (land) and '0's (water), return the number of islands. An island is surrounded by water and is formed by connecting adjacent lands horizontally or vertically.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/number-of-islands/",
                "Input: grid = [[\"1\",\"1\",\"1\",\"1\",\"0\"],[\"1\",\"1\",\"0\",\"1\",\"0\"],[\"1\",\"1\",\"0\",\"0\",\"0\"],[\"0\",\"0\",\"0\",\"0\",\"0\"]]\nOutput: 1\n\nInput: grid = [[\"1\",\"1\",\"0\",\"0\",\"0\"],[\"1\",\"1\",\"0\",\"0\",\"0\"],[\"0\",\"0\",\"1\",\"0\",\"0\"],[\"0\",\"0\",\"0\",\"1\",\"1\"]]\nOutput: 3",
                "m == grid.length\nn == grid[i].length\n1 <= m, n <= 300\ngrid[i][j] is '0' or '1'.",
                "Iterate through the grid. When you find a '1', increment island count and do a DFS/BFS to mark all connected '1's as visited (by changing them to '0'). This flood-fill prevents double-counting.",
                "DFS Flood Fill: For each cell (i,j) with grid[i][j] == '1', increment count and call dfs(grid, i, j) which sets grid[i][j] = '0' and recursively calls dfs on all 4 neighbors that are '1'. This marks the entire island as visited.",
                """
                class Solution {
                    public int numIslands(char[][] grid) {
                        int count = 0;
                        for (int i = 0; i < grid.length; i++) {
                            for (int j = 0; j < grid[0].length; j++) {
                                if (grid[i][j] == '1') {
                                    count++;
                                    dfs(grid, i, j);
                                }
                            }
                        }
                        return count;
                    }

                    private void dfs(char[][] grid, int i, int j) {
                        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] != '1') {
                            return;
                        }
                        grid[i][j] = '0'; // mark visited
                        dfs(grid, i + 1, j);
                        dfs(grid, i - 1, j);
                        dfs(grid, i, j + 1);
                        dfs(grid, i, j - 1);
                    }
                }
                """,
                "O(m×n)",
                "O(m×n)");

        seed(graphs,
                "Course Schedule",
                "There are a total of numCourses courses you have to take, labeled from 0 to numCourses - 1. You are given an array prerequisites where prerequisites[i] = [ai, bi] indicates that you must take course bi first if you want to take course ai. Return true if you can finish all courses, otherwise return false.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/course-schedule/",
                "Input: numCourses = 2, prerequisites = [[1,0]]\nOutput: true\nExplanation: Take course 0 first, then course 1.\n\nInput: numCourses = 2, prerequisites = [[1,0],[0,1]]\nOutput: false\nExplanation: Cycle detected.",
                "1 <= numCourses <= 2000\n0 <= prerequisites.length <= 5000\nprerequisites[i].length == 2\n0 <= ai, bi < numCourses\nAll the pairs prerequisites[i] are unique.",
                "Model courses as a directed graph. Detect if there is a cycle using DFS with 3-color marking: 0=unvisited, 1=visiting (in current DFS path), 2=visited (completely processed). If you encounter a node marked 1 during DFS, there is a cycle.",
                "Topological Sort / Cycle Detection with Colors: Build adjacency list. Use int[] color where 0=white(unvisited), 1=gray(in stack), 2=black(done). DFS: if color[node]==1 return true (cycle). If color[node]==2 return false. Set color=1, recurse neighbors, set color=2. Return canFinish = !anyCycleDetected.",
                """
                class Solution {
                    public boolean canFinish(int numCourses, int[][] prerequisites) {
                        List<List<Integer>> adj = new ArrayList<>();
                        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
                        for (int[] pre : prerequisites) adj.get(pre[1]).add(pre[0]);

                        int[] color = new int[numCourses]; // 0=unvisited, 1=visiting, 2=done

                        for (int i = 0; i < numCourses; i++) {
                            if (color[i] == 0 && hasCycle(adj, color, i)) return false;
                        }
                        return true;
                    }

                    private boolean hasCycle(List<List<Integer>> adj, int[] color, int node) {
                        color[node] = 1; // mark as visiting
                        for (int neighbor : adj.get(node)) {
                            if (color[neighbor] == 1) return true; // back edge = cycle
                            if (color[neighbor] == 0 && hasCycle(adj, color, neighbor)) return true;
                        }
                        color[node] = 2; // mark as done
                        return false;
                    }
                }
                """,
                "O(V+E)",
                "O(V+E)");

        // ── TRIES ─────────────────────────────────────────────────────────────
        seed(tries,
                "Implement Trie (Prefix Tree)",
                "A trie (pronounced as \"try\") or prefix tree is a tree data structure used to efficiently store and retrieve keys in a dataset of strings. Implement the Trie class: Trie() initializes the trie, insert(word) inserts word, search(word) returns true if word is in the trie, startsWith(prefix) returns true if any word has this prefix.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/implement-trie-prefix-tree/",
                "Input: [\"Trie\",\"insert\",\"search\",\"search\",\"startsWith\",\"insert\",\"search\"]\n       [[],[\"apple\"],[\"apple\"],[\"app\"],[\"app\"],[\"app\"],[\"app\"]]\nOutput: [null,null,true,false,true,null,true]",
                "1 <= word.length, prefix.length <= 2000\nword and prefix consist only of lowercase English letters.\nAt most 3 * 10^4 calls in total will be made.",
                "Each TrieNode has an array of 26 children (one per lowercase letter) and a boolean isEnd. insert traverses/creates nodes for each character. search traverses and checks isEnd. startsWith traverses without checking isEnd.",
                "TrieNode with children[26]: Each node stores children[26] and isEnd. insert: for each char c, if children[c-'a'] is null create new node, then traverse. Set isEnd=true at last node. search: traverse; return node != null && node.isEnd. startsWith: traverse; return node != null.",
                """
                class Trie {
                    private static class TrieNode {
                        TrieNode[] children = new TrieNode[26];
                        boolean isEnd = false;
                    }

                    private final TrieNode root;

                    public Trie() {
                        root = new TrieNode();
                    }

                    public void insert(String word) {
                        TrieNode node = root;
                        for (char c : word.toCharArray()) {
                            int idx = c - 'a';
                            if (node.children[idx] == null) {
                                node.children[idx] = new TrieNode();
                            }
                            node = node.children[idx];
                        }
                        node.isEnd = true;
                    }

                    public boolean search(String word) {
                        TrieNode node = traverse(word);
                        return node != null && node.isEnd;
                    }

                    public boolean startsWith(String prefix) {
                        return traverse(prefix) != null;
                    }

                    private TrieNode traverse(String s) {
                        TrieNode node = root;
                        for (char c : s.toCharArray()) {
                            int idx = c - 'a';
                            if (node.children[idx] == null) return null;
                            node = node.children[idx];
                        }
                        return node;
                    }
                }
                """,
                "O(m) per operation",
                "O(n×m)");

        // ── SORTING ALGORITHMS ────────────────────────────────────────────────
        seed(sorting,
                "Sort Colors",
                "Given an array nums with n objects colored red, white, or blue, represented by integers 0, 1, and 2, sort them in-place so that objects of the same color are adjacent, with the colors in the order red, white, and blue. You must solve this problem without using the library's sort function.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/sort-colors/",
                "Input: nums = [2,0,2,1,1,0]\nOutput: [0,0,1,1,2,2]\n\nInput: nums = [2,0,1]\nOutput: [0,1,2]",
                "n == nums.length\n1 <= n <= 300\nnums[i] is either 0, 1, or 2.",
                "Use the Dutch National Flag algorithm with 3 pointers: low (boundary for 0s), mid (current element), high (boundary for 2s). Swap 0s to the left, 2s to the right, 1s stay in the middle.",
                "Dutch National Flag 3-Pointer: Initialize low=0, mid=0, high=n-1. While mid <= high: if nums[mid]==0, swap(low,mid), low++, mid++. If nums[mid]==1, mid++. If nums[mid]==2, swap(mid,high), high-- (don't increment mid as swapped element is unexamined).",
                """
                class Solution {
                    public void sortColors(int[] nums) {
                        int low = 0, mid = 0, high = nums.length - 1;
                        while (mid <= high) {
                            if (nums[mid] == 0) {
                                swap(nums, low++, mid++);
                            } else if (nums[mid] == 1) {
                                mid++;
                            } else {
                                swap(nums, mid, high--);
                            }
                        }
                    }

                    private void swap(int[] nums, int i, int j) {
                        int temp = nums[i];
                        nums[i] = nums[j];
                        nums[j] = temp;
                    }
                }
                """,
                "O(n)",
                "O(1)");

        seed(sorting,
                "Merge Intervals",
                "Given an array of intervals where intervals[i] = [starti, endi], merge all overlapping intervals, and return an array of the non-overlapping intervals that cover all the intervals in the input.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/merge-intervals/",
                "Input: intervals = [[1,3],[2,6],[8,10],[15,18]]\nOutput: [[1,6],[8,10],[15,18]]\nExplanation: [1,3] and [2,6] overlap, merge to [1,6].\n\nInput: intervals = [[1,4],[4,5]]\nOutput: [[1,5]]",
                "1 <= intervals.length <= 10^4\nintervals[i].length == 2\n0 <= starti <= endi <= 10^4",
                "Sort intervals by start time. Then iterate: if the current interval's start <= the last merged interval's end, merge them by extending the end. Otherwise, add the current interval as a new merged interval.",
                "Sort by Start, Merge Overlaps: Sort intervals by start. Initialize result with the first interval. For each subsequent interval, if its start <= result.last.end, update result.last.end = max(result.last.end, interval.end). Otherwise, add interval to result.",
                """
                class Solution {
                    public int[][] merge(int[][] intervals) {
                        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
                        List<int[]> merged = new ArrayList<>();
                        merged.add(intervals[0]);
                        for (int i = 1; i < intervals.length; i++) {
                            int[] last = merged.get(merged.size() - 1);
                            if (intervals[i][0] <= last[1]) {
                                last[1] = Math.max(last[1], intervals[i][1]);
                            } else {
                                merged.add(intervals[i]);
                            }
                        }
                        return merged.toArray(new int[0][]);
                    }
                }
                """,
                "O(n log n)",
                "O(n)");

        // ── SEARCHING ALGORITHMS ──────────────────────────────────────────────
        seed(searching,
                "Binary Search",
                "Given an array of integers nums which is sorted in ascending order, and an integer target, write a function to search target in nums. If target exists, then return its index. Otherwise, return -1. You must write an algorithm with O(log n) runtime complexity.",
                Difficulty.EASY,
                "https://leetcode.com/problems/binary-search/",
                "Input: nums = [-1,0,3,5,9,12], target = 9\nOutput: 4\n\nInput: nums = [-1,0,3,5,9,12], target = 2\nOutput: -1",
                "1 <= nums.length <= 10^4\n-10^4 < nums[i], target < 10^4\nAll the integers in nums are unique.\nnums is sorted in ascending order.",
                "Use classic binary search: left=0, right=n-1. Compute mid = left + (right-left)/2. If nums[mid] == target, return mid. If nums[mid] < target, search right half (left=mid+1). Otherwise, search left half (right=mid-1).",
                "Classic Left/Right/Mid Binary Search: Initialize left=0, right=n-1. Loop while left<=right. Compute mid = left + (right-left)/2 to avoid overflow. Compare nums[mid] with target: return mid if equal, shrink to right half if less, shrink to left half if greater.",
                """
                class Solution {
                    public int search(int[] nums, int target) {
                        int left = 0, right = nums.length - 1;
                        while (left <= right) {
                            int mid = left + (right - left) / 2;
                            if (nums[mid] == target) return mid;
                            else if (nums[mid] < target) left = mid + 1;
                            else right = mid - 1;
                        }
                        return -1;
                    }
                }
                """,
                "O(log n)",
                "O(1)");

        seed(searching,
                "Search in Rotated Sorted Array",
                "There is an integer array nums sorted in ascending order (with distinct values). Prior to being passed to your function, nums is possibly rotated at an unknown pivot index. Given the array nums and an integer target, return the index of target if it is in nums, or -1 if it is not in nums. You must achieve O(log n) runtime complexity.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/search-in-rotated-sorted-array/",
                "Input: nums = [4,5,6,7,0,1,2], target = 0\nOutput: 4\n\nInput: nums = [4,5,6,7,0,1,2], target = 3\nOutput: -1\n\nInput: nums = [1], target = 3\nOutput: -1",
                "1 <= nums.length <= 5000\n-10^4 <= nums[i] <= 10^4\nAll values of nums are unique.\nnums is an ascending array that is possibly rotated.\n-10^4 <= target <= 10^4",
                "Modified binary search: at each mid point, one half is always sorted. Determine which half is sorted, then check if target lies in that sorted half. Narrow the search to the appropriate half.",
                "Modified Binary Search: At each step, check if left half [left..mid] is sorted (nums[left] <= nums[mid]). If target is in [nums[left], nums[mid]), search left. Otherwise search right. If right half is sorted and target is in (nums[mid], nums[right]], search right. Otherwise search left.",
                """
                class Solution {
                    public int search(int[] nums, int target) {
                        int left = 0, right = nums.length - 1;
                        while (left <= right) {
                            int mid = left + (right - left) / 2;
                            if (nums[mid] == target) return mid;

                            // Left half is sorted
                            if (nums[left] <= nums[mid]) {
                                if (target >= nums[left] && target < nums[mid]) {
                                    right = mid - 1;
                                } else {
                                    left = mid + 1;
                                }
                            } else {
                                // Right half is sorted
                                if (target > nums[mid] && target <= nums[right]) {
                                    left = mid + 1;
                                } else {
                                    right = mid - 1;
                                }
                            }
                        }
                        return -1;
                    }
                }
                """,
                "O(log n)",
                "O(1)");

        seed(searching,
                "Find First and Last Position of Element in Sorted Array",
                "Given an array of integers nums sorted in non-decreasing order, find the starting and ending position of a given target value. If target is not found in the array, return [-1, -1]. You must write an algorithm with O(log n) runtime complexity.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/",
                "Input: nums = [5,7,7,8,8,10], target = 8\nOutput: [3,4]\n\nInput: nums = [5,7,7,8,8,10], target = 6\nOutput: [-1,-1]\n\nInput: nums = [], target = 0\nOutput: [-1,-1]",
                "0 <= nums.length <= 10^5\n-10^9 <= nums[i] <= 10^9\nnums is a non-decreasing integer array.\n-10^9 <= target <= 10^9",
                "Run binary search twice: once to find the leftmost (first) position and once to find the rightmost (last) position. For the first position, when nums[mid] == target, record mid and continue searching left. For the last, record mid and continue searching right.",
                "Two Binary Searches: findFirst: standard binary search but when nums[mid] == target, record result = mid and set right = mid - 1 to keep searching left. findLast: when nums[mid] == target, record result = mid and set left = mid + 1 to keep searching right.",
                """
                class Solution {
                    public int[] searchRange(int[] nums, int target) {
                        return new int[]{findFirst(nums, target), findLast(nums, target)};
                    }

                    private int findFirst(int[] nums, int target) {
                        int left = 0, right = nums.length - 1, result = -1;
                        while (left <= right) {
                            int mid = left + (right - left) / 2;
                            if (nums[mid] == target) { result = mid; right = mid - 1; }
                            else if (nums[mid] < target) left = mid + 1;
                            else right = mid - 1;
                        }
                        return result;
                    }

                    private int findLast(int[] nums, int target) {
                        int left = 0, right = nums.length - 1, result = -1;
                        while (left <= right) {
                            int mid = left + (right - left) / 2;
                            if (nums[mid] == target) { result = mid; left = mid + 1; }
                            else if (nums[mid] < target) left = mid + 1;
                            else right = mid - 1;
                        }
                        return result;
                    }
                }
                """,
                "O(log n)",
                "O(1)");

        // ── DYNAMIC PROGRAMMING ───────────────────────────────────────────────
        seed(dp,
                "Climbing Stairs",
                "You are climbing a staircase. It takes n steps to reach the top. Each time you can climb 1 or 2 steps. In how many distinct ways can you climb to the top?",
                Difficulty.EASY,
                "https://leetcode.com/problems/climbing-stairs/",
                "Input: n = 2\nOutput: 2\nExplanation: 1+1, 2\n\nInput: n = 3\nOutput: 3\nExplanation: 1+1+1, 1+2, 2+1",
                "1 <= n <= 45",
                "Notice that ways(n) = ways(n-1) + ways(n-2) — it's the Fibonacci sequence. Use two variables instead of an array to track the last two values. Base cases: ways(1) = 1, ways(2) = 2.",
                "Fibonacci DP with Two Variables: Instead of building a full DP array, keep two variables: prev2 (ways to reach n-2) and prev1 (ways to reach n-1). For each step from 3 to n, current = prev1 + prev2. Shift: prev2 = prev1, prev1 = current.",
                """
                class Solution {
                    public int climbStairs(int n) {
                        if (n <= 2) return n;
                        int prev2 = 1, prev1 = 2;
                        for (int i = 3; i <= n; i++) {
                            int current = prev1 + prev2;
                            prev2 = prev1;
                            prev1 = current;
                        }
                        return prev1;
                    }
                }
                """,
                "O(n)",
                "O(1)");

        seed(dp,
                "House Robber",
                "You are a professional robber planning to rob houses along a street. Each house has a certain amount of money stashed. Adjacent houses have security systems connected. If two adjacent houses are broken into on the same night, it will alert the police. Given an integer array nums representing the amount of money of each house, return the maximum amount of money you can rob tonight without alerting the police.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/house-robber/",
                "Input: nums = [1,2,3,1]\nOutput: 4\nExplanation: Rob house 1 (1) then house 3 (3). Total = 4.\n\nInput: nums = [2,7,9,3,1]\nOutput: 12\nExplanation: Rob house 1 (2) + house 3 (9) + house 5 (1) = 12.",
                "1 <= nums.length <= 100\n0 <= nums[i] <= 400",
                "For each house, you either rob it (add its value to max rob 2 houses back) or skip it (take the max from the previous house). dp[i] = max(dp[i-1], dp[i-2] + nums[i]). Optimize to O(1) space with two variables.",
                "DP dp[i] = max(dp[i-1], dp[i-2]+nums[i]): Use two variables prev2 and prev1. For each house value, compute current = max(prev1, prev2 + value). Shift: prev2 = prev1, prev1 = current. This captures the optimal choice at every house.",
                """
                class Solution {
                    public int rob(int[] nums) {
                        if (nums.length == 1) return nums[0];
                        int prev2 = 0, prev1 = 0;
                        for (int num : nums) {
                            int current = Math.max(prev1, prev2 + num);
                            prev2 = prev1;
                            prev1 = current;
                        }
                        return prev1;
                    }
                }
                """,
                "O(n)",
                "O(1)");

        seed(dp,
                "Coin Change",
                "You are given an integer array coins representing coins of different denominations and an integer amount representing a total amount of money. Return the fewest number of coins that you need to make up that amount. If that amount of money cannot be made up by any combination of the coins, return -1. You may use an infinite number of each kind of coin.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/coin-change/",
                "Input: coins = [1,5,11], amount = 11\nOutput: 2\nExplanation: 11 = 11\n\nInput: coins = [2], amount = 3\nOutput: -1\n\nInput: coins = [1], amount = 0\nOutput: 0",
                "1 <= coins.length <= 12\n1 <= coins[i] <= 2^31 - 1\n0 <= amount <= 10^4",
                "Use bottom-up DP. dp[i] = minimum coins needed to make amount i. Initialize dp[0] = 0 and all others to amount+1 (infinity). For each amount from 1 to amount, try all coins: dp[i] = min(dp[i], dp[i - coin] + 1) if i >= coin.",
                "Bottom-Up DP, Min Coins: Create dp[amount+1] initialized to amount+1 (representing infinity). Set dp[0]=0. For each i from 1 to amount, for each coin, if coin <= i: dp[i] = min(dp[i], dp[i-coin]+1). Return dp[amount] if <= amount, else -1.",
                """
                class Solution {
                    public int coinChange(int[] coins, int amount) {
                        int[] dp = new int[amount + 1];
                        Arrays.fill(dp, amount + 1);
                        dp[0] = 0;
                        for (int i = 1; i <= amount; i++) {
                            for (int coin : coins) {
                                if (coin <= i) {
                                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                                }
                            }
                        }
                        return dp[amount] > amount ? -1 : dp[amount];
                    }
                }
                """,
                "O(n×amount)",
                "O(amount)");

        seed(dp,
                "Longest Common Subsequence",
                "Given two strings text1 and text2, return the length of their longest common subsequence. If there is no common subsequence, return 0. A subsequence is a sequence that appears in the same relative order but not necessarily contiguous.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/longest-common-subsequence/",
                "Input: text1 = \"abcde\", text2 = \"ace\"\nOutput: 3\nExplanation: The LCS is \"ace\" with length 3.\n\nInput: text1 = \"abc\", text2 = \"abc\"\nOutput: 3\n\nInput: text1 = \"abc\", text2 = \"def\"\nOutput: 0",
                "1 <= text1.length, text2.length <= 1000\ntext1 and text2 consist of only lowercase English characters.",
                "Use a 2D DP table where dp[i][j] = LCS of text1[0..i-1] and text2[0..j-1]. If characters match: dp[i][j] = dp[i-1][j-1] + 1. Otherwise: dp[i][j] = max(dp[i-1][j], dp[i][j-1]). Initialize with 0s.",
                "2D DP Table: Build dp[m+1][n+1] where m=text1.length, n=text2.length. Fill row by row. If text1.charAt(i-1)==text2.charAt(j-1): dp[i][j]=dp[i-1][j-1]+1. Else dp[i][j]=max(dp[i-1][j], dp[i][j-1]). Answer is dp[m][n].",
                """
                class Solution {
                    public int longestCommonSubsequence(String text1, String text2) {
                        int m = text1.length(), n = text2.length();
                        int[][] dp = new int[m + 1][n + 1];
                        for (int i = 1; i <= m; i++) {
                            for (int j = 1; j <= n; j++) {
                                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                                    dp[i][j] = dp[i - 1][j - 1] + 1;
                                } else {
                                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                                }
                            }
                        }
                        return dp[m][n];
                    }
                }
                """,
                "O(m×n)",
                "O(m×n)");

        // ── GREEDY ALGORITHMS ─────────────────────────────────────────────────
        seed(greedy,
                "Jump Game",
                "You are given an integer array nums. You are initially positioned at the array's first index, and each element in the array represents your maximum jump length at that position. Return true if you can reach the last index, or false otherwise.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/jump-game/",
                "Input: nums = [2,3,1,1,4]\nOutput: true\nExplanation: Jump 1 step from index 0 to 1, then 3 steps to the last index.\n\nInput: nums = [3,2,1,0,4]\nOutput: false\nExplanation: You will always arrive at index 3 which has max jump of 0.",
                "1 <= nums.length <= 10^4\n0 <= nums[i] <= 10^5",
                "Greedy: track the maximum index you can currently reach (maxReach). For each index i, if i > maxReach you're stuck. Otherwise update maxReach = max(maxReach, i + nums[i]). If maxReach >= last index, return true.",
                "Track maxReach Greedily: Initialize maxReach = 0. Iterate i from 0 to n-1. If i > maxReach, return false (can't reach this index). Update maxReach = max(maxReach, i + nums[i]). If maxReach >= n-1 at any point, return true.",
                """
                class Solution {
                    public boolean canJump(int[] nums) {
                        int maxReach = 0;
                        for (int i = 0; i < nums.length; i++) {
                            if (i > maxReach) return false;
                            maxReach = Math.max(maxReach, i + nums[i]);
                        }
                        return true;
                    }
                }
                """,
                "O(n)",
                "O(1)");

        seed(greedy,
                "Task Scheduler",
                "Given a characters array tasks representing the tasks a CPU needs to do, where each letter represents a different task, and a non-negative integer n representing the cooldown interval between two same tasks. Return the minimum number of intervals the CPU will take to finish all the given tasks. The CPU can be idle if there is no task to do.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/task-scheduler/",
                "Input: tasks = [\"A\",\"A\",\"A\",\"B\",\"B\",\"B\"], n = 2\nOutput: 8\nExplanation: A -> B -> idle -> A -> B -> idle -> A -> B\n\nInput: tasks = [\"A\",\"A\",\"A\",\"A\",\"A\",\"A\",\"B\",\"C\",\"D\",\"E\",\"F\",\"G\"], n = 2\nOutput: 16",
                "1 <= task.length <= 10^4\ntasks[i] is upper-case English letter.\nThe integer n is in the range [0, 100].",
                "The most frequent task determines the minimum time. If maxFreq appears f times, we need at least (f-1)*(n+1)+1 slots. But if there are tasks with the same max frequency, add them to the last slot. Answer = max(tasks.length, (maxFreq-1)*(n+1)+countOfMaxFreq).",
                "Max Frequency Task Determines Idle Slots: Count frequencies. Find maxFreq and how many tasks share it (countMaxFreq). Formula: minTime = max(tasks.length, (maxFreq - 1) * (n + 1) + countMaxFreq). The formula accounts for the grid of cycles with idle slots, and the last clause handles ties.",
                """
                class Solution {
                    public int leastInterval(char[] tasks, int n) {
                        int[] freq = new int[26];
                        for (char task : tasks) freq[task - 'A']++;
                        Arrays.sort(freq);
                        int maxFreq = freq[25];
                        int countMaxFreq = 0;
                        for (int f : freq) if (f == maxFreq) countMaxFreq++;
                        return Math.max(tasks.length, (maxFreq - 1) * (n + 1) + countMaxFreq);
                    }
                }
                """,
                "O(n)",
                "O(1)");

        // ── BACKTRACKING ──────────────────────────────────────────────────────
        seed(backtracking,
                "Subsets",
                "Given an integer array nums of unique elements, return all possible subsets (the power set). The solution set must not contain duplicate subsets. Return the solution in any order.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/subsets/",
                "Input: nums = [1,2,3]\nOutput: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]\n\nInput: nums = [0]\nOutput: [[],[0]]",
                "1 <= nums.length <= 10\n-10 <= nums[i] <= 10\nAll the numbers of nums are unique.",
                "Use backtracking: maintain a current list. At each step, add the current state to result, then for each index from start to end, add nums[i] to current, recurse with start=i+1, then remove nums[i] (backtrack).",
                "Backtracking Add/Remove: backtrack(start, current): add a copy of current to result. Loop i from start to nums.length-1: add nums[i], recurse with i+1, remove nums[i]. This generates all 2^n subsets by exploring each element's include/exclude decision.",
                """
                class Solution {
                    public List<List<Integer>> subsets(int[] nums) {
                        List<List<Integer>> result = new ArrayList<>();
                        backtrack(nums, 0, new ArrayList<>(), result);
                        return result;
                    }

                    private void backtrack(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
                        result.add(new ArrayList<>(current));
                        for (int i = start; i < nums.length; i++) {
                            current.add(nums[i]);
                            backtrack(nums, i + 1, current, result);
                            current.remove(current.size() - 1);
                        }
                    }
                }
                """,
                "O(2^n)",
                "O(2^n)");

        seed(backtracking,
                "Permutations",
                "Given an array nums of distinct integers, return all the possible permutations. You can return the answer in any order.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/permutations/",
                "Input: nums = [1,2,3]\nOutput: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]\n\nInput: nums = [0,1]\nOutput: [[0,1],[1,0]]",
                "1 <= nums.length <= 6\n-10 <= nums[i] <= 10\nAll the integers of nums are unique.",
                "Use backtracking with a boolean used[] array to track which elements are already in the current permutation. When current.size() == nums.length, add a copy to results. Otherwise, try all unused elements.",
                "Backtracking with used[]: backtrack(current, used): if current.size()==n, add copy to result. For each i from 0 to n-1, if !used[i]: mark used[i]=true, add nums[i], recurse, remove nums[i], mark used[i]=false. Generates all n! permutations.",
                """
                class Solution {
                    public List<List<Integer>> permute(int[] nums) {
                        List<List<Integer>> result = new ArrayList<>();
                        backtrack(nums, new boolean[nums.length], new ArrayList<>(), result);
                        return result;
                    }

                    private void backtrack(int[] nums, boolean[] used, List<Integer> current, List<List<Integer>> result) {
                        if (current.size() == nums.length) {
                            result.add(new ArrayList<>(current));
                            return;
                        }
                        for (int i = 0; i < nums.length; i++) {
                            if (!used[i]) {
                                used[i] = true;
                                current.add(nums[i]);
                                backtrack(nums, used, current, result);
                                current.remove(current.size() - 1);
                                used[i] = false;
                            }
                        }
                    }
                }
                """,
                "O(n!×n)",
                "O(n!)");

        // ── TWO POINTERS ──────────────────────────────────────────────────────
        seed(twoPointers,
                "Remove Duplicates from Sorted Array",
                "Given an integer array nums sorted in non-decreasing order, remove the duplicates in-place such that each unique element appears only once. The relative order of the elements should be kept the same. Return k after placing the final result in the first k slots of nums.",
                Difficulty.EASY,
                "https://leetcode.com/problems/remove-duplicates-from-sorted-array/",
                "Input: nums = [1,1,2]\nOutput: 2, nums = [1,2,_]\n\nInput: nums = [0,0,1,1,1,2,2,3,3,4]\nOutput: 5, nums = [0,1,2,3,4,_,_,_,_,_]",
                "1 <= nums.length <= 3 * 10^4\n-100 <= nums[i] <= 100\nnums is sorted in non-decreasing order.",
                "Use a slow pointer k that tracks where the next unique element should go. Use a fast pointer i that scans through all elements. When nums[i] != nums[k-1], copy nums[i] to nums[k] and increment k.",
                "Slow/Fast Pointers: Initialize k=1 (position for next unique element). For i from 1 to n-1: if nums[i] != nums[k-1], set nums[k]=nums[i] and k++. Return k. The array's first k elements contain all unique values in order.",
                """
                class Solution {
                    public int removeDuplicates(int[] nums) {
                        int k = 1;
                        for (int i = 1; i < nums.length; i++) {
                            if (nums[i] != nums[k - 1]) {
                                nums[k++] = nums[i];
                            }
                        }
                        return k;
                    }
                }
                """,
                "O(n)",
                "O(1)");

        seed(twoPointers,
                "3Sum",
                "Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, j != k, and nums[i] + nums[j] + nums[k] == 0. Notice that the solution set must not contain duplicate triplets.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/3sum/",
                "Input: nums = [-1,0,1,2,-1,-4]\nOutput: [[-1,-1,2],[-1,0,1]]\n\nInput: nums = [0,1,1]\nOutput: []\n\nInput: nums = [0,0,0]\nOutput: [[0,0,0]]",
                "3 <= nums.length <= 3000\n-10^5 <= nums[i] <= 10^5",
                "Sort the array. Fix the first element with index i. Use two pointers left=i+1 and right=n-1 to find pairs that sum to -nums[i]. Skip duplicates for all three pointers to avoid duplicate triplets.",
                "Sort + Two Pointers: Sort nums. For each i (skip duplicates, stop at n-2), set left=i+1, right=n-1. While left<right: if sum==0, record triplet, skip duplicate lefts and rights, advance both. If sum<0, left++. If sum>0, right--.",
                """
                class Solution {
                    public List<List<Integer>> threeSum(int[] nums) {
                        Arrays.sort(nums);
                        List<List<Integer>> result = new ArrayList<>();
                        for (int i = 0; i < nums.length - 2; i++) {
                            if (i > 0 && nums[i] == nums[i - 1]) continue; // skip duplicates
                            int left = i + 1, right = nums.length - 1;
                            while (left < right) {
                                int sum = nums[i] + nums[left] + nums[right];
                                if (sum == 0) {
                                    result.add(List.of(nums[i], nums[left], nums[right]));
                                    while (left < right && nums[left] == nums[left + 1]) left++;
                                    while (left < right && nums[right] == nums[right - 1]) right--;
                                    left++;
                                    right--;
                                } else if (sum < 0) {
                                    left++;
                                } else {
                                    right--;
                                }
                            }
                        }
                        return result;
                    }
                }
                """,
                "O(n²)",
                "O(1)");

        seed(twoPointers,
                "Container With Most Water",
                "You are given an integer array height of length n. There are n vertical lines drawn such that the two endpoints of the ith line are (i, 0) and (i, height[i]). Find two lines that together with the x-axis form a container, such that the container contains the most water. Return the maximum amount of water a container can store.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/container-with-most-water/",
                "Input: height = [1,8,6,2,5,4,8,3,7]\nOutput: 49\nExplanation: Lines at index 1 (height=8) and 8 (height=7), width=7, area=49.\n\nInput: height = [1,1]\nOutput: 1",
                "n == height.length\n2 <= n <= 10^5\n0 <= height[i] <= 10^4",
                "Start with the widest container (left=0, right=n-1). The area is min(height[left], height[right]) * (right-left). To potentially find a larger area, move the pointer with the smaller height inward.",
                "Two Pointers Shrink from Ends: Initialize left=0, right=n-1, maxWater=0. Each iteration: area = min(h[left], h[right]) * (right-left), update maxWater. Move the pointer with the smaller height inward (it can only hurt to keep the shorter line). Stop when left>=right.",
                """
                class Solution {
                    public int maxArea(int[] height) {
                        int left = 0, right = height.length - 1;
                        int maxWater = 0;
                        while (left < right) {
                            int area = Math.min(height[left], height[right]) * (right - left);
                            maxWater = Math.max(maxWater, area);
                            if (height[left] < height[right]) {
                                left++;
                            } else {
                                right--;
                            }
                        }
                        return maxWater;
                    }
                }
                """,
                "O(n)",
                "O(1)");

        // ── SLIDING WINDOW ────────────────────────────────────────────────────
        seed(slidingWindow,
                "Maximum Average Subarray I",
                "You are given an integer array nums consisting of n elements, and an integer k. Find a contiguous subarray whose length is equal to k that has the maximum average value and return this value. Any answer with a calculation error less than 10^-5 will be accepted.",
                Difficulty.EASY,
                "https://leetcode.com/problems/maximum-average-subarray-i/",
                "Input: nums = [1,12,-5,-6,50,3], k = 4\nOutput: 12.75000\nExplanation: Maximum average is (12-5-6+50)/4 = 51/4 = 12.75\n\nInput: nums = [5], k = 1\nOutput: 5.00000",
                "n == nums.length\n1 <= k <= n <= 10^5\n-10^4 <= nums[i] <= 10^4",
                "Compute the sum of the first k elements. Slide the window right: add the new element and subtract the leftmost. Track the maximum sum seen. Return maxSum / k.",
                "Fixed Window Sum: Compute windowSum of nums[0..k-1]. Set maxSum = windowSum. For i from k to n-1: windowSum += nums[i] - nums[i-k]. Update maxSum. Return (double) maxSum / k.",
                """
                class Solution {
                    public double findMaxAverage(int[] nums, int k) {
                        int windowSum = 0;
                        for (int i = 0; i < k; i++) windowSum += nums[i];
                        int maxSum = windowSum;
                        for (int i = k; i < nums.length; i++) {
                            windowSum += nums[i] - nums[i - k];
                            maxSum = Math.max(maxSum, windowSum);
                        }
                        return (double) maxSum / k;
                    }
                }
                """,
                "O(n)",
                "O(1)");

        seed(slidingWindow,
                "Minimum Size Subarray Sum",
                "Given an array of positive integers nums and a positive integer target, return the minimal length of a subarray whose sum is greater than or equal to target. If there is no such subarray, return 0 instead.",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/minimum-size-subarray-sum/",
                "Input: target = 7, nums = [2,3,1,2,4,3]\nOutput: 2\nExplanation: The subarray [4,3] has the minimal length of 2.\n\nInput: target = 4, nums = [1,4,4]\nOutput: 1\n\nInput: target = 11, nums = [1,1,1,1,1,1,1,1]\nOutput: 0",
                "1 <= target <= 10^9\n1 <= nums.length <= 10^5\n1 <= nums[i] <= 10^4",
                "Use a variable sliding window. Expand the window by adding elements on the right. When the window sum >= target, try to shrink from the left, updating the minimum length each time.",
                "Variable Window Shrink: Maintain left pointer and windowSum. For each right, add nums[right] to windowSum. While windowSum >= target: update minLen = min(minLen, right-left+1), subtract nums[left], left++. Return minLen if updated, else 0.",
                """
                class Solution {
                    public int minSubArrayLen(int target, int[] nums) {
                        int left = 0, windowSum = 0, minLen = Integer.MAX_VALUE;
                        for (int right = 0; right < nums.length; right++) {
                            windowSum += nums[right];
                            while (windowSum >= target) {
                                minLen = Math.min(minLen, right - left + 1);
                                windowSum -= nums[left++];
                            }
                        }
                        return minLen == Integer.MAX_VALUE ? 0 : minLen;
                    }
                }
                """,
                "O(n)",
                "O(1)");

        // ── RECURSION ─────────────────────────────────────────────────────────
        seed(recursion,
                "Fibonacci Number",
                "The Fibonacci numbers, commonly denoted F(n) form a sequence called the Fibonacci sequence such that each number is the sum of the two preceding ones, starting from 0 and 1. Given n, calculate F(n).",
                Difficulty.EASY,
                "https://leetcode.com/problems/fibonacci-number/",
                "Input: n = 2\nOutput: 1\nExplanation: F(2) = F(1) + F(0) = 1 + 0 = 1.\n\nInput: n = 3\nOutput: 2\n\nInput: n = 4\nOutput: 3",
                "0 <= n <= 30",
                "Use memoized recursion. Create a memo array initialized to -1. Before computing fib(n), check if memo[n] is already set. If so, return it. Otherwise compute, store in memo[n], and return.",
                "Memoized Recursion with int[] memo: Initialize memo[n+1] filled with -1. fib(n): if n<=1 return n. If memo[n] != -1 return memo[n]. Else compute memo[n] = fib(n-1) + fib(n-2) and return memo[n]. Avoids recomputing subproblems.",
                """
                class Solution {
                    private int[] memo;

                    public int fib(int n) {
                        memo = new int[n + 1];
                        Arrays.fill(memo, -1);
                        return fibHelper(n);
                    }

                    private int fibHelper(int n) {
                        if (n <= 1) return n;
                        if (memo[n] != -1) return memo[n];
                        memo[n] = fibHelper(n - 1) + fibHelper(n - 2);
                        return memo[n];
                    }
                }
                """,
                "O(n)",
                "O(n)");

        seed(recursion,
                "Pow(x, n)",
                "Implement pow(x, n), which calculates x raised to the power n (i.e., x^n).",
                Difficulty.MEDIUM,
                "https://leetcode.com/problems/powx-n/",
                "Input: x = 2.00000, n = 10\nOutput: 1024.00000\n\nInput: x = 2.10000, n = 3\nOutput: 9.26100\n\nInput: x = 2.00000, n = -2\nOutput: 0.25000\nExplanation: 2^-2 = 1/4 = 0.25",
                "-100.0 < x < 100.0\n-2^31 <= n <= 2^31-1\nn is an integer.\nEither x is not zero or n != 0.\n-10^4 <= x^n <= 10^4",
                "Use fast exponentiation by squaring. If n is even: x^n = (x^(n/2))^2. If n is odd: x^n = x * x^(n-1). Handle negative n by computing 1/x and using |n|. Use long to avoid overflow on n = Integer.MIN_VALUE.",
                "Fast Exponentiation by Squaring: myPow(x, n): if n<0, return 1/myPow(x,-n) using long to avoid MIN_VALUE overflow. Base: if n==0 return 1. If n is even: half = myPow(x, n/2); return half*half. If odd: return x * myPow(x, n-1). This gives O(log n) depth.",
                """
                class Solution {
                    public double myPow(double x, int n) {
                        return fastPow(x, (long) n);
                    }

                    private double fastPow(double x, long n) {
                        if (n == 0) return 1.0;
                        if (n < 0) return 1.0 / fastPow(x, -n);
                        if (n % 2 == 0) {
                            double half = fastPow(x, n / 2);
                            return half * half;
                        } else {
                            return x * fastPow(x, n - 1);
                        }
                    }
                }
                """,
                "O(log n)",
                "O(log n)");

        long problemCount = problemRepository.count();
        log.info("Seeded {} topics and {} problems with solutions.", topics.size(), problemCount);
    }

    private Topic topic(String name, String description, Category category) {
        return Topic.builder().name(name).description(description).category(category).build();
    }

    private void seed(Topic topic, String title, String description, Difficulty difficulty,
                      String leetcodeUrl, String examples, String constraints, String hints,
                      String approach, String code, String timeComplexity, String spaceComplexity) {
        Problem p = problemRepository.save(Problem.builder()
                .title(title).description(description).difficulty(difficulty)
                .topic(topic).leetcodeUrl(leetcodeUrl).examples(examples)
                .constraints(constraints).hints(hints).build());
        progressRepository.save(Progress.builder().problem(p).build());
        solutionRepository.save(Solution.builder()
                .problem(p).approach(approach).code(code)
                .timeComplexity(timeComplexity).spaceComplexity(spaceComplexity).build());
    }
}
