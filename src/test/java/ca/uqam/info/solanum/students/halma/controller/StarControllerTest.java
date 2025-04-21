package ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.AbstractControllerTest;
import ca.uqam.info.solanum.inf2050.f24halma.controller.AbstractStarControllerTest;
import ca.uqam.info.solanum.inf2050.f24halma.controller.Controller;
import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.controller.Move;
import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.FieldException;
import ca.uqam.info.solanum.students.halma.model.ModelImpl;
import java.util.List;
import java.util.Set;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.junit.Assert.assertNull;

public class StarControllerTest extends AbstractStarControllerTest {
  private ControllerImpl controller;
  private ModelImpl model;

  @Override
  public Controller getController(int baseSize, String[] playerNames) {
    ModelFactory modelFactory = new StarModelFactory();
    return new ControllerImpl(modelFactory, baseSize, playerNames);
  }

  @Override
  public Controller getControllerForMinimalImplementingShape() {
    return getController(1, new String[] {"J1", "J2", "J3"});
    //return getController(5, new String[] {"J1", "J2", "J3"});
  }

  @Override
  public Controller getControllerForDefaultImplementingShape() {
    return getController(2, new String[] {"J1", "J2", "J3"});
    //return getController(8, new String[] {"J1", "J2", "J3"});
  }

  @Before
  public void setUp() {
    int baseSize = 3;
    String[] playerNames = new String[] {"Joueur1", "Joueur2"};
    model = new ModelImpl(baseSize, playerNames);
    ModelFactory factory = (bs, names) -> model;
    controller = new ControllerImpl(factory, baseSize, playerNames);
  }

  @Test
  public void testGetPlayerMoves_EmptyBoard() {
    List<Move> moves = controller.getPlayerMoves();
    int initialPieces = model.getPlayerFields(0).size();
    System.out.println("Initial pieces: " + initialPieces);
    assertFalse("Should return initial moves", moves.isEmpty());
  }

  @Test
  public void testPerformMove_SimpleMove() throws FieldException {
    Field origin = findField(model.getBoard(), 3, 0);
    Field target = findField(model.getBoard(), 4, 1);
    model.occupyField(0, origin);
    Move move = new Move(origin, target, false);
    controller.performMove(move);
    assertTrue("Target not occupied", model.getPlayerFields(0).contains(target));
    assertFalse("Origin not freed", model.getPlayerFields(0).contains(origin));
    assertEquals("Wrong active player", 1, model.getCurrentPlayer());
  }

  @Test
  public void testPerformMove_JumpWithContinuation() {
    Field origin = findField(model.getBoard(), 3, 0);
    Field intermediate = findField(model.getBoard(), 4, 1);
    Field target = findField(model.getBoard(), 5, 2);
    assertTrue("Target should be empty", model.isClear(target));
    assertTrue("Intermediate should be empty", model.isClear(intermediate));
    model.occupyField(0, origin);
    model.occupyField(1, intermediate);
    Move move = new Move(origin, target, true);
    controller.performMove(move);
    assertTrue("Target not occupied", model.getPlayerFields(0).contains(target));
  }

  @Test(expected = RuntimeException.class)
  public void testPerformMove_InvalidMove() {
    Field invalidOrigin = findField(model.getBoard(), 3, 0);
    Field invalidTarget = findField(model.getBoard(), 99, 99);
    model.occupyField(0, invalidOrigin);
    Move invalidMove = new Move(invalidOrigin, invalidTarget, false);
    controller.performMove(invalidMove);
  }

  @Test
  public void testPerformMove_NullMove_ShouldSkipToNextPlayer() {
    int initialPlayer = model.getCurrentPlayer();
    controller.performMove(null);
    int nextPlayer = model.getCurrentPlayer();
    assertNotEquals("current player should have change", initialPlayer, nextPlayer);
    List<Move> nextMoves = controller.getPlayerMoves();
    assertFalse("next player should have available moves", nextMoves.isEmpty());
  }

  @Test
  public void testPerformMove_StateResetAfterSimpleMove() throws FieldException {
    Field origin = findField(model.getBoard(), 3, 0);
    Field target = findField(model.getBoard(), 4, 1);
    model.occupyField(0, origin);
    Move move = new Move(origin, target, false);
    controller.performMove(move);
    assertNull("previousJumpOrigin not reset", controller.getPreviousJumpOrigin());
    assertNull("lastJumpedPiece not reset", controller.getLastJumpedPiece());
  }

  @Test(expected = RuntimeException.class)
  public void testPerformMove_OccupiedTarget_Throws() {
    Field origin = findField(model.getBoard(), 3, 0);
    Field occupiedTarget = findField(model.getBoard(), 4, 1);
    model.occupyField(0, origin);
    model.occupyField(1, occupiedTarget);
    controller.performMove(new Move(origin, occupiedTarget, false));
  }

  @Test
  public void testIsGameOver_NoWinner() {
    assertFalse("The game should not be over", controller.isGameOver());
  }

  @Test
  public void testIsGameOver_Player1Wins() {
    int player = 0;
    Set<Field> targetFields = model.getBoard().getTargetFieldsForPlayer(player);
    model.getPlayerFields(player).forEach(f -> {
      try {
        model.clearField(f);
      } catch (FieldException ignored) {
      }
    });
    targetFields.forEach(f -> {
      try {
        model.occupyField(player, f);
      } catch (FieldException ignored) {
      }
    });
    assertTrue("Player1 should have won", controller.isGameOver());
  }

  @Test(expected = RuntimeException.class)
  public void testGenerateJumps_InvalidField_ThrowsException() throws FieldException {
    Field origin = findField(model.getBoard(), 3, 0);
    Field invalidField = new Field(-1, -1);
    model.occupyField(1, origin);
    model.getBoard().getAllFields().add(invalidField);
    controller.getPlayerMoves();
  }

  @Test(expected = RuntimeException.class)
  public void testCheckNeighbourJump_InvalidField_ThrowsRuntimeException() {
    Field origin = findField(model.getBoard(), 3, 0);
    Field invalidNeighbour = new Field(-1, -1);
    model.getBoard().getAllFields().add(invalidNeighbour);
    model.getPlayerFields(0).add(origin);
    controller.getPlayerMoves();
  }

  private Field findField(Board board, int x, int y) {
    String targetCoords = String.format("(%02d,%02d)", x, y);
    return board.getAllFields().stream()
        .filter(f -> f.toString().contains(targetCoords))
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException(
            "Field " + targetCoords + " not found. Available fields: "
                + board.getAllFields()
        ));
  }
}
