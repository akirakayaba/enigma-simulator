    /**
     * Program Name: EnigmaRotor.java
     * Purpose: This class defines the EnigmaRotor class, which represents a rotor in the Enigma machine.
     * It includes methods for applying permutations, advancing the rotor, and inverting the permutation.
     * PROJECT CODER(S): Raghav Dhawan(1191209)-(04) Rahul Krishna Anilkumar
     * Vihar()-(03)
     * Date: August 8, 2025
     */

public class EnigmaRotor {
    //this is supposed to be a string not an array of strings(aka chars)
    public String _PERMUTATIONS;
    public String _RtoL_PERMUTATION;
    public String _LtoR_PERMUTATION;
    public int _offset;

    //constructor
    public EnigmaRotor(String permutation) {
        this._PERMUTATIONS = permutation;
        this._RtoL_PERMUTATION = permutation;
        // compute inverse once (Milestone 5: invert_key)
        try {
            this._LtoR_PERMUTATION = EnigmaModel.invert_key(permutation);
        } catch (Throwable t) {
            // fallback if EnigmaModel not yet compiled; local inverse
            char[] inv = new char[26];
            for (int i = 0; i < 26; i++) {
                char cipher = permutation.charAt(i);
                int cidx = cipher - 'A';
                inv[cidx] = (char) ('A' + i);
            }
            this._LtoR_PERMUTATION = new String(inv);
        }
        this._offset = 0;
    }
        public int get_offset() {
        return _offset;
    }

    // Getter for permutation (rotor wiring)
    public String getPermutation() {
        return _PERMUTATIONS;
    }

    // Advance the rotor by 1 (wrap back to 0 at 26)
   public boolean advance() {
    _offset = (_offset + 1) % 26;
    return _offset == 0; // Return true if we wrapped around
}

     public int applyPermutation(int index, String permutation, int offset) {
        int shiftedIndex = (index + offset) % 26;
        char permutedChar = permutation.charAt(shiftedIndex);
        int newIndex = (permutedChar - 'A' - offset + 26) % 26;
        return newIndex;
    }
public static String invertPermutation(String permutation) {
    char[] inverse = new char[26];

    for (int i = 0; i < 26; i++) {
        char _intial = (char) ('A' + i);
        char _target = permutation.charAt(i);
        inverse[_target - 'A'] = _intial;
    }

    return new String(inverse);
}

// This method applies the inverse permutation to the input index.
// It shifts the index by the rotor's offset, applies the inverse permutation, and returns the result.
public int applyInversePermutation(int index) {
   //using the method above
    String inversePerm = invertPermutation(_PERMUTATIONS);

    int shiftedIndex = (index + _offset) % 26;
    char resultChar = inversePerm.charAt(shiftedIndex);
    int resultIndex = resultChar - 'A';
    return (resultIndex - _offset + 26) % 26;
}

            


    // Convenience helpers that use the stored permutations with the current offset
    public int right_to_left(int index) {
        return applyPermutation(index, _RtoL_PERMUTATION, _offset);
    }

    public int left_to_right(int index) {
        return applyPermutation(index, _LtoR_PERMUTATION, _offset);
    }
}

