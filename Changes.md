# MileStone #5 - EnigmaRotor.java Optimization

## Issue

The `applyInversePermutation` method in `EnigmaRotor.java` was creating the inverse permutation every time it was called. According to the project spec, **we should store both permutations in the constructor**.

---

## `applyInversePermutation` Method

**Before:**
```java
public int applyInversePermutation(int index) {
    String inversePerm = invertPermutation(_PERMUTATIONS); // Recalculating every time!
    //blah blah womb womb
}
```

**After:**
```java
public int applyInversePermutation(int index) {
    return applyPermutation(index, _LtoR_PERMUTATION, _offset);
}
```

**Improvement:** Now using a precomputed inverse permutation, improving performance and meeting spec requirements.

---

## Keypresses Function Optimization

The keypresses function felt redundant and has been simplified.  
Now I understand what **Urshith** was trying to do!

**Before:**
```java
index = rotors[2].applyPermutation(index, rotors[2].getPermutation(), rotors[2].get_offset());

// Reverse path - using applyInversePermutation (which is inefficient)
index = rotors[0].applyInversePermutation(index);
```

**After:**
```java
// Forward path (right to left)
index = rotors[2].right_to_left(index);
index = rotors[1].right_to_left(index);
index = rotors[0].right_to_left(index);

// Reflector
char reflectedChar = REFLECTOR_PERMUTATION.charAt(index);
index = reflectedChar - 'A';

// Reverse path (left to right)
index = rotors[0].left_to_right(index);
index = rotors[1].left_to_right(index);
index = rotors[2].left_to_right(index);
```

**Improvement:** Much clearer, more efficient, and easier to trace the signal path through the rotors.

---

## TODO

> **Note to Rae:** Don't forget to do the **tester function!** 


# damn bro i learned how to write .md files OwO

