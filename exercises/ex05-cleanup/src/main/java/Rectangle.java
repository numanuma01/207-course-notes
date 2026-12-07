/** A rectangle whose dimensions can be scaled. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given dimensions.
   *
   * @param width the initial width
   * @param height the initial height
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area of the rectangle.
   *
   * @return the product of the width and height
   */
  public double area() {
    return width * height;
  }

  /**
   * Multiplies both dimensions by the given factor.
   *
   * @param factor the multiplier applied to each dimension
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Compares the area of this rectangle with another rectangle's area.
   *
   * @param other the rectangle to compare
   * @return whether this rectangle has a strictly greater area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
