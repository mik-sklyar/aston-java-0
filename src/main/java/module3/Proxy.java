package module3;

import java.util.HashMap;
import java.util.Map;

// Image.java
interface Image {
    void display();
}

// RealImage.java
class RealImage implements Image {
    private final String imageUrl;
    private final String filename;

    public RealImage(String imageUrl, String filename) {
        this.imageUrl = imageUrl;
        this.filename = filename;
        loadImageFromURL();
    }

    private void loadImageFromURL() {
        //синхронная загрузка из сети
    }

    @Override
    public void display() {
        // отображаем реальное изображение
    }
}


// ImageProxy.java
class ImageProxy implements Image {
    // Статический кэш — общий для всех прокси
    private static final Map<String, RealImage> cache = new HashMap<>();
    private final String imageUrl;
    private final String filename;

    public ImageProxy(String imageUrl, String filename) {
        this.imageUrl = imageUrl;
        this.filename = filename;
    }

    // Очистка кэша
    public static void clearCache() {
        cache.clear();
    }

    @Override
    public void display() {
        RealImage realImage;

        if (cache.containsKey(filename)) {
            realImage = cache.get(filename);
        } else {
            realImage = new RealImage(imageUrl, filename);
            cache.put(filename, realImage);
        }
        realImage.display();
    }
}

class _AppProxy {
    public static void main(String[] args) {
        // Прокси для изображений по сети
        Image img1 = new ImageProxy("https://example.com/images/cat.jpg", "cat.jpg");
        img1.display(); //загрузка
        img1.display(); //из кэша
        ImageProxy.clearCache();
        img1.display(); //снова загрузка
    }
}