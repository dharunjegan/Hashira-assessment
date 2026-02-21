import java.math.BigInteger;

public class testcase1{
    
    public static void main(String[] args) {
        System.out.println("=== Testing Point 2 with Binary '111' ===\n");
        
        // Simulate point 2 from your JSON
        int base = 2;
        String value = "111";
        
        System.out.println("Base: " + base);
        System.out.println("Value: \"" + value + "\"");
        
        // Decode the value
        BigInteger decoded = decodeFromBase(value, base);
        
        System.out.println("Decoded: " + decoded);
        System.out.println("Expected: 7");
        System.out.println("\nResult: " + (decoded.equals(BigInteger.valueOf(7)) ? "✅ CORRECT" : "❌ INCORRECT"));
        
        // Also test with the actual data from your JSON if you want to manually verify
        System.out.println("\n=== Testing ALL points (manual verification) ===");
        System.out.println("Point 1: base=6, value=\"13444211440455345511\"");
        System.out.println("Point 2: base=2, value=\"111\"");
        System.out.println("Point 3: base=15, value=\"6aeeb69631c227c\"");
        System.out.println("Point 4: base=16, value=\"e1b5e05623d881f\"");
        System.out.println("Point 5: base=8, value=\"316034514573652620673\"");
        System.out.println("Point 6: base=3, value=\"2122212201122002221120200210011020220200\"");
        System.out.println("Point 7: base=3, value=\"20120221122211000100210021102001201112121\"");
        System.out.println("Point 8: base=6, value=\"20220554335330240002224253\"");
        System.out.println("Point 9: base=12, value=\"45153788322a1255483\"");
        System.out.println("Point 10: base=7, value=\"1101613130313526312514143\"");
    }
    
    // Your decodeFromBase function
    private static BigInteger decodeFromBase(String value, int base) {
        value = value.toLowerCase();
        BigInteger result = BigInteger.ZERO;
        BigInteger baseBig = BigInteger.valueOf(base);
        
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            int digit;
            
            if (c >= '0' && c <= '9') {
                digit = c - '0';
            } else {
                digit = c - 'a' + 10;
            }
            
            result = result.multiply(baseBig).add(BigInteger.valueOf(digit));
        }
        
        return result;
    }
}