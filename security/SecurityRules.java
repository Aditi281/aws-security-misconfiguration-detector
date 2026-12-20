

package security;

public class SecurityRules {

    public static void checkS3Access(
            boolean publicAccess,
            boolean publicAccessApproved) {

        System.out.println("\n--- S3 Security Check ---");

        if (!publicAccess) {

            System.out.println("Status: SAFE");
            System.out.println("S3 bucket is private.");

        } else if (publicAccess && publicAccessApproved) {

            System.out.println("Status: ACCEPTED");
            System.out.println("Public access is intentional.");

        } else {

            System.out.println("ALERT: Unexpected public access!");
            System.out.println("Risk Level: HIGH");

        }
    }
}
