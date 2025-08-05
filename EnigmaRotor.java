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
}
