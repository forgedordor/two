package defpackage;

import android.util.Size;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class bmw {
    public abstract Size a();

    public abstract Size b();

    public abstract Size c();

    public abstract Map d();

    public abstract Map e();

    public abstract Map f();

    public abstract Map g();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Size h(int i) {
        return (Size) d().get(Integer.valueOf(i));
    }
}
