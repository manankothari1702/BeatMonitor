package com.mint.beatmonitor.utils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/mint/beatmonitor/utils/ImageUtils;", "", "()V", "PHOTOS_DIR", "", "compressToFile", "", "jpegBytes", "", "rotationDegrees", "", "outFile", "Ljava/io/File;", "deletePhoto", "", "path", "photosDir", "context", "Landroid/content/Context;", "app_debug"})
public final class ImageUtils {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PHOTOS_DIR = "checkin_photos";
    @org.jetbrains.annotations.NotNull()
    public static final com.mint.beatmonitor.utils.ImageUtils INSTANCE = null;
    
    private ImageUtils() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.io.File photosDir(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    /**
     * Decode a captured JPEG, downscale to max [Constants.PHOTO_MAX_DIMENSION_PX]
     * on the longest side, apply the sensor rotation, and write it to [outFile]
     * as JPEG at [Constants.PHOTO_JPEG_QUALITY]. Returns false on any failure.
     */
    public final boolean compressToFile(@org.jetbrains.annotations.NotNull()
    byte[] jpegBytes, int rotationDegrees, @org.jetbrains.annotations.NotNull()
    java.io.File outFile) {
        return false;
    }
    
    public final void deletePhoto(@org.jetbrains.annotations.Nullable()
    java.lang.String path) {
    }
}