package defpackage;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Size;
import com.google.android.spannedgridlayoutmanager.SpannedGridLayoutManager;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnai extends fcyz implements fdat {
    /* synthetic */ int a;
    final /* synthetic */ dnau b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnai(dnau dnauVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dnauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnai) c(Integer.valueOf(((Number) obj).intValue()), (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        dmyq dmypVar;
        fctl.b(obj);
        dnau dnauVar = this.b;
        int i = this.a;
        dmys dmysVarB = dnauVar.b();
        final RecyclerView recyclerView = dnauVar.b;
        dmyq dmyqVar = null;
        if (recyclerView == null) {
            fdbq.c("recyclerView");
            recyclerView = null;
        }
        recyclerView.getClass();
        dmyg dmygVar = dmysVarB.c;
        if (dmygVar == null) {
            dmypVar = dmyo.a;
        } else {
            if (i >= ((Number) dmysVarB.e.a()).intValue()) {
                dmygVar = null;
            }
            if (dmygVar != null) {
                dmypVar = new dmyp(dmygVar);
            }
        }
        dmysVarB.f = dmypVar;
        dmyq dmyqVar2 = dmysVarB.f;
        if (dmyqVar2 == null) {
            fdbq.c("gridState");
        } else {
            dmyqVar = dmyqVar2;
        }
        if (fdbq.f(dmyqVar, dmyo.a)) {
            int dimensionPixelSize = dmysVarB.a.getResources().getDimensionPixelSize(dmysVarB.d.c);
            if (!(recyclerView.o instanceof GridLayoutManager)) {
                dmysVarB.c().b(recyclerView);
                recyclerView.ao(dmysVarB.b.a(new dqay(new dqbf(dimensionPixelSize), new dqat() { // from class: dmyh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqat
                    public final int a(int i2, int i3, int i4) {
                        if (i3 == 1 || i3 == 6) {
                            return i4;
                        }
                        return 1;
                    }
                })));
                recyclerView.post(new Runnable() { // from class: dmyi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        recyclerView.requestLayout();
                    }
                });
            }
        } else {
            if (!(dmyqVar instanceof dmyp)) {
                throw new fctg();
            }
            final dmyg dmygVar2 = ((dmyp) dmyqVar).a;
            final boolean z = dmysVarB.d.j;
            if (!(recyclerView.o instanceof SpannedGridLayoutManager)) {
                recyclerView.ao(new SpannedGridLayoutManager(dmygVar2, z) { // from class: com.google.android.libraries.compose.cameragallery.ui.grid.CameraGalleryGridStateController$setUpSpannedGrid$1$1
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // com.google.android.spannedgridlayoutmanager.SpannedGridLayoutManager, defpackage.wb
                    public final boolean ae() {
                        return false;
                    }
                });
                dmysVarB.c().a(recyclerView);
                recyclerView.post(new Runnable() { // from class: dmyj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        recyclerView.requestLayout();
                    }
                });
            }
            dqai dqaiVarC = dmysVarB.c();
            dqaiVarC.getClass();
            int i2 = i - dqaiVarC.a;
            int i3 = i2 / 6;
            int i4 = i3 + i3;
            dmygVar2.b = new Size(i4, i4);
            int i5 = i2 / 2;
            dmygVar2.c = i5;
            dmygVar2.d = dmygVar2.a.a.a(i5);
            vo voVar = recyclerView.n;
            if (voVar != null) {
                voVar.p();
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dnai dnaiVar = new dnai(this.b, fcxyVar);
        dnaiVar.a = ((Number) obj).intValue();
        return dnaiVar;
    }
}
