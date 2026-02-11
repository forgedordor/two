package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ehyx implements ehlj {
    private final fcsu a;
    private final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehyx(fcsu fcsuVar, boolean z) {
        this.a = fcsuVar;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehlj
    public final ListenableFuture a() {
        return this.b ? ((ehwx) this.a.b()).a() : eorv.a;
    }
}
