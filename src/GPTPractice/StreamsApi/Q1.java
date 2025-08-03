package GPTPractice.StreamsApi;
/*
1. What is the Stream API?
A Stream is a sequence of elements supporting sequential and parallel aggregate operations.

Think of it like a pipeline of operations to transform data (filter, map, collect, etc.) on Collections, arrays, or I/O sources.

💡 2. Why Stream API?
Declarative: Focus on what to do, not how to do it.

Chainable: Can apply multiple operations in one flow.

Lazy Evaluation: Operations are only triggered by terminal operations.

Parallelization: Easy parallel processing with .parallelStream().

⚙️ 3. Key Concepts
Operation Type	Examples	Description
Intermediate (lazy)	map(), filter(), sorted()	Transformations
Terminal (eager)	collect(), forEach(), count()	Triggers processing
Short-circuiting	limit(), anyMatch()	Stops early if condition met

💻 4. Stream API in Action
🔸 Example: Basic Flow
List<string> names = Arrays.asList("Shubham","Amit","Riya","Aman");

List<String> filtered = names.stream().filter(name->name.startsWith("A").map(String::toUpperCase).sorted().collect(Collectors.toList());
 sout(filtered);
 */
/*
5. Commonly Used Stream Methods
Method	Purpose
filter(Predicate)	Keep elements that match condition
map(Function)	Transform each element
sorted() / sorted(Comparator)	Sort elements
limit(n)	Keep only first n elements
distinct()	Remove duplicates
collect(Collectors.toList())	Convert Stream to List
count()	Count elements
forEach(Consumer)	Do something with each element
anyMatch(), allMatch(), noneMatch()	Boolean conditions
 */

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//✅ Double all even numbers in a list and return as new list.
public class Q1 {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,5,6);

        List<Integer> result = nums.stream()
                .filter(n->n%2==0).map(n->n*2).collect(Collectors.toList());

        System.out.println(result);

        List<String> names = Arrays.asList("Shubham","Amit","Riya","Aman");

        List<String> filtered = names.stream().filter(name->name.startsWith("A")).map(String::toUpperCase).sorted().collect(Collectors.toList());
        System.out.println(filtered);
    }
}
/*
.

🧠 Interview Questions
Q1: Difference between map() and flatMap()?
map() transforms each element into a stream.

flatMap() flattens nested streams into a single stream.

Q2: Is Stream reusable?
❌ No. A stream is consumed once.

✅ Solution: Create a new stream each time if needed.

📝 Tips
Prefer stream() for sequential, parallelStream() for multicore performance.

Streams do not modify the source collection.

Use method references (String::toUpperCase) when possible.


 */