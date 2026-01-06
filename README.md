# Hierarchical watershed
A plugin for the Imago application that allows to perform **hierarchical watershed segmentation** on grayscale or intensity images.

## Installation

* download the jar filefrom the latest release
* copy the file into the "plugins" directory of your local Imago installation

## Usage

When an image is open, choose the option "Segmentation > Hierarchical Watershed" from the menu. A dialog opens to select the connectivity to use (C4 is fine for most usages).

The plugin performs hierarchical watershed algorithm on the current image, and opens a new image that show the **dynamic** associated to each boundary.
By checking interactively the values of the boundary, it is easy to choose a threshold value that will result in a suitable segmented image.

