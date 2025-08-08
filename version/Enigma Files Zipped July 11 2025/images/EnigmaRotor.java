public class EnigmaRotor {
    private String permutation; // 26-letter rotor wiring
    private int offset;         // current rotation (0 = A, 1 = B, ...)

    // Constructor: receives a wiring and sets offset to 0
    public EnigmaRotor(String permutation) {
        this.permutation = permutation;
        this.offset = 0;
    }

    // Getter for offset (how far the rotor has turned)
    public int getOffset() {
        return offset;
    }

    // Getter for permutation (rotor wiring)
    public String getPermutation() {
        return permutation;
    }

    // Advance the rotor by 1 (wrap back to 0 at 26)
   public boolean advance() {
    offset = (offset + 1) % 26;
    return offset == 0; // Return true if we wrapped around
}

    
public int applyPermutation(int inputIndex) {
    // Add the offset to simulate rotor rotation
    int shiftedIndex = (inputIndex + offset) % 26;

    // Get the encrypted character from the permutation string
    char encryptedChar = permutation.charAt(shiftedIndex);

    // Convert encrypted char back to index
    int encryptedIndex = encryptedChar - 'A';

    // Subtract the offset to reverse the shift (wrap using +26 % 26)
    int result = (encryptedIndex - offset + 26) % 26;

    return result;
}
public static String invertPermutation(String permutation) {
    char[] inverse = new char[26];

    for (int i = 0; i < 26; i++) {
        char from = (char) ('A' + i);
        char to = permutation.charAt(i);
        inverse[to - 'A'] = from;
    }

    return new String(inverse);
}
public int applyInversePermutation(int inputIndex) {
    // Use inverted permutation
    String inversePerm = invertPermutation(permutation);

    int shiftedIndex = (inputIndex + offset) % 26;
    char resultChar = inversePerm.charAt(shiftedIndex);
    int resultIndex = resultChar - 'A';
    return (resultIndex - offset + 26) % 26;
}

}
