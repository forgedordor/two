package defpackage;

import java.util.Comparator;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekig extends ekgo {
    private static final long serialVersionUID = 0;
    private final Comparator a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekig(ekih ekihVar) {
        super(ekihVar);
        this.a = ekihVar.comparator();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekgo
    public final /* bridge */ /* synthetic */ ekgi a(int i) {
        return new ekif(this.a);
    }
}
