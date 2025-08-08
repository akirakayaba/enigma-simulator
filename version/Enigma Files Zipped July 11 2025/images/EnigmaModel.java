 /**
 * Program Name: EnigmaModel.java
 * Purpose: This class defines the starter version of the EnigmaModel class,
 * but it doesn't completely implement any of the methods. That will be your job.
 * NOTE: this class holds the main method for the application.
 * BASE CODE Coders: Eric Roberts and Jed Rembold, Willamette University, OR
 * 
 * PROJECT CODER(S): Raghav Dhawan, Section 4
 * Date:
 */

import java.util.ArrayList;
import java.util.HashMap;
public class EnigmaModel 
{
	/* Private instance variables */
    private HashMap<String, Boolean> keyStates;
    private HashMap<String, Boolean> lampStates;
private EnigmaRotor[] rotors;

  private ArrayList<EnigmaView> views;

    public EnigmaModel() 
    {

rotors = new EnigmaRotor[3];
String[] permutations = EnigmaConstants.ROTOR_PERMUTATIONS;

for (int i = 0; i < 3; i++) {
    rotors[i] = new EnigmaRotor(permutations[i]);
}


        views = new ArrayList<EnigmaView>();
        keyStates = new HashMap<>();
        lampStates = new HashMap<>();
    // Initialize keys A–Z to false (not pressed)
    for (char ch = 'A'; ch <= 'Z'; ch++) {
        keyStates.put(String.valueOf(ch), false);
    }


       for (char ch = 'A'; ch <= 'Z'; ch++) {
        lampStates.put(String.valueOf(ch), false);
    }

    }

/**
 * Adds a view to this model.
 *
 * @param view The view being added
 */

    public void addView(EnigmaView view)
    {
        views.add(view);
    }

/**
 * Sends an update request to all the views.
 */

    public void update() 
    {
        for (EnigmaView view : views)
        {
            view.update();
        }
    }

/**
 * Returns true if the specified letter key is pressed.
 *
 * @param letter The letter key being tested as a one-character string.
 */

    public boolean isKeyDown(String letter)
    {
       return keyStates.getOrDefault(letter, false);
    }

/**
 * Returns true if the specified lamp is lit.
 *
 * @param letter The lamp being tested as a one-character string.
 */

    public boolean isLampOn(String letter) 
    {
        return lampStates.getOrDefault(letter, false);
    }

/**
 * Returns the letter visible through the rotor at the specified inded.
 *
 * @param index The index of the rotor (0-2)
 * @return The letter visible in the indicated rotor
 */

   
      public String getRotorLetter(int index) {
    int offset = rotors[index].getOffset();
    char letter = (char) ('A' + offset);
    return String.valueOf(letter);
}

    
public void keyPressed(String key) {
    keyStates.put(key, true);

    // Step rotors
    boolean carry = rotors[2].advance();
    if (carry) {
        carry = rotors[1].advance();
        if (carry) {
            rotors[0].advance();
        }
    }

    // Encryption path
    int index = key.charAt(0) - 'A';
    index = rotors[2].applyPermutation(index);
    index = rotors[1].applyPermutation(index);
    index = rotors[0].applyPermutation(index);

    char reflectedChar = EnigmaConstants.REFLECTOR_PERMUTATION.charAt(index);
    index = reflectedChar - 'A';

    index = rotors[0].applyInversePermutation(index);
    index = rotors[1].applyInversePermutation(index);
    index = rotors[2].applyInversePermutation(index);

    char encryptedChar = (char) ('A' + index);
    lampStates.put(String.valueOf(encryptedChar), true);
System.out.println("\n\n\n\n\nInput: " + key + " → Encrypted: " + encryptedChar);

    update();
}


/**
 * Called automatically by the view when the specified key is released.
 *
 * @param key The key the user released as a one-character string
 */

  public void keyReleased(String key) {
    keyStates.put(key, false);

    // Turn off all lamps
    for (char ch = 'A'; ch <= 'Z'; ch++) {
        lampStates.put(String.valueOf(ch), false);
    }

    update();
}


/**
 * Called automatically by the view when the rotor at the specified
 * index (0-2) is clicked.
 *
 * @param index The index of the rotor that was clicked
 */

  public void rotorClicked(int index) {
    rotors[index].advance();
    update(); // redraws the UI
}


/* Main program */

    public static void main(String[] args)
    {
        EnigmaModel model = new EnigmaModel();
        EnigmaView view = new EnigmaView(model);
        model.addView(view);
    }
  
}//end class EnigmaModel
