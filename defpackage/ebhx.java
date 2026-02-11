package defpackage;

import java.net.InetAddress;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class ebhx {
    public abstract int a();

    public abstract ebic b();

    public abstract InetAddress c();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String d() {
        return c().getHostAddress();
    }
}
