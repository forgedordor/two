package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxol implements dxns {
    final /* synthetic */ List a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxol(List list) {
        this.a = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxns
    public final int a(dxhe dxheVar) {
        dxheVar.getClass();
        if (this.a.contains(dxheVar.s())) {
            return 3;
        }
        if (dxheVar.b() == 5) {
            return 6;
        }
        return dxheVar.b();
    }
}
