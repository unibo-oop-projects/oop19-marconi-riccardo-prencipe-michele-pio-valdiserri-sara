package view.utils;

import javafx.scene.image.Image;



/**
 * convert to an Image Object
 *
 */
public enum ImageViewObject {

    /**
     * 
     */
    LOGO("view/images/2048_logo.png"),
    /**
     * 
     */
    HTP("view/images/howtoplay.jpg"),
    /**
     * 
     */
    IMAGE2048("view/images/2048.png");

    private Image image;

    ImageViewObject(final String name) {
	this.image = new Image(this.getClass().getClassLoader().getResourceAsStream(name));
    }

    /**
     * @return {@link Image}
     */
    public Image getImage() {
	return this.image;
    }

}
