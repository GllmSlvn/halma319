package ca.uqam.info.solanum.students.halma.ai;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.view.MoveSelector;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Classe de sélection de coups pour l'IA MadMax.
 */
public class MadMaxMoveSelector implements MoveSelector {
  private Random randomNumberGenerator;
  private static final int SEED = 42;

  public MadMaxMoveSelector() {
    initializeRandomNumberGenerator(SEED);
  }

  /**
   * Provides a random number between 0 and the provided value (exclusive).
   *
   * @param upperBoundExcluded as the maximum value that is guaranteed not to be reached.
   */
  public int pickRandomAction(int upperBoundExcluded) {
    return Math.abs(randomNumberGenerator.nextInt()) % upperBoundExcluded;
  }

  /**
   * Initialize seeded random number generator. Each game test-run of two competing MadMax players
   * should use a different seed.
   */
  public void initializeRandomNumberGenerator(int seed) {
    // For seed 42, will always generate:
    // -1170105035 234785527 -1360544799 205897768 ...
    randomNumberGenerator = new Random(seed);
  }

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
