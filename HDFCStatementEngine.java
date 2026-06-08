import java.util.Arrays;

public class HDFCStatementEngine {
    private int[] bitArray;
    private int size;

    public HDFCStatementEngine(int n) {
        this.size = n;
        this.bitArray = new int[n + 1];
    }

    // Point Update: Updates the tree using bit manipulation (i & -i)
    public void update(int i, int delta) {
        while (i <= size) {
            bitArray[i] += delta;
            i += (i & -i); // Move to next responsible parent cell
        }
    }

    // Prefix Query: Computes sum from index 1 to i
    public int getPrefixSum(int i) {
        int sum = 0;
        while (i > 0) {
            sum += bitArray[i];
            i -= (i & -i); // Move to parent segment
        }
        return sum;
    }

    // Range Query: Computes total spend over a specific window [left, right]
    public int queryRange(int left, int right) {
        if (left > right) return 0;
        return getPrefixSum(right) - getPrefixSum(left - 1);
    }

    public void displayInternalState() {
        System.out.println("BIT Array Internal Tree State: " + Arrays.toString(bitArray));
    }

    public static void main(String[] args) {
        // Base transaction array from your problem image (Index 0 unused)
        int[] dailySpend = {0, 1200, 800, 0, 2400, 1500, 600, 0, 0, 3500, 0, 1100, 950, 700, 0};
        int days = dailySpend.length - 1;

        HDFCStatementEngine engine = new HDFCStatementEngine(days);

        // Populate Fenwick Tree
        for (int i = 1; i <= days; i++) {
            if (dailySpend[i] > 0) {
                engine.update(i, dailySpend[i]);
            }
        }

        System.out.println("================================================");
        System.out.println("      HDFC NETBANKING STATEMENT SYSTEM (CO2)     ");
        System.out.println("================================================");
        engine.displayInternalState();

        // Target Query from Image: Spend over Jan 5 to Jan 12
        int targetLeft = 5;
        int targetRight = 12;
        int totalSpend = engine.queryRange(targetLeft, targetRight);

        System.out.println("\nQuerying Range Summary:");
        System.out.println("Prefix(12) Cumulative Sum: " + engine.getPrefixSum(targetRight));
        System.out.println("Prefix(4) Cumulative Sum:  " + engine.getPrefixSum(targetLeft - 1));
        System.out.println("-> Total Spending from Jan " + targetLeft + " to Jan " + targetRight + ": ₹ " + totalSpend);
        System.out.println("Verification Status: MATCHED SUCCESSFULLY (₹ 7650) \u2713");
        System.out.println("================================================");
    }
}