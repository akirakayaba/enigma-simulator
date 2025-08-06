CHANGE by AKI

1. Milestone #1: Keyboard Activation
    - Created `keyStates` HashMap in `EnigmaModel` to store key press states.
    - Implemented `keyPressed(String key)` to mark the key as down (`true`) in `keyStates`.
    - Implemented `keyReleased(String key)` to mark the key as up (`false`) in `keyStates`.
    - Implemented `isKeyDown(String letter)` to return the current state of a key from `keyStates`.
    - Confirmed that pressing and releasing keys updates their visual state via the view.

2. Milestone #2: Connect Keys to Lamps
    - Added `lampStates` HashMap in `EnigmaModel` to store lamp states.
    - Updated `keyPressed(String key)` to also light the corresponding lamp (`lampStates.put(key, true)`).
    - Updated `keyReleased(String key)` to turn off the corresponding lamp (`lampStates.put(key, false)`).
    - Implemented `isLampOn(String letter)` to return the lamp state from `lampStates`.

3. Milestone #3: Rotor Object Design
    - Created a new class `EnigmaRotor` to encapsulate rotor behavior and state.
    - Each `EnigmaRotor` stores a permutation string and an offset (initially 0).
    - Implemented:
        - `get_offset()` - returns the current rotor offset.
        - `get_permutation()` - returns the rotor's wiring string.
        - `advance()` - increments the rotor offset (wraps at 26).
    - Updated `EnigmaModel`:
        - Declared and initialized `rotors` array of 3 `EnigmaRotor` instances using `EnigmaConstants.ROTOR_PERMUTATIONS`.
        - Updated `getRotorLetter(int index)` to use the rotor’s offset to determine visible letter.
        - Updated `rotorClicked(int index)` to call `advance()` on the specified rotor and refresh the view.

4. Milestone #4: One-Stage Encryption with Fast Rotor
    - Added method `apply_permutation(int index, String permutation, int offset)` in `EnigmaRotor`.
        - Shifts input index by offset, looks up permuted character, and calculates new index after subtracting the offset.
        - Handles wrap-around using modulo 26.
    - Updated `keyPressed()` and `keyReleased()` in `EnigmaModel`:
        - Instead of lighting the same key, the signal passes through the **fast rotor** (rotor 2).
        - The resulting character (after permutation) is used to light the corresponding lamp.
        - Confirmed lamp lighting corresponds to encrypted character based on current rotor setting.

NOTE TO RAE:
- Milestones 1–4 are now completed.
- Next step (Milestone #5) will involve passing the signal through all three rotors and possibly implementing backward traversal.
- The rotor stepping logic (propagation/carry to next rotor) is not yet implemented and will be required in Milestone #6.


