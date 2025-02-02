package ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelInitializationException;
import ca.uqam.info.solanum.students.halma.model.ModelImpl;

/**
 * Implementation of the {@link ModelFactory} to build the star-shaped board.
 * This class is responsible for handling invalid input values.
 */
public class StarModelFactory implements ModelFactory {

    /**
     * Default constructor
     */
    public StarModelFactory() {};

    @Override
    public Model createModel(int baseSize, String[] players) {
        if(baseSize <= 0){
            throw new ModelInitializationException("the size should be greater than 0");
        }
        if (players.length != 3 && players.length != 6) {
            throw new ModelInitializationException("the number of player should be 3 or 6.");
        }
        return new ModelImpl(baseSize, players);
    }
}
