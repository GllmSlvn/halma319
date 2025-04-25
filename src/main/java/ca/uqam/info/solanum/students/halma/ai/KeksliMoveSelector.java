package ca.uqam.info.solanum.students.halma.ai;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.view.MoveSelector;
import java.util.Collections;
import java.util.List;

/**
 * Move selection class for the Keksli AI.
 */
public class KeksliMoveSelector implements MoveSelector {
  /**
   * Default constructor for KeksliMoveSelector.
   */
  public KeksliMoveSelector() {
  }

  /**
   * Selects the best possible move from the provided list.
   *
   * @param allPossibleMoves the list of all possible moves
   * @return the best selected move, or {@code null} if no move is available
   */
  @Override
  public Move selectMove(List<Move> allPossibleMoves) {
    Collections.sort(allPossibleMoves);
    return allPossibleMoves.isEmpty() ? null : allPossibleMoves.get(0);
  }
}
