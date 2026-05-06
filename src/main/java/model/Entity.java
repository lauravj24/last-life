package model;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.InputStream;

/**
 * @author Andrés Felipe Londoño Tabares
 * @params x
 * @params y
 * @params width
 * @params heigth
 * @BufferedImage Clase abstracta base para todas las entidades del juego.
 * Define posición sprite, dirección y posición.
 * Las subclases deben implementar el método actualizar.
 *
 */
public abstract class Entity {

    //Constantes para el manejo de las direcciones
    protected static final int DIR_NONE = 0;
    protected static final int DIR_LEFT = 1;
    protected static final int DIR_RIGHT = 3;
    protected static final int DIR_UP = 5;
    protected static final int DIR_DOWN = 2;


    private int x; //Movimiento en eje Y
    private int y; //Movimiento en eje X
    private int width; //Ancho de la entidad
    private int heigth; //Alto de la entidad
    private BufferedImage sprite; //Nos permite utilizar los frames de las entidades
    private boolean active; //Permite saber si está activa o no la subclase
    private int direction; //Nos permite saber en que dirección va la subclase

    public Entity(int x, int y, BufferedImage sprite) {
        this.x = x;
        this.y = y;
        this.sprite = sprite;

        if (sprite != null) {

            sprite.getHeight();
            sprite.getHeight();

        }

        this.active = true;
        this.direction = DIR_NONE;

    }

    /**
     * Cada clase actualiza de forma independiente su entidad
     */
    public abstract void update();


    /**
     * Método para verificar colición
     */

    public Rectangle getHitBox() {

        return new Rectangle(x, y, width, heigth);

    }

    /**
     * Clase para predecir una colisión futura
     *
     * @param pX
     * @param pY
     * @return
     */

    public Rectangle getHitBox(int pX, int pY) {

        return new Rectangle(pX, pY, width, heigth);

    }

    /**
     * Calcula el desplazamiento horizontal según la dirección actual.
     * Devuelve -1, 0 o +1.
     */
    public int calculateDx() {
        if (direction == DIR_LEFT) return -1;
        if (direction == DIR_RIGHT) return 1;
        return 0;
    }

    /**
     * Calcula el desplazamiento vertical según la dirección actual.
     * Devuelve -1, 0 o +1.
     */
    public int calcularDy() {

        if (direction == DIR_UP) return -1;

        if (direction == DIR_DOWN) return 1;

        return 0;

    }

    /**
     * Carga una imagen desde la carpeta de recursos.
     * Uso: Entidad.cargarImagen("pacman_left.png")
     */
    public static BufferedImage uploadImage(String nombre) {

        try {

            InputStream is = Entity.class.getResourceAsStream("/resources/images/" + nombre);

            if (is == null) {

                System.err.println("Imagen no encontrada: " + nombre);

                return null;

            }

            return ImageIO.read(is);

        } catch (Exception e) {

            System.err.println("Error cargando imagen: " + nombre);

            return null;
        }

    }

    //Setters y Getters
    public int getX() {

        return x;

    }

    public void setX(int x) {

        this.x = x;

    }

    public int getY() {

        return y;

    }

    public void setY(int y) {

        this.y = y;

    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeigth(int heigth) {
        this.heigth = heigth;
    }

    public void setSprite(BufferedImage sprite) {

        this.sprite = sprite;

        if (sprite != null) {

            this.width = sprite.getWidth();
            this.heigth = sprite.getHeight();

        }

    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setDirection(int direction) {
        this.direction = direction;
    }

    public int getWidth() {
        return width;
    }

    public int getHeigth() {
        return heigth;
    }

    public BufferedImage getSprite() {
        return sprite;
    }

    public boolean isActive() {
        return active;
    }

    public int getDirection() {
        return direction;
    }

}