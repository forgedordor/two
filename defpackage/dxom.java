package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxom implements dxns {
    final /* synthetic */ List a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxom(List list) {
        this.a = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxns
    public final int a(dxhe dxheVar) {
        dxheVar.getClass();
        if (this.a.contains(dxheVar.s())) {
            return 2;
        }
        return dxheVar.b() == 4 ? 4 : 5;
    }
}
