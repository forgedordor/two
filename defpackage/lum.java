package defpackage;

import java.util.HashMap;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lum implements lvh {
    private final luu[] a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lum(luu[] luuVarArr) {
        this.a = luuVarArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvh
    public final void gL(lvj lvjVar, lva lvaVar) {
        luu[] luuVarArr;
        new HashMap();
        int i = 0;
        while (true) {
            luuVarArr = this.a;
            if (i >= luuVarArr.length) {
                break;
            }
            luuVarArr[i].a();
            i++;
        }
        for (luu luuVar : luuVarArr) {
            luuVar.a();
        }
    }
}
