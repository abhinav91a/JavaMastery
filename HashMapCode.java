import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/*
 * HashMap hashes each key to a bucket, then uses equals to distinguish keys
 * that land in the same bucket. Average get/put/remove time is O(1); collisions
 * can make operations slower. It resizes when entries pass capacity * load
 * factor (default load factor is 0.75).
 *
 * Keys must have consistent equals/hashCode implementations. Do not mutate
 * fields used by either method while a key is in the map.
 *
 * HashMap is not thread-safe. Its iterators are fail-fast on a best-effort
 * basis, not a concurrency mechanism. Use ConcurrentHashMap for typical
 * concurrent access, or synchronize access to a shared map.
 */
public class HashMapCode {

    public static void main(String[] args) {
        hashInfo();
    }

    public static void hashInfo() {
        basicOperations();
        traversal();
        functionalUpdates();
        keyEquality();
        orderingAndImmutability();
        bankInterviewReconciliation();
    }

    private static void basicOperations() {
        System.out.println("== Create, read, update, and delete ==");

        // HashMap is a generic Map implementation: keys and values have declared types.
        // The constructor accepts initial bucket capacity and load factor.
        Map<String, Integer> scores = new HashMap<>(16, 0.75f);
        scores.put("Ada", 95);
        scores.put("Linus", 88);
        scores.put("Grace", 91);

        // put returns the old value when an equal key already exists.
        Integer previousScore = scores.put("Ada", 97);
        System.out.println("Previous Ada score: " + previousScore);
        System.out.println("Current scores: " + scores);
        System.out.println("Score for Grace: " + scores.get("Grace"));
        System.out.println("Unknown key: " + scores.get("ram"));
        System.out.println("Unknown key with default: " + scores.getOrDefault("ram", 0));
        System.out.println("Has Linus: " + scores.containsKey("Linus"));
        System.out.println("Has score 91: " + scores.containsValue(91));
        System.out.println("Size: " + scores.size() + ", empty: " + scores.isEmpty());

        scores.putIfAbsent("Linus", 100);
        scores.replace("Linus", 90);
        System.out.println("After putIfAbsent and replace: " + scores);
        Map<String, Integer> copy = new HashMap<>(scores);
        System.out.println("Copy equals original: " + copy.equals(scores));
        System.out.println("Removed Grace: " + scores.remove("Grace"));
        System.out.println("Removed Ada only if score matches: " + scores.remove("Ada", 97));

        // HashMap permits one null key and any number of null values.
        scores.put(null, 0);
        scores.put("Not graded", null);
        System.out.println("Null key value: " + scores.get(null));
        System.out.println("Not graded is present: " + scores.containsKey("Not graded"));
        System.out.println("Not graded value: " + scores.get("Not graded"));

        scores.clear();
        System.out.println("After clear, empty: " + scores.isEmpty());
    }

    private static void traversal() {
        System.out.println("\n== Traversal ==");
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Mina", 28);
        ages.put("Ravi", 34);
        ages.put("Jo", 25);

        // HashMap makes no iteration-order guarantee. Use entrySet for key/value pairs.
        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println(entry.getKey() + " is " + entry.getValue());
        }

