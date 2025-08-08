    /**
     * Program Name: EnigmaModel.java
     * Purpose: This class defines the starter version of the EnigmaModel class,
     * but it doesn't completely implement any of the methods. That will be your job.
     * NOTE: this class holds the main method for the application.
     * BASE CODE Coders: Eric Roberts and Jed Rembold, Willamette University, OR
     * 
     * PROJECT CODER(S): Raghav Dhawan(1191209)-(04) Rahul Krishna Anilkumar Vihar()-(03)
     * Date: August 8, 2025
     */

    import java.util.ArrayList;
    //importing hashmap to store key and lamp states
    import java.util.HashMap;

    public class EnigmaModel 
    {
        //Private instance variables
    private ArrayList<EnigmaView> views;
    //These hold the state of the keys and lamps
    private HashMap<String, Boolean> keyStates;
    private HashMap<String, Boolean> lampStates;
    //Array to hold the rotors
    // Each rotor is an instance of the EnigmaRotor class
    private EnigmaRotor[] rotors;

    // Constructor for the EnigmaModel class
        public EnigmaModel() 
        {
            //Initializing the array of rotors
            rotors = new EnigmaRotor[EnigmaConstants.N_ROTORS];

            for(int i = 0; i < EnigmaConstants.N_ROTORS; i++){ 
                rotors[i] = new EnigmaRotor(EnigmaConstants.ROTOR_PERMUTATIONS[i]);
             }
            // Initialize the views and states
            views = new ArrayList<EnigmaView>();
            //String holds the key and the boolean holds the state of the key
            keyStates = new HashMap<String, Boolean>();
            lampStates = new HashMap<String, Boolean>();
        }// end constructor 

    /**Pregiven
     * Adds a view to this model.
     *
     * @param view The view being added
     */

        public void addView(EnigmaView view)
        {
            views.add(view);
        }

    /**Pregiven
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
           Boolean state = keyStates.get(letter);
           //checks if the state is not null and returns true if it is pressed
            return state != null && state;
        }

    /**
     * Returns true if the specified lamp is lit.
     *
     * @param letter The lamp being tested as a one-character string.
     */

        public boolean isLampOn(String letter) 
        {
            Boolean state = lampStates.get(letter);
            return state != null && state; 
        }


        
    /**
     * Returns the letter visible through the rotor at the specified inded.
     *
     * @param index The index of the rotor (0-2)
     * @return The letter visible in the indicated rotor
     */

        public String getRotorLetter(int index)
        {
            int offset = rotors[index].get_offset();
            return String.valueOf((char) ('A' + offset));
            
        }

    /**
     * Called automatically by the view when the specified key is pressed.
     *
     * @param key The key the user pressed as a one-character string
     */

   public void keyPressed(String key) {
    //Making the key pressed true turning it red.
    keyStates.put(key, true);

//Using the advance method to move the rotors the rightmost always moves
    boolean progress = rotors[2].advance();  
//moving middle rotor
    if (progress) {
        progress = rotors[1].advance();
       //moving slowest rotor
        if (progress) {
            rotors[0].advance();
        }
    }

    int index = key.charAt(0) - 'A';

    index = rotors[2].apply_permutation(index, rotors[2].get_permutation(), rotors[2].get_offset());
    index = rotors[1].apply_permutation(index, rotors[1].get_permutation(), rotors[1].get_offset());
    index = rotors[0].apply_permutation(index, rotors[0].get_permutation(), rotors[0].get_offset());

    char reflectedChar = EnigmaConstants.REFLECTOR_PERMUTATION.charAt(index);
    index = reflectedChar - 'A';

    index = rotors[0].applyInversePermutation(index);
    index = rotors[1].applyInversePermutation(index);
    index = rotors[2].applyInversePermutation(index);

    char encryptedChar = (char) ('A' + index);

    lampStates.put(String.valueOf(encryptedChar), true);

System.out.printf("The input is : %s -> Encrypted to : %s\n", key, encryptedChar);

    update(); 
}


    /**
     * Called automatically by the view when the specified key is released.
     *
     * @param key The key the user released as a one-character string
     */
 public void keyReleased(String key)
{
    //putting the key released to false turning it back to norml
    keyStates.put(key, false);

    // Turning off all lamps 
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

        public void rotorClicked(int index) 
        {
             rotors[index].advance();// increse the rotor setting
             this.update(); // Notify views of the rotor change
        }

    /* Main program */

        public static void main(String[] args)
        {
            EnigmaModel model = new EnigmaModel();
            EnigmaView view = new EnigmaView(model);
            model.addView(view);
        }
    
    }//end class EnigmaModel
