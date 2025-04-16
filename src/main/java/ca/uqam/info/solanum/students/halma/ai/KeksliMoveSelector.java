package ca.uqam.info.solanum.students.halma.ai;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.view.MoveSelector;
import java.util.Collections;
import java.util.List;

/**
 * Classe de sélection de coups pour l'IA Keksli.
 */
public class KeksliMoveSelector implements MoveSelector {

  @Override
  public Move selectMove(List<Move> allPossibleMoves) {
    Collections.sort(allPossibleMoves);
    return allPossibleMoves.isEmpty() ? null : allPossibleMoves.get(0);
  }
}
