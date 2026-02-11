package defpackage;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes.dex */
public class bm extends bh {
    public final ArrayList al = new ArrayList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void D() {
        r();
        ArrayList arrayList = this.al;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            bh bhVar = (bh) arrayList.get(i);
            if (bhVar instanceof bm) {
                ((bm) bhVar).D();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void F(bh bhVar) {
        this.al.remove(bhVar);
        bhVar.r = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bh
    public void i() {
        this.al.clear();
        super.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bh
    public final void j(ba baVar) {
        super.j(baVar);
        ArrayList arrayList = this.al;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((bh) arrayList.get(i)).j(baVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bh
    public final void o(int i, int i2) {
        super.o(i, i2);
        ArrayList arrayList = this.al;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((bh) arrayList.get(i3)).o(this.w + this.A, this.x + this.B);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bh
    public final void r() {
        super.r();
        ArrayList arrayList = this.al;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            bh bhVar = (bh) arrayList.get(i);
            bhVar.o(b(), c());
            if (!(bhVar instanceof bi)) {
                bhVar.r();
            }
        }
    }
}
