package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drxn {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Object a(String str, Object obj) {
        try {
            return Class.forName("com.google.android.libraries.inputmethod.staticflag.AllFlags").getDeclaredField(str).get(null);
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return obj;
        }
    }
}
