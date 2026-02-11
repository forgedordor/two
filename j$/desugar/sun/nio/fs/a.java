package j$.desugar.sun.nio.fs;

import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes9.dex */
public final class a {
    public HashSet a;
    public HashMap b;
    public boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Object obj, String str) {
        this.b.put(str, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b(String str) {
        return this.c || this.a.contains(str);
    }
}
