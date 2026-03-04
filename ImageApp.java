/*
  ImageApp: 
 */
import java.awt.Color;

public class ImageApp
{
  //Helper methods that manipulate the image using 2D algorithms (1st requirement)

  //Helper method to recolor an image by changing the RGB color of each Pixel (2nd requirement)
  public static void recolorImage(Picture img)
  {
    Pixel[][] pixels = img.getPixels2D();

    for (Pixel[] row : pixels)
    {
      for (int j = 0; j < pixels[0].length; j++)
      {
        Color col = row[j].getColor();
        int red = col.getRed();
        int green = col.getGreen();
        int blue = col.getBlue();
        row[j].setColor(new Color(blue, red, green));
      }
    }
  }

  //Helper method to create a photographic negative of the image by subtracting each RGB value from 255 (2nd requirement)
  public static void negativeImage(Picture img)
  {
    Pixel[][] pixels = img.getPixels2D();

    for (Pixel[] row : pixels)
    {
      for (int j = 0; j < pixels[0].length; j++)
      {
        Color col = row[j].getColor();
        int red = col.getRed();
        int green = col.getGreen();
        int blue = col.getBlue();
        row[j].setColor(new Color(255 - red, 255 - green, 255 - blue));
      }
    }
  }

  //Helper method to create a grayscale version of the image by averaging the RGB values (2nd requirement)
  public static void grayscaleImage(Picture img)
  {
    Pixel[][] pixels = img.getPixels2D();

    for (Pixel[] row : pixels)
    {
      for (int j = 0; j < pixels[0].length; j++)
      {
        Color col = row[j].getColor();
        int red = col.getRed();
        int green = col.getGreen();
        int blue = col.getBlue();
        int average = (red + green + blue) / 3;
        row[j].setColor(new Color(average, average, average));
      }
    }
  }

  //Helper method to rotate an image 180 degrees by swapping each pixel about the center (3rd requirement)
  public static void rotate180Image(Picture img)
  {
    Pixel[][] pixels = img.getPixels2D();

    for (int i = 0; i < pixels.length / 2; i++)
    {
      for (int j = 0; j < pixels[0].length; j++)
      {
        Color col1 = pixels[i][j].getColor();
        Color col2 = pixels[pixels.length - i - 1][pixels[0].length - j - 1].getColor();
        pixels[i][j].setColor(col2);
        pixels[pixels.length - i - 1][pixels[0].length - j - 1].setColor(col1);
      }
    }
  }

  //Helper method to rotate an image 90 degrees by finding new coordinates of each pixel and making sure they exists (3rd requirement)
  public static void rotate90Image(Picture original)
  {
    Pixel[][] originalPixels = original.getPixels2D();
    int h = originalPixels.length;
    int w = originalPixels[0].length;

    Picture sourceCopy = new Picture(original);
    Pixel[][] sourcePixels = sourceCopy.getPixels2D();

    for (Pixel[] row : originalPixels)
    {
      for (Pixel pixel : row)
      {
        pixel.setColor(Color.WHITE);
      }
    }

    for (int r = 0; r < h; r++)
    {
      for (int c = 0; c < w; c++)
      {
        int y = c;
        int x = h - 1 - r;
        if (y >= 0 && y < h && x >= 0 && x < w)
        {
          originalPixels[y][x].setColor(sourcePixels[r][c].getColor());
        }
      }
    }
  }

  //Helper method to rotate an image -90 degrees by finding new coordinates of each pixel and making sure they exists (3rd requirement)
  public static void rotateNegative90Image(Picture original)
  {
    Pixel[][] originalPixels = original.getPixels2D();
    int h = originalPixels.length;
    int w = originalPixels[0].length;

    Picture sourceCopy = new Picture(original);
    Pixel[][] sourcePixels = sourceCopy.getPixels2D();

    for (Pixel[] row : originalPixels)
    {
      for (Pixel pixel : row)
      {
        pixel.setColor(Color.WHITE);
      }
    }

    for (int r = 0; r < h; r++)
    {
      for (int c = 0; c < w; c++)
      {
        int y = w - 1 - c;
        int x = r;
        if (y >= 0 && y < h && x >= 0 && x < w)
        {
          originalPixels[y][x].setColor(sourcePixels[r][c].getColor());
        }
      }
    }
  }

  //Helper method to add smaller image to larger image at a coordinate, and removing and white (4th requirement)
  public static void addSmallImageToLarge(Picture largeImg, Picture smallImg, int x, int y)
  {
    //Initializes the bigger and smaller images' pixels
    Pixel[][] imagePixels = largeImg.getPixels2D();
    Pixel[][] smallPixels = smallImg.getPixels2D();

    //Iterate through each Y coordinate of smaller image, makes sure its in bound
    for (int i = 0; i < smallPixels.length && i + y < imagePixels.length; i++)
    {
      //Iterates through each X coordiante of smaller image, makes sure its in bound
      for (int j = 0; j < smallPixels[0].length && j + x < imagePixels[0].length; j++)
      {
        //Make sure pixel isn't white
        if (!smallPixels[i][j].getColor().equals(Color.WHITE))
        {
          //Adds the pixel to the bigger image
          imagePixels[i + y][j + x].setColor(smallPixels[i][j].getColor());
        }
      }
    }
  }

  public static void main(String[] args)
  {
    // use any file from the lib folder
    String pictureFile = "lib/beach.jpg";

    // Get an image, get 2d array of pixels, show a color of a pixel, and display the image
    Picture origImg = new Picture(pictureFile);
    Pixel[][] origPixels = origImg.getPixels2D();

    // Image #1 Using the original image and pixels, recolor an image by changing the RGB color of each Pixel
    Picture recoloredImg = new Picture(pictureFile);
    recolorImage(recoloredImg);

    // Image #2 Using the original image and pixels, create a photographic negative of the image
    Picture negImg = new Picture(pictureFile);
    negativeImage(negImg);

    // Image #3 Using the original image and pixels, create a grayscale version of the image
    Picture grayscaleImg = new Picture(pictureFile);
    grayscaleImage(grayscaleImg);

    // Image #4 Using the original image and pixels, rotate it 180 degrees
    Picture upsidedownImage = new Picture(pictureFile);
    rotate180Image(upsidedownImage);

    // Image #5 Using the original image and pixels, rotate image 90
    Picture rotateImg = new Picture(pictureFile);
    rotate90Image(rotateImg);

    // Image #6 Using the original image and pixels, rotate image -90
    Picture rotateImg2 = new Picture(pictureFile);
    rotateNegative90Image(rotateImg2);

    // Final Image: Add a small image to a larger one

    //Initialize big image and smaller images
    Picture image = new Picture(pictureFile);
    Picture smallImg = new Picture("lib2/balloon.png");
    Picture smallImg2 = new Picture("lib2/cat.png");
    Picture smallImg3 = new Picture("lib/bridge.jpg");
    Picture smallImg4 = new Picture("lib2/fish.png");
    
    recolorImage(smallImg); //Adds a recolored image
    rotate180Image(smallImg2); //Adds a reoriented image

    addSmallImageToLarge(image, smallImg, 200, 30);
    addSmallImageToLarge(image, smallImg2, 150, 300);
    addSmallImageToLarge(image, smallImg3, 300, 0); //Adds an additional lib2 image to the lib1 image
    addSmallImageToLarge(image, smallImg4, 140, 230); //Extracts part of an image and adds it to the larger image

    //Explores the final image
    image.explore();
  }
}
