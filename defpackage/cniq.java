package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cniq implements ehwh {
    public final cnik a;
    private final fdjx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cniq(fdjx fdjxVar, cnik cnikVar) {
        fdjxVar.getClass();
        cnikVar.getClass();
        this.b = fdjxVar;
        this.a = cnikVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehwh
    public final ListenableFuture a() {
        return auvw.c(this.b, fcyi.a, fdjz.a, new cnip(this, null));
    }
}
