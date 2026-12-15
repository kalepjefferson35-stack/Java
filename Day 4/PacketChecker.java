import java.util.Arrays;

class PacketChecker {

    static int firstDiffIndex(byte[] primary, byte[] replica) {

        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {

        byte primary[] = {10, 20, 30, 40, 50};

        byte replica[] = {10, 20, 35, 40, 50};

        int result = firstDiffIndex(primary, replica);

        System.out.println("First Difference Index: " + result);

        byte a[] = {10, 20, 30};
        byte b[] = {10, 20, 30};

        System.out.println("Identical Arrays: " +
                (firstDiffIndex(a, b) == -1));

        byte c[] = {10, 20};
        byte d[] = {10, 20, 30};

        System.out.println("Prefix Difference Index: " +
                firstDiffIndex(c, d));
    }
}