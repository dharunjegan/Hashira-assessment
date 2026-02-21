import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.math.BigInteger;
import java.util.*;

public class testcase2{
    
    public static void main(String[] args) {
        try {
            // Read the entire JSON file as a string
            String content = new String(Files.readAllBytes(Paths.get("data.json")));
            
            // Extract n and k
            int n = extractInt(content, "\"n\":");
            int k = extractInt(content, "\"k\":");
            
            System.out.println("=== Secret Sharing Decoder ===");
            System.out.println("n = " + n + ", k = " + k);
            System.out.println("Using first " + k + " points for interpolation\n");
            
            // Store decoded points
            List<Point> points = new ArrayList<>();
            
            System.out.println("Decoding points:");
            System.out.println("----------------");
            
            for (int i = 1; i <= k; i++) {
                String pointJson = extractPoint(content, i);
                
                int base = extractInt(pointJson, "\"base\":");
                String value = extractString(pointJson, "\"value\":");
                
                // Decode the value
                BigInteger decodedValue = decodeFromBase(value, base);
                points.add(new Point(BigInteger.valueOf(i), decodedValue));
                
                System.out.println("Point " + i + ":");
                System.out.println("  Base: " + base);
                System.out.println("  Value: " + value);
                System.out.println("  Decoded: " + decodedValue);
                System.out.println();
            }
            
            // Find constant term using Lagrange interpolation
            BigInteger secret = lagrangeInterpolation(points, BigInteger.ZERO);
            
            System.out.println("========================");
            System.out.println("SECRET (constant term): " + secret);
            System.out.println("========================");
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // Helper method to extract integer values from JSON
    private static int extractInt(String json, String key) {
        int start = json.indexOf(key) + key.length();
        while (start < json.length() && (json.charAt(start) == ' ' || json.charAt(start) == '"' || json.charAt(start) == ':')) {
            start++;
        }
        int end = start;
        while (end < json.length() && Character.isDigit(json.charAt(end))) {
            end++;
        }
        return Integer.parseInt(json.substring(start, end));
    }
    
    // Helper method to extract string values from JSON
    private static String extractString(String json, String key) {
        int start = json.indexOf(key) + key.length();
        while (start < json.length() && (json.charAt(start) == ' ' || json.charAt(start) == '"' || json.charAt(start) == ':')) {
            start++;
        }
        int end = start;
        while (end < json.length() && json.charAt(end) != '"' && json.charAt(end) != ',' && json.charAt(end) != '}') {
            end++;
        }
        return json.substring(start, end);
    }
    
    // Helper method to extract a point object from JSON
    private static String extractPoint(String json, int index) {
        String key = "\"" + index + "\":";
        int start = json.indexOf(key) + key.length();
        while (start < json.length() && (json.charAt(start) == ' ' || json.charAt(start) == '{')) {
            start++;
        }
        
        int braceCount = 1;
        int end = start + 1;
        while (braceCount > 0 && end < json.length()) {
            if (json.charAt(end) == '{') braceCount++;
            if (json.charAt(end) == '}') braceCount--;
            end++;
        }
        return json.substring(start, end - 1);
    }
    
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
    
    private static BigInteger lagrangeInterpolation(List<Point> points, BigInteger x) {
        BigInteger result = BigInteger.ZERO;
        
        for (int i = 0; i < points.size(); i++) {
            BigInteger term = points.get(i).y;
            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;
            
            for (int j = 0; j < points.size(); j++) {
                if (i != j) {
                    numerator = numerator.multiply(x.subtract(points.get(j).x));
                    denominator = denominator.multiply(points.get(i).x.subtract(points.get(j).x));
                }
            }
            
            result = result.add(term.multiply(numerator).divide(denominator));
        }
        
        return result;
    }
    
    static class Point {
        BigInteger x;
        BigInteger y;
        
        Point(BigInteger x, BigInteger y) {
            this.x = x;
            this.y = y;
        }
    }
}