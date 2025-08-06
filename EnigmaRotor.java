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

    public void advance(){
         _offset = (_offset + 1) % 26;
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

}

