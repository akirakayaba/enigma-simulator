public class EnigmaRotor {
    //this is supposed to be a string not an array of strings(aka chars)
    public String _PERMUTATIONS;
    public int _offset;

    public EnigmaRotor(String permutation) {

        this._PERMUTATIONS = permutation;
        this._offset = 0; 
    }

    public int get_offset(){
        return _offset;
    }

    public String get_permutation(){
        return _PERMUTATIONS;
    }

    //I changed this method to return a boolean instead of a void for milestone 6 
    //so that ik when the  medium and slow rotor has to be advanced
    public Boolean advance(){
         _offset = (_offset + 1) % 26;
         return _offset == 0; // Return true if we wrapped around
    }

    
    /**
     * Compute the index of the letter after shifting it by the offset, wrapping around if necessary.
     * Look up the character at that index in the permutation string.
     * Return the index of the new character after subtracting the offset, wrapping if necessary.
     */
    public int apply_permutation(int index, String permutation, int offset) {
        int shiftedIndex = (index + offset) % 26;
        char permutedChar = permutation.charAt(shiftedIndex);
        int newIndex = (permutedChar - 'A' - offset + 26) % 26;
        return newIndex;
    }


// This method inverts the permutation string to get the inverse path.
    // It creates a new string with each char swapped according to the permutation.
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

            
}

