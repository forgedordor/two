package j$.nio.file;

/* loaded from: classes9.dex */
public final class Paths {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Path get(String str, String... strArr) {
        return FileSystems.getDefault().getPath(str, strArr);
    }
}
