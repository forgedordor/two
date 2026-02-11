package defpackage;

import android.util.SparseArray;
import android.view.ViewGroup;
import com.google.android.apps.messaging.ui.mediaviewer.data.MediaViewerItem;
import j$.util.Optional;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class czlz extends gd {
    public ekgb h;
    private final SparseArray i;
    private final Optional j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public czlz(fr frVar, Optional optional) {
        super(frVar);
        this.i = new SparseArray();
        this.j = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v2, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gd
    public final ea b(int i) {
        int i2;
        ea eaVarH;
        SparseArray sparseArray = this.i;
        if (sparseArray.get(i) != null) {
            return (ea) sparseArray.get(i);
        }
        String strH = ((MediaViewerItem) this.h.get(i)).h();
        if (le.z(strH)) {
            this.j.get();
            i2 = i;
            eaVarH = czqd.k(((MediaViewerItem) this.h.get(i)).b(), 0, this.h.size(), i2, 0L, false);
        } else {
            i2 = i;
            eaVarH = czly.h(((MediaViewerItem) this.h.get(i2)).b(), strH, 1);
        }
        sparseArray.put(i2, eaVarH);
        return eaVarH;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pou
    public final void d(ViewGroup viewGroup, int i, Object obj) {
        ArrayList arrayList;
        this.i.remove(i);
        ea eaVar = (ea) obj;
        if (this.b == null) {
            this.b = new cg(this.a);
        }
        while (true) {
            arrayList = this.c;
            if (arrayList.size() > i) {
                break;
            } else {
                arrayList.add(null);
            }
        }
        arrayList.set(i, eaVar.aF() ? this.a.d(eaVar) : null);
        this.d.set(i, null);
        this.b.o(eaVar);
        if (eaVar.equals(this.e)) {
            this.e = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pou
    public final int j() {
        ekgb ekgbVar = this.h;
        if (ekgbVar != null) {
            return ekgbVar.size();
        }
        return 0;
    }
}
