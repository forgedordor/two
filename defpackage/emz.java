package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes.dex */
final class emz extends CancellationException {
    public final int a;
    public final deb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public emz(int i, deb debVar) {
        this.a = i;
        this.b = debVar;
    }
}
