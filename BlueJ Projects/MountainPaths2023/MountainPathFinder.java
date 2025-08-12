
import acm.program.*;
import acm.graphics.*;
import java.awt.Color;
import java.awt.event.*;
import javax.swing.*;

public class MountainPathFinder extends GraphicsProgram
{
    private TopographicMap mountainMap;

    private JButton loadButton;
    private JButton drawButton;
    private JButton findPathButton;
    private JTextField fileNameField;
    private JTextField rowsField, colsField;

    public void init()
    {
        setSize(960, 560);
        setTitle("Mountain Path Finder");
        initGUI();
    }

    public void run()
    {
        addActionListeners();
    }

    private void initGUI()
    {
        JLabel fileNameLabel = new JLabel("File name:");
        add(fileNameLabel, NORTH);
        
        fileNameField = new JTextField("Colorado_480x480.txt", 18);
        add(fileNameField, NORTH);
        
        JLabel sizeLabel = new JLabel("Map size: ");
        add(sizeLabel, NORTH);
        
        rowsField = new JTextField("480", 3);
        add(rowsField, NORTH);
        
        JLabel xLabel = new JLabel("x");
        add(xLabel, NORTH);
        
        colsField = new JTextField("480", 3);
        add(colsField, NORTH);
        
        loadButton = new JButton("Load File");
        add(loadButton, NORTH);
        
        drawButton = new JButton("Draw map");
        drawButton.setEnabled(false);
        add(drawButton, NORTH);
        
        findPathButton = new JButton("Find Path");
        findPathButton.setEnabled(false);
        add(findPathButton, NORTH);
    }

    public void actionPerformed(ActionEvent event)
    {
        if (event.getSource() == loadButton)
            handleLoadButton();
        if (event.getSource() == drawButton)
            handleDrawButton();
        if (event.getSource() == findPathButton)
            handleFindPathButton();
        // more to do here eventually
    }
    
    
    private void handleFindPathButton() {
        int index = mountainMap.getIndexOfLowestElevPath(this);
        mountainMap.drawLowestElevPath(this, index, Color.green);
    }

    private void handleDrawButton() {
        mountainMap.drawMap(this);
        drawButton.setEnabled(false);
        findPathButton.setEnabled(true);
    }
    private void handleLoadButton()
    {
        removeAll();
        String filename = fileNameField.getText();
        int rows = Integer.parseInt(rowsField.getText());
        int cols = Integer.parseInt(colsField.getText());
        mountainMap = new TopographicMap(filename, rows, cols);
        findPathButton.setEnabled(false);
        if(mountainMap.isValid()) {
            JOptionPane.showMessageDialog(this, "Map loaded successfully!");
            drawButton.setEnabled(true);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to load map");
        }
    }


}
