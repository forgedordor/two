package defpackage;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.SparseIntArray;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnpo extends wg {
    final /* synthetic */ dnpz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnpo(dnpz dnpzVar) {
        this.a = dnpzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    @Override // defpackage.wg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(RecyclerView recyclerView, int i, int i2) {
        dnpz dnpzVar = this.a;
        GridLayoutManager gridLayoutManager = dnpzVar.an;
        Integer num = null;
        if (gridLayoutManager == null) {
            fdbq.c("layoutManager");
            gridLayoutManager = null;
        }
        Integer numValueOf = Integer.valueOf(gridLayoutManager.L());
        int iIntValue = numValueOf.intValue();
        if (iIntValue != -1) {
            dnqy dnqyVarP = dnpzVar.p();
            int i3 = dnpzVar.ao;
            if (i3 > 0 || !dnqyVarP.R().isEmpty()) {
                SparseIntArray sparseIntArray = dnqyVarP.p;
                ejwl.v(sparseIntArray.indexOfKey(i3), sparseIntArray.size());
                int iO = dnqyVarP.O(i3);
                int i4 = i3 + 1;
                int iO2 = sparseIntArray.indexOfKey(i4) >= 0 ? dnqyVarP.O(i4) : (-1) + dnqyVarP.a();
                if (iO > iIntValue || iIntValue > iO2) {
                    num = numValueOf;
                }
            }
        }
        if (num != null) {
            dnpzVar.bc(dnpzVar.p().I(num.intValue()).a());
        }
    }
}
