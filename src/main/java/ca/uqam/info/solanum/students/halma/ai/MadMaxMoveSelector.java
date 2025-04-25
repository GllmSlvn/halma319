package ca.uqam.info.solanum.students.halma.ai;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.view.MoveSelector;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Move selection class for the MadMax AI.
 */
public class MadMaxMoveSelector implements MoveSelector {
  private Random randomNumberGenerator;
  private static final int SEED = 42;

  /**
   * MadMaxMoveSelector default constructor.
   * Initializes the random number generator with a default seed.
   */
  public MadMaxMoveSelector() {
    initializeRandomNumberGenerator(SEED);
  }

  /**
   * Provides a random number between 0 and the provided value (exclusive).
   *
   * @param upperBoundExcluded as the maximum value that is guaranteed not to be reached.
   * @return a random integer between 0 (inclusive) and upperBoundExcluded (exclusive)
   */
  public int pickRandomAction(int upperBoundExcluded) {
    return Math.abs(randomNumberGenerator.nextInt()) % upperBoundExcluded;
  }

  /**
   * Initialize seeded random number generator. Each game test-run of two competing MadMax players
   * should use a different seed.
   *
   * @param seed la graine pour initialiser le générateur de nombres aléatoires
   */
  public void initializeRandomNumberGenerator(int seed) {
    randomNumberGenerator = new Random(seed);
  }

  /**
   * Selects a random move from the list of possible moves.
   *
   * @param allPossibleMoves the list of all possible moves
   * @return the randomly selected move, or {@code null} if no move is available
   */
  @Override
  public Move selectMove(List<Move> allPossibleMoves) {
    Collections.sort(allPossibleMoves);
    if (allPossibleMoves.isEmpty()) {
      return null;
    }
    int randomIndex = pickRandomAction(allPossibleMoves.size());
    return allPossibleMoves.get(randomIndex);
  }
}
