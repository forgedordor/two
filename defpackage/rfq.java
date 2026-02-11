package defpackage;

import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rfq implements rfh {
    private final rig a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rfq(rig rigVar) {
        this.a = rigVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rfh
    public final /* bridge */ /* synthetic */ rfi a(Object obj) {
        return new rfr((InputStream) obj, this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rfh
    public final Class b() {
        return InputStream.class;
    }
}
