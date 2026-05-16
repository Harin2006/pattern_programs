public class pattern11 {
    public static void main(String[] args) {
        int n = 5; // number of rows

        for (int i = 1; i <= n; i++) {
            
            int val;
            
            // Decide starting value
            if (i % 2 == 0) {
                val = 0;
            } else {
                val = 1;
            }

            // Print pattern
            for (int j = 1; j <= i; j++) {
                System.out.print(val);
                
                // Toggle value
                val = 1 - val;
            }
            
            System.out.println();
        }
    }
}