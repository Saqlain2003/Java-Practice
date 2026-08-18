public class Q3 {
    public static void main(String[] args) {
        int n=5;

        for(int i=0; i<n; i++) {

            // spaces
            for(int j=0; j<n-i-1; j++) {
                System.out.print("  ");
            }
            
            // stars
            for(int k=0; k<=i; k++) {
                System.out.print(" *");
            }
            System.out.println();
        }
    }
}
