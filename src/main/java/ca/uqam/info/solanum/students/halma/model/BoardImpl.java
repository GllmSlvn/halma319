package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.FieldException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * This class is responsible for creating a star-shaped board.
 * The board is filled with fields in the correct positions and initialized
 * with the appropriate state, whether it is a home field or a playable field.
 */
public class BoardImpl implements Board {
  private final int baseSize;
  private final Set<Field> allFields;
  private final int numPlayers;
  private final Set<Field> homeFields;
  private boolean isValidA;
  private boolean isValidB;
  private boolean isPlayableA;
  private boolean isPlayableB;

  /**
   * Initialize the parameter's use in the class.
   *
   * @param baseSize   this integer represent the size of a side of the hexagon inside the star.
   * @param numPlayers number of players in the game (should be 3 or 6).
   */
  public BoardImpl(int baseSize, int numPlayers) {
    this.baseSize = baseSize;
    this.numPlayers = numPlayers;
    this.homeFields = new HashSet<>();
    this.allFields = initializeBoard();
  }

  /**
   * Creates all the necessary fields to form the star-shaped board
   * and determines whether each field is a home or a playable field.
   *
   * @return A list of all field positions.
   */
  private Set<Field> initializeBoard() {
    Set<Field> fields = new HashSet<>();
    int parity = (baseSize % 2 == 0) ? 0 : 1;
    int width = 4 * baseSize + 1;
    int height = 6 * baseSize + 1;
    int center = height / 2;
    for (int y = 0; y <= center; y++) {
      processRow(fields, y, center, width, parity);
    }
    return sortFields(fields);
  }

  private void processRow(Set<Field> fields, int y, int center, int width, int parity) {
    isValidA = true;
    isValidB = (y % 2 == parity);
    int indexUp = center - y;
    int indexDown = center + y;
    int offset = (y % 2 != 0) ? 1 : 0;
    for (int x = offset; x < width; x++) {
      isPlayableA = false;
      isPlayableB = false;
      isValidA = processFieldA(fields, x, y, indexUp, indexDown, isValidA);
      isValidB = processFieldB(fields, x, y, indexUp, indexDown, isValidB);
      markHomeFields(fields, x, y, indexUp, indexDown);
    }

  }

  private boolean processFieldA(Set<Field> fields, int x, int y, int indexUp,
                                int indexDown, boolean isValidA) {
    if (x >= y && x < baseSize * 3 + 1) {
      if (isValidA) {
        addFieldIfNotPresent(fields, new Field(x, indexUp));
        addFieldIfNotPresent(fields, new Field(x, indexDown));
        isPlayableA = true;
      }
      return !isValidA;
    }
    return isValidA;
  }

  private boolean processFieldB(Set<Field> fields, int x, int y, int indexUp,
                                int indexDown, boolean isValidB) {
    if (x >= baseSize && x < (4 * baseSize + 1) - y) {
      if (isValidB) {
        addFieldIfNotPresent(fields, new Field(x, indexUp));
        addFieldIfNotPresent(fields, new Field(x, indexDown));
        isPlayableB = true;
      }
      return !isValidB;
    }
    return isValidB;
  }

  private void markHomeFields(Set<Field> fields, int x, int y, int indexUp, int indexDown) {
    Field fieldUp = new Field(x, indexUp);
    Field fieldDown = new Field(x, indexDown);
    if (fields.contains(fieldUp) && fields.contains(fieldDown)) {
      isValidHomeField(fieldUp, fieldDown);
    }
  }

  private void isValidHomeField(Field fieldUp, Field fieldDown) {
    if (isPlayableA  != isPlayableB) {
      homeFields.add(fieldUp);
      homeFields.add(fieldDown);
    }
  }

  private void addFieldIfNotPresent(Set<Field> fields, Field field) {
    if (!fields.contains(field)) {
      fields.add(field);
    }
  }

  private Set<Field> sortFields(Set<Field> fields) {
    List<Field> sortedFields = new ArrayList<>(fields);
    sortedFields.sort((f1, f2) -> {
      if (f1.y() != f2.y()) {
        return Integer.compare(f1.y(), f2.y());
      }
      return Integer.compare(f1.x(), f2.x());
    });
    return new LinkedHashSet<>(sortedFields);
  }

