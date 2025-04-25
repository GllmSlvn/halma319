package ca.uqam.info.solanum.students.halma.ai;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.students.halma.model.BoardImpl;
import org.junit.Test;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import static org.junit.Assert.*;

public class KeksliMoveSelectorTest {

  @Test
  public void selectMove_returnsNullIfListIsEmpty() {
    KeksliMoveSelector selector = new KeksliMoveSelector();
    List<Move> moves = Collections.emptyList();
    assertNull(selector.selectMove(moves));
  }

  @Test
  public void selectMove_returnsOnlyMoveIfListHasOne() {
    KeksliMoveSelector selector = new KeksliMoveSelector();
    Move move = new Move(new Field(0, 0), new Field(1, 1), false);
    List<Move> moves = Collections.singletonList(move);
    assertEquals(move, selector.selectMove(moves));
  }

  @Test
  public void selectMove_sortsMovesAndReturnsFirst() {
    KeksliMoveSelector selector = new KeksliMoveSelector();
    Move move1 = new Move(new Field(2, 2), new Field(3, 3), false);
    Move move2 = new Move(new Field(0, 0), new Field(1, 1), false);
    Move move3 = new Move(new Field(1, 1), new Field(2, 2), false);

    List<Move> moves = new ArrayList<>(Arrays.asList(move1, move3, move2));
    // On copie pour comparer après tri
    List<Move> expected = new ArrayList<>(moves);
    Collections.sort(expected);

    Move selected = selector.selectMove(moves);

    assertEquals(expected.get(0), selected);
  }

  // Méthode utilitaire pour calculer la distance entre deux champs.
  private double calculateDistance(Field a, Field b) {
    return Math.sqrt(Math.pow(a.x() - b.x(), 2) + Math.pow(a.y() - b.y(), 2));
  }
}