        System.out.println("Keys: " + ages.keySet());
        System.out.println("Values: " + ages.values());
        ages.forEach((name, age) -> System.out.println(name + " -> " + age));
    }

    private static void functionalUpdates() {
        System.out.println("\n== Conditional and functional updates ==");
        Map<String, List<String>> groups = new HashMap<>();
        groups.computeIfAbsent("fruit", ignored -> new ArrayList<>()).add("apple");
        groups.computeIfAbsent("fruit", ignored -> new ArrayList<>()).add("pear");
        System.out.println("Groups: " + groups);

        Map<String, Integer> counts = new HashMap<>();
        counts.put("java", 1);
        counts.merge("java", 1, Integer::sum);
        counts.merge("maps", 1, Integer::sum);
        counts.computeIfPresent("java", (key, value) -> value + 1);
        counts.compute("maps", (key, value) -> value == null ? 1 : value + 1);
        counts.replaceAll((key, value) -> value * 10);
        System.out.println("Counts: " + counts);
    }

    private static void keyEquality() {
        System.out.println("\n== Custom key equality ==");
        Map<StudentKey, String> students = new HashMap<>();
        students.put(new StudentKey(42), "Sam");
        System.out.println("Lookup with a different key object: " + students.get(new StudentKey(42)));
    }

    private static void orderingAndImmutability() {
        System.out.println("\n== Related map implementations ==");

        // LinkedHashMap retains insertion order, unlike HashMap. It is useful
        // when predictable iteration order matters; it can also be configured
        // for access order, such as when implementing a simple LRU cache.
        Map<String, Integer> insertionOrder = new LinkedHashMap<>();
        insertionOrder.put("second", 2);
        insertionOrder.put("first", 1);
        System.out.println("LinkedHashMap preserves insertion order: " + insertionOrder);

        // TreeMap keeps keys sorted by their natural order (or a supplied
        // Comparator). Basic lookup and update operations are O(log n), rather
        // than HashMap's expected O(1); keys must be mutually comparable.
        Map<String, Integer> sortedKeys = new TreeMap<>();
        sortedKeys.put("second", 2);
        sortedKeys.put("first", 1);
        System.out.println("TreeMap sorts keys: " + sortedKeys);

        // Map.of is a concise way to create a small, unmodifiable map. It
        // rejects null keys/values and duplicate keys; put/remove will fail.
        Map<String, Integer> fixedMap = Map.of("one", 1, "two", 2);
        System.out.println("Map.of creates an unmodifiable map: " + fixedMap);
    }

    /*
     * Interview-practice exercise (not a claim about a specific Citi question):
     * reconcile a transaction feed, ignore exact duplicate transaction IDs,
     * reject conflicting duplicates, and aggregate credits/debits per account.
     * HashMap gives expected O(n) total processing time; the TreeMap copy makes
     * the final report deterministic and sorted by account ID.
     */
    private static void bankInterviewReconciliation() {
        System.out.println("\n== Interview practice: transaction reconciliation ==");

        List<Transaction> feed = List.of(
                new Transaction("TX-101", "AC-200", TransactionType.CREDIT, "1500.00"),
                new Transaction("TX-102", "AC-200", TransactionType.DEBIT, "125.50"),
                new Transaction("TX-103", "AC-100", TransactionType.DEBIT, "700.00"),
                new Transaction("TX-104", "AC-100", TransactionType.CREDIT, "1000.00"),
                new Transaction("TX-102", "AC-200", TransactionType.DEBIT, "125.50"),
                new Transaction("TX-105", "AC-200", TransactionType.DEBIT, "80.00")
        );

        Map<String, Transaction> transactionsById = new HashMap<>();
        Map<String, AccountSummary> summariesByAccount = new HashMap<>();
        int duplicateCount = 0;

        for (Transaction transaction : feed) {
            Transaction previous = transactionsById.putIfAbsent(transaction.id, transaction);
            if (previous != null) {
                if (!previous.hasSameDetails(transaction)) {
                    throw new IllegalArgumentException(
                            "Conflicting data for transaction ID: " + transaction.id);
                }
                duplicateCount++;
                continue;
            }

            summariesByAccount
                    .computeIfAbsent(transaction.accountId, AccountSummary::new)
                    .include(transaction);
        }

        System.out.println("Duplicate rows ignored: " + duplicateCount);
        System.out.println("Account summaries (sorted by account ID):");
        for (AccountSummary summary : new TreeMap<>(summariesByAccount).values()) {
            System.out.println(summary);
        }
    }

    private static final class StudentKey {
        private final int id;

        private StudentKey(int id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StudentKey)) {
                return false;
            }
            StudentKey that = (StudentKey) other;
            return id == that.id;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
    }

    private enum TransactionType {
        CREDIT,
        DEBIT
    }

    private static final class Transaction {
        private final String id;
        private final String accountId;
        private final TransactionType type;
        private final BigDecimal amount;

        private Transaction(String id, String accountId, TransactionType type, String amount) {
            this.id = requireText(id, "id");
            this.accountId = requireText(accountId, "accountId");
            this.type = Objects.requireNonNull(type, "type");
            this.amount = new BigDecimal(amount);
            if (this.amount.signum() <= 0) {
                throw new IllegalArgumentException("Transaction amount must be positive");
            }
        }

        private boolean hasSameDetails(Transaction other) {
            return accountId.equals(other.accountId)
                    && type == other.type
                    && amount.compareTo(other.amount) == 0;
        }

        private static String requireText(String value, String fieldName) {
            Objects.requireNonNull(value, fieldName);
            if (value.isBlank()) {
                throw new IllegalArgumentException(fieldName + " must not be blank");
            }
            return value;
        }
    }

    private static final class AccountSummary {
        private final String accountId;
        private BigDecimal credits = BigDecimal.ZERO;
        private BigDecimal debits = BigDecimal.ZERO;
        private int transactionCount;
        private Transaction largestDebit;

        private AccountSummary(String accountId) {
            this.accountId = accountId;
        }

        private void include(Transaction transaction) {
            transactionCount++;
            if (transaction.type == TransactionType.CREDIT) {
                credits = credits.add(transaction.amount);
            } else {
                debits = debits.add(transaction.amount);
                if (largestDebit == null || transaction.amount.compareTo(largestDebit.amount) > 0) {
                    largestDebit = transaction;
                }
            }
        }

        @Override
        public String toString() {
            BigDecimal balanceChange = credits.subtract(debits);
            String largestDebitText = largestDebit == null
                    ? "none"
                    : largestDebit.amount.toPlainString() + " (" + largestDebit.id + ")";
            return accountId
                    + ": credits=" + credits.toPlainString()
                    + ", debits=" + debits.toPlainString()
                    + ", net change=" + balanceChange.toPlainString()
                    + ", transactions=" + transactionCount
                    + ", largest debit=" + largestDebitText;
        }
    }
}
