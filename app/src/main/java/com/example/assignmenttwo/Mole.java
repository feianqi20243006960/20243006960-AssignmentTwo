package com.example.assignmenttwo;

import android.widget.ImageView;

/**
 * One of the nine holes on the Whack-A-Mole board.
 *
 * <p>A mole records its board position, the {@link ImageView} that draws it,
 * and whether it is currently up. The bitmap shown in the view is kept in step
 * with {@link #isVisible()}.</p>
 */
public class Mole {

    private int index;
    private ImageView imageView;
    private boolean isVisible;

    /**
     * Creates a mole for one hole. The hole starts empty.
     *
     * @param index     board position from 0 (top left) to 8 (bottom right)
     * @param imageView the view used to display this hole
     */
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        setVisible(false);
    }

    /**
     * Returns the board position of this mole.
     *
     * @return the zero-based board index
     */
    public int getIndex() {
        return index;
    }

    /**
     * Returns the view that represents this hole.
     *
     * @return the hole's {@link ImageView}
     */
    public ImageView getImageView() {
        return imageView;
    }

    /**
     * Reports whether the mole is currently up.
     *
     * @return {@code true} when the mole is visible
     */
    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Pushes the mole down or brings it up. Both the image and the accessibility
     * description are updated so the board is understandable without sight of
     * the picture.
     *
     * @param visible {@code true} to show the mole, {@code false} to show an empty hole
     */
    public void setVisible(boolean visible) {
        isVisible = visible;
        imageView.setImageResource(visible ? R.drawable.img_with_mole : R.drawable.img_without_mole);

        int descriptionId = visible
                ? R.string.mole_score_description
                : R.string.mole_no_score_description;
        imageView.setContentDescription(imageView.getContext().getString(descriptionId));
    }
}
