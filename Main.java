public class Main {
    public static void main(String[] args) {
        // 1. Create pairs using constructor and factory method
        Pair<String, Integer> pair1 = new Pair<>("Age", 25);
        Pair<Integer, String> pair2 = Pair.create(404, "Not Found");

        // 2. Print both pairs
        System.out.println("Pair 1: " + pair1);
        System.out.println("Pair 2: " + pair2);

        // Verification of bonus features (Optional demonstration)
        System.out.println("Keys are: " + pair1.getKey() + " and " + pair2.getKey());

        // Test validation
        try {
            Pair<String, String> invalid = new Pair<>(null, "Should Fail");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation check: " + e.getMessage());
        }
    }
}
