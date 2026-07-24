package com.muzzammil.dsajava.config;

import com.muzzammil.dsajava.domain.Problem;
import com.muzzammil.dsajava.domain.Progress;
import com.muzzammil.dsajava.domain.Topic;
import com.muzzammil.dsajava.domain.enums.Category;
import com.muzzammil.dsajava.domain.enums.Difficulty;
import com.muzzammil.dsajava.repository.ProblemRepository;
import com.muzzammil.dsajava.repository.ProgressRepository;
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
    private final ProgressRepository progressRepository;

    @Override
    public void run(String... args) {
        if (topicRepository.count() > 0) {
            return;
        }

        log.info("Seeding initial DSA topics...");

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

        Topic arrays = topics.get(0);
        Topic linkedLists = topics.get(2);
        Topic dp = topics.get(12);

        seedProblem(arrays,
                "Two Sum",
                "Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.",
                Difficulty.EASY,
                "https://leetcode.com/problems/two-sum/",
                "Input: nums = [2,7,11,15], target = 9\nOutput: [0,1]",
                "1 <= nums.length <= 10^4\n-10^9 <= nums[i] <= 10^9",
                "Think about using a HashMap to store visited elements.");

        seedProblem(linkedLists,
                "Reverse Linked List",
                "Given the head of a singly linked list, reverse the list, and return the reversed list.",
                Difficulty.EASY,
                "https://leetcode.com/problems/reverse-linked-list/",
                "Input: head = [1,2,3,4,5]\nOutput: [5,4,3,2,1]",
                "The number of nodes in the list is in range [0, 5000].",
                "Try both iterative (3 pointers) and recursive approaches.");

        seedProblem(dp,
                "Climbing Stairs",
                "You are climbing a staircase. It takes n steps to reach the top. Each time you can climb 1 or 2 steps. In how many distinct ways can you climb to the top?",
                Difficulty.EASY,
                "https://leetcode.com/problems/climbing-stairs/",
                "Input: n = 3\nOutput: 3 (1+1+1, 1+2, 2+1)",
                "1 <= n <= 45",
                "Notice the pattern: ways(n) = ways(n-1) + ways(n-2). Think Fibonacci.");

        log.info("Seeded {} topics and 3 sample problems.", topics.size());
    }

    private Topic topic(String name, String description, Category category) {
        return Topic.builder().name(name).description(description).category(category).build();
    }

    private void seedProblem(Topic topic, String title, String description,
                              Difficulty difficulty, String url, String examples,
                              String constraints, String hints) {
        Problem problem = problemRepository.save(Problem.builder()
                .title(title)
                .description(description)
                .difficulty(difficulty)
                .topic(topic)
                .leetcodeUrl(url)
                .examples(examples)
                .constraints(constraints)
                .hints(hints)
                .build());

        progressRepository.save(Progress.builder().problem(problem).build());
    }
}
