package ca.uqam.info.solanum.students.halma.ai;

import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class MadMaxMoveSelectorTest {

  private MadMaxMoveSelector selector;
  private List<Move> moves;

  @Before
  public void setUp() {
    selector = new MadMaxMoveSelector();
    moves = new ArrayList<>();
    moves.add(new Move(new Field(0, 0), new Field(1, 1), false));
    moves.add(new Move(new Field(2, 2), new Field(3, 3), false));
    moves.add(new Move(new Field(4, 4), new Field(5, 5), true));
  }

  @Test
  public void selectMove_emptyList_returnsNull() {
    assertNull(selector.selectMove(new ArrayList<>()));
  }

  @Test
  public void selectMove_nonEmptyList_returnsMove() {
    Move selectedMove = selector.selectMove(moves);
    assertNotNull(selectedMove);
    assertTrue(moves.contains(selectedMove));
  }

  @Test
  public void pickRandomAction_validUpperBound_returnsValidIndex() {
    int upperBound = moves.size();
    int index = selector.pickRandomAction(upperBound);
    assertTrue(index >= 0 && index < upperBound);
  }


  @Test
  public void initializeRandomNumberGenerator_sameSeed_sameMoveSelected() {
    int seed = 12345;
    selector.initializeRandomNumberGenerator(seed);
    Move move1 = selector.selectMove(moves);

    MadMaxMoveSelector selector2 = new MadMaxMoveSelector();
    selector2.initializeRandomNumberGenerator(seed);
    Move move2 = selector2.selectMove(moves);

    assertEquals(move1, move2);
  }


}
