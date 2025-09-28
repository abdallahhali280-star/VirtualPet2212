public class Image {
    //Temporary don't trust
    String imageID;

    public Image(String imageID) {
        this.imageID = imageID;
    }

    @Override
    public String toString() {
        return "Image[" + imageID + "]";
    }
}