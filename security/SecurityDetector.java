
package security;

public class SecurityDetector {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println(" AWS SECURITY DETECTOR");
        System.out.println("================================");

        System.out.println("System Status: Running");
        System.out.println("Monitoring: S3 Bucket Security");
        System.out.println("Detection Engine: Active");

        // Test 1: Private S3 bucket
        System.out.println("\n[TEST 1]");
        SecurityRules.checkS3Access(false, false);

        // Test 2: Public website bucket (approved)
        System.out.println("\n[TEST 2]");
        SecurityRules.checkS3Access(true, true);

        // Test 3: Unexpected public access
        System.out.println("\n[TEST 3]");
        SecurityRules.checkS3Access(true, false);

        System.out.println("\n================================");
        System.out.println(" SECURITY SCAN COMPLETED");
        System.out.println("================================");
    }
}
