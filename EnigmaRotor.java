/**
 * Program Name: EnigmaRotor.java
 * Purpose: This class defines the EnigmaRotor class, which represents a rotor
 * in the Enigma machine.
 * It includes methods for applying permutations, advancing the rotor, and
 * inverting the permutation.
 * PROJECT CODER(S): Raghav Dhawan(1191209)-(04) Rahul Krishna Anilkumar Vihar([STUDENT_NUMBER])-(03)
 * Date: August 8, 2025
 */

public class EnigmaRotor {
    private String _PERMUTATIONS;
    private String _RtoL_PERMUTATION;
    private String _LtoR_PERMUTATION;
    private int _offset;

    // Constructor - compute inverse once as per Milestone 5 spec
    public EnigmaRotor(String permutation) {
        this._PERMUTATIONS = permutation;
        this._RtoL_PERMUTATION = permutation;
        // Compute inverse permutation once in constructor (Milestone 5)
        this._LtoR_PERMUTATION = EnigmaModel.invert_key(permutation);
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
    // Returns true if rotor completed full revolution (for carry propagation)
    public boolean advance() {
        _offset = (_offset + 1) % 26;
        return _offset == 0; // Return true if we wrapped around
    }

    // Core permutation method as specified in Milestone 4
    public int applyPermutation(int index, String permutation, int offset) {
        int shiftedIndex = (index + offset) % 26;
        char permutedChar = permutation.charAt(shiftedIndex);
        int newIndex = (permutedChar - 'A' - offset + 26) % 26;
        return newIndex;
    }

    // Optimized inverse permutation - uses pre-computed inverse
    public int applyInversePermutation(int index) {
        return applyPermutation(index, _LtoR_PERMUTATION, _offset);
    }

    // Convenience methods that use stored permutations with current offset
    public int right_to_left(int index) {
        return applyPermutation(index, _RtoL_PERMUTATION, _offset);
    }

    public int left_to_right(int index) {
        return applyPermutation(index, _LtoR_PERMUTATION, _offset);
    }
}

