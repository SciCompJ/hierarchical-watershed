/**
 * 
 */
package imago.incub.image.morphology.watershed;

import imago.gui.FramePlugin;
import imago.gui.GenericDialog;
import imago.gui.ImagoFrame;
import imago.image.ImageFrame;
import imago.image.ImageHandle;
import net.sci.array.Array;
import net.sci.array.ArrayOperator;
import net.sci.image.Image;
import net.sci.image.connectivity.Connectivity2D;


/**
 * Computes hierarchical watershed segmentation of a scalar image.
 *
 * @author David Legland
 */
public class HierarchicalWatershedPlugin implements FramePlugin
{
    // =============================================================
    // Class variables
    
    /**
     * The radius of the structuring element, in pixels.
     */
    int radius = 2;
  
    private String[] connStrings = new String[] {"C4", "C8"};
    
	public HierarchicalWatershedPlugin() 
	{
	}
	
	@Override
	public void run(ImagoFrame frame, String args) 
	{
        System.out.println("hierarchical watershed");

        // get current image data
        ImageFrame imageFrame = (ImageFrame) frame;
        Image image = imageFrame.getImageHandle().getImage();
        Array<?> array = image.getData();

        int nd = array.dimensionality();
        if (nd != 2)
        {
            System.err.println("Requires image of dimensionality equal to 2");
            return;
        }
        
        // Creates generic dialog
        GenericDialog gd = new GenericDialog(frame, "Hierarchical Watershed");
        gd.addChoice("Connectivity: ", connStrings, connStrings[0]);

        gd.showDialog();
        if (gd.getOutput() == GenericDialog.Output.CANCEL) 
        {
            return;
        }
        
        // parse dialog results
        int connIndex = gd.getNextChoiceIndex();
        
        // Create the morphological filter
        ArrayOperator algo = switch (connIndex)
        {
            case 0 -> algo = new HierarchicalWatershed2D(Connectivity2D.C4); 
            case 1 -> algo = new HierarchicalWatershed2D(Connectivity2D.C8);
            default ->throw new RuntimeException("Unknown Operation index");
        };
        
        // Execute core of the plugin on the array of original image
        Image resultImage = imageFrame.runOperator(algo, image);
        
        // setup name of result image
        resultImage.setName(image.getName() + "-HierWat" + connStrings[connIndex]);
        
        ImageFrame.create(resultImage, frame);
	}

    /**
     * Returns true if the current frame contains a scalar 2D image.
     * 
     * @param frame
     *            the frame from which the plugin will be called
     * @return true if the frame contains a 2D scalar image
     */
    @Override
    public boolean isEnabled(ImagoFrame frame)
    {
        // check frame class
        if (!(frame instanceof ImageFrame))
            return false;
        
        // check image
        ImageHandle doc = ((ImageFrame) frame).getImageHandle();
        Image image = doc.getImage();
        if (image == null)
            return false;

        if (image.getDimension() != 2) return false;
        if (!image.isScalarImage()) return false;
        return true;
    }
}
