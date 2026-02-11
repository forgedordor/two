package defpackage;

import android.os.Looper;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class deop implements dcfa {
    public static final deop a = new deop(new deoo());
    private final Looper b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public deop(deoo deooVar) {
        this.b = deooVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dcfl a() {
        Looper looper = this.b;
        if (looper == null) {
            return dcfl.a;
        }
        dcfk dcfkVar = new dcfk();
        dcfkVar.b(looper);
        return dcfkVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return obj instanceof deop;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{getClass()});
    }
}
