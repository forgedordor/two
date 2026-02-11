package defpackage;

import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class ebhz {
    public static final ekgb g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        int i = ekgb.d;
        g = ekoe.a;
    }

    public abstract long a();

    public abstract ebhy b();

    public abstract ewmk c();

    public abstract Optional d();

    public abstract Optional e();

    public abstract List f();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean g() {
        return e().isPresent();
    }
}
