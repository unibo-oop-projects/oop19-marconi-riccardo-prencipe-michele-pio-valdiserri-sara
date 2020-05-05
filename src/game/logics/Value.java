package game.logics;

import java.awt.Color;

/**
 * this enum represent the tile's value and the color associated at the value 
 * 
 * @author VALDISERRI SARA 
 *
 */

public enum Value {

	_0 (0, setColor(248,248,255)),
	_2   (2,setColor(250,240,230)),
	_4   (4, setColor(255,228,196)),
    _8   (8, setColor(255,236,139)),
    _16  (16,  setColor(255,215,0)),
    _32  (32, setColor(255,165,79)),
    _64  (64,  setColor(255,127,36)),
    _128 (128,  setColor(238,118,33)),
    _256 (256,   setColor(255,99,71)),
    _512 (512,   setColor(238,92,66)),
    _1024(1024,  setColor(238,0,0)),
    _2048(2048, setColor(209,95,238));
    ;

    private final int value;
	private final Color color;
	
	Value(int v , Color color) {
        this.value = v;
        this.color=color;
    }

    
/**
 * This method set the color of Tile used the code of RGB 
 * @param r
 * @param g
 * @param b
 */
	public static Color setColor(int r, int g, int b ) {
		Color color=new Color(r,g,b);
		return color;
	}


public Color getColor() {
	return color;
}


public int getValue() {
	return value;
}
	
}
