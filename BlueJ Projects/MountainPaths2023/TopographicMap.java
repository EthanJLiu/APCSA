import acm.graphics.*;
import java.awt.Color;
import acm.program.*;


public class TopographicMap
{
    // private instance variables
    private double[][] mapData;
    private boolean valid;

    public TopographicMap(String filename, int rows, int cols)
    {
        // you'll do this in task #1
        valid = true;
        mapData = new double[rows][cols];
        double[] data = FileHelper.readDataFromFile(filename, rows * cols);
        if(data.length != rows*cols) {
            valid = false;
        } else {
            mapData = new double[rows][cols];
            int counter = 0;
            for(int r = 0; r<rows; r++) {
                for(int c = 0; c<cols; c++) {
                    mapData[r][c] = data[counter];
                    counter++;
                }
            }
        }
        
    }

    public boolean isValid() {return valid;}
    
    private double findMinimum()
    {
        // you'll do this in task #3
        double currentMin = mapData[0][0];
        for(int r = 0; r < mapData.length; r++) {
            for(int c = 0; c< mapData[0].length; c++) {
                if(mapData[r][c] < currentMin) {
                    currentMin = mapData[r][c];
                }
            }
        }
        return currentMin; // just to get it to compile
    }

    private double findMaximum()
    {
        double currentMax = mapData[0][0];
        for(int r = 0; r < mapData.length; r++) {
            for(int c = 0; c< mapData[0].length; c++) {
                if(mapData[r][c] > currentMax) {
                    currentMax = mapData[r][c];
                }
            }
        }
        return currentMax;
    }

    public void drawMap(GraphicsProgram graphics)
    {
        double min = this.findMinimum();
        double max = this.findMaximum();
        
        for(int r = 0; r<mapData.length; r++) {
            for(int c = 0; c<mapData[0].length; c++) {
                int gray = (int)((mapData[r][c]-min) / (max-min) * 255);
                Color grayColor = new Color(gray,gray,gray);
                GRect pixel = new GRect(c,r,1,1);
                pixel.setColor(grayColor);
                pixel.setFilled(true);
                graphics.add(pixel);
            }
        }

        // you'll do this in task #4
    }

    public double drawLowestElevPath(GraphicsProgram graphics, int startRow, Color drawColor)
    {
        double total = 0;
        int currentRow = startRow;
        for(int c = 0; c<mapData[0].length-1; c++) {
            double changeR = Math.abs(mapData[currentRow][c] - mapData[currentRow][c+1]);
            double changeU; 
            double changeD;
            if(currentRow == 0) 
                changeU = Integer.MAX_VALUE;
            else
                changeU = Math.abs(mapData[currentRow][c] - mapData[currentRow-1][c+1]);
                
            if(currentRow == mapData.length-1) 
                changeD = Integer.MAX_VALUE;
            else
                changeD = Math.abs(mapData[currentRow][c] - mapData[currentRow+1][c+1]); 
            
            if(changeR <= changeU && changeR <=changeD) {
                total += changeR;
            } else if(changeU < changeD) {
                total += changeU;
                currentRow = currentRow -1;
            } else if(changeD < changeU) {
                total += changeD;
                currentRow = currentRow +1;
            } else if(Math.random() < 0.5) {
                total += changeU;
                currentRow = currentRow -1;
            } else {
               total += changeD;
               currentRow = currentRow +1; 
            }
            GRect pixel = new GRect(c, currentRow, 1, 1);
            pixel.setColor(drawColor);
            graphics.add(pixel);
        }
        
        
        return total; // just to get it to compile
    }

    public int getIndexOfLowestElevPath(GraphicsProgram graphics)
    {
        int indexLow = 0;
        double lowest = drawLowestElevPath(graphics, indexLow, Color.red);

        for(int i = 1; i<mapData.length; i++) {
            double num = drawLowestElevPath(graphics, i, Color.red);
            if(lowest > num) {
                indexLow = i;
                lowest = num;
            }
        }
        
        return indexLow; // just to get it to compile
    }
    
}
