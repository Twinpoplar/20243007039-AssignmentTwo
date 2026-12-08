package com.example.assignmenttwo;

import android.widget.ImageView;

/**
 * One hole of the game board. A mole is either showing or hidden.
 */
public class Mole {

    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Shows or hides the mole by swapping the hole image.
     */
    public void setVisible(boolean visible) {
        isVisible = visible;
        imageView.setImageResource(visible ? R.drawable.img_with_mole : R.drawable.img_without_mole);
    }
}