  @Override
  public Set<Field> getAllFields() {
    return Collections.unmodifiableSet(allFields);
  }

  @Override
  public Set<Field> getHomeFieldsForPlayer(int player) {
    Set<Field> playerHomeFields = new HashSet<>();
    int centerX = calculateCenterX();
    int centerY = calculateCenterY();
    for (Field field : homeFields) {
      if (isPlayerHome(field, player, centerX, centerY)) {
        playerHomeFields.add(field);
      }
    }
    return playerHomeFields;
  }

  private int calculateCenterX() {
    return (4 * baseSize) / 2;
  }

  private int calculateCenterY() {
    return (6 * baseSize) / 2;
  }

  private boolean isPlayerHome(Field field, int player, int centerX, int centerY) {
    return switch (player) {
      case 0 -> isLeftZone(field, centerX);
      case 1 -> isTopRightZone(field, centerX, centerY);
      case 2 -> isBottomRightZone(field, centerX, centerY);
      case 3 -> isRightZone(field, centerX);
      case 4 -> isBottomLeftZone(field, centerX, centerY);
      case 5 -> isTopLeftZone(field, centerX, centerY);
      default -> false;
    };
  }

  private boolean isTopLeftZone(Field field, int centerX, int centerY) {
    return field.y() < centerY - baseSize
        && field.x() < centerX;
  }

  private boolean isTopRightZone(Field field, int centerX, int centerY) {
    return field.y() < centerY - baseSize
        && field.x() > centerX;
  }

  private boolean isBottomLeftZone(Field field, int centerX, int centerY) {
    return field.y() > centerY + baseSize
        && field.x() < centerX;
  }

  private boolean isBottomRightZone(Field field, int centerX, int centerY) {
    return field.y() > centerY + baseSize
        && field.x() > centerX;
  }

  private boolean isLeftZone(Field field, int centerX) {
    return field.x() < centerX - baseSize;
  }

  private boolean isRightZone(Field field, int centerX) {
    return field.x() > centerX + baseSize;
  }

  @Override
  public Set<Field> getAllHomeFields() {
    return Collections.unmodifiableSet(homeFields);
  }

  @Override
  public Set<Field> getTargetFieldsForPlayer(int player) {
    //int[] goalMapping = {4, 5, 3, 2, 0, 1};
    int[] goalMapping = {3, 4, 5, 0, 1, 2};
    return getHomeFieldsForPlayer(goalMapping[player]);
  }

  @Override
  public Set<Field> getNeighbours(Field field) {
    validateField(field);
    Set<Field> neighbours = new HashSet<>();
    for (Field f : allFields) {
      if (isNeighbour(field, f)) {
        neighbours.add(f);
      }
    }
    return neighbours;
  }

  private void validateField(Field field) {
    if (!allFields.contains(field)) {
      throw new FieldException("Origin Field is not valid");
    }
  }

  private boolean isNeighbour(Field origin, Field f) {
    return isWithinxRange(origin, f)
        && isWithinyRange(origin, f)
        && !origin.equals(f);
  }

  private boolean isWithinxRange(Field origin, Field f) {
    return f.x() >= origin.x() - 1 && f.x() <= origin.x() + 1;
  }

  private boolean isWithinyRange(Field origin, Field f) {
    return f.y() >= origin.y() - 2 && f.y() <= origin.y() + 2;
  }

  @Override
  public Field getExtendedNeighbour(Field field, Field field1) {
    Field extendedNeighbour = null;
    Set<Field> neighbours = getNeighbours(field);
    if (!neighbours.contains(field1)) {
      throw new FieldException("Neighbour " + field1 + " is not a neighbour");
    } else {
      int x = 2 * field1.x() - field.x();
      int y = 2 * field1.y() - field.y();
      extendedNeighbour = new Field(x, y);
      if (!allFields.contains(extendedNeighbour)) {
        extendedNeighbour = null;
      }
    }
    return extendedNeighbour;
  }
}