package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dxjz {
    public abstract Exception a();

    public abstract Integer b();

    public abstract Map c();

    public abstract byte[] d();

    public abstract byte[] e();

    public abstract void f();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Throwable g() {
        return (a() != null || b() == null || b().intValue() == 200) ? a() : new dxka(b().intValue());
    }
}
