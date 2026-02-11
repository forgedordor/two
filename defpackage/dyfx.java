package defpackage;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.apps.messaging.R;
import com.google.android.libraries.onegoogle.accountmenu.cards.DynamicCardRootView;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dyfx extends vo implements dyhl {
    public ekgb d;
    private final Context e;
    private final dyau f;
    private final lvv g;
    private final dyqd h;
    private final dyyb i;
    private final dyhm j;
    private final lvz k;
    private final int l;
    private lvj m;
    private ekgb n;
    public final my a = new my(Integer.class, new dyft(this));
    private final dyay o = new dyfv(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyfx(Context context, final dyau dyauVar, lvv lvvVar, dyqd dyqdVar, dyyb dyybVar, int i) {
        this.e = context;
        this.j = new dyhm(dymv.b(context), dybw.l(context) + i);
        this.f = dyauVar;
        this.g = lvvVar;
        int i2 = ekgb.d;
        ekgb ekgbVar = ekoe.a;
        this.d = ekgbVar;
        this.h = dyqdVar;
        this.i = dyybVar;
        this.n = ekgbVar;
        this.l = i;
        this.k = new lvz() { // from class: dyfs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.lvz
            public final void a(Object obj) {
                ekgb ekgbVar2 = (ekgb) obj;
                ekgbVar2.getClass();
                dyfx dyfxVar = this.a;
                dyfxVar.d = ekgbVar2;
                dyfxVar.F(dyauVar.a());
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    private final void H(ekgb ekgbVar) {
        for (int i = 0; i < ((ekoe) ekgbVar).c; i++) {
            ((dyfk) ekgbVar.get(i)).c(this.m);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final void F(Object obj) {
        ekfw ekfwVar = new ekfw();
        ekgb ekgbVar = this.d;
        int size = ekgbVar.size();
        for (int i = 0; i < size; i++) {
            dyfk dyfkVarA = ((dyfd) ekgbVar.get(i)).a().a(obj);
            if (dyfkVarA != null) {
                dyfkVarA.h = this.h;
                dyfkVarA.g();
                ekfwVar.h(dyfkVarA);
            }
        }
        ekgb ekgbVarG = ekfwVar.g();
        H(this.n);
        this.a.b();
        this.n = ekgbVarG;
        for (int i2 = 0; i2 < ((ekoe) ekgbVarG).c; i2++) {
            ((dyfk) ekgbVarG.get(i2)).b(this.m, new dyfw(this, i2));
        }
        p();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyhl
    public final int G(RecyclerView recyclerView, View view) {
        int iC = recyclerView.c(view);
        if (iC == -1) {
            return 1;
        }
        my myVar = this.a;
        ejwi ejwiVarL = l(((Integer) myVar.a(iC)).intValue());
        if (ejwiVarL.f() == dygk.ALWAYS_HIDE_DIVIDER_CARD || ejwiVarL.f() == dygk.COMMON_ACTION_CARD) {
            return 1;
        }
        if (iC <= 0 || !ejwiVarL.equals(l(((Integer) myVar.a(iC - 1)).intValue())) || !ejwiVarL.g()) {
            return 2;
        }
        int iOrdinal = ((dygk) ejwiVarL.c()).ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return 1;
        }
        if (iOrdinal == 3) {
            return 3;
        }
        throw new RuntimeException(null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vo
    public final int a() {
        return this.a.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vo
    public final int dF(int i) {
        int i2;
        dyfk dyfkVar = (dyfk) this.n.get(((Integer) this.a.a(i)).intValue());
        if (dyfkVar instanceof dyfe) {
            i2 = 4;
        } else if ((dyfkVar instanceof dygi) || (dyfkVar instanceof dygf)) {
            i2 = 2;
        } else if (dyfkVar instanceof dyer) {
            i2 = 3;
        } else {
            if (!(dyfkVar instanceof dygn)) {
                throw new IllegalArgumentException("Unsupported card type");
            }
            i2 = 1;
        }
        return i2 - 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // defpackage.vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ wv e(ViewGroup viewGroup, int i) {
        dyfr dyhiVar;
        int i2 = new int[]{1, 2, 3, 4}[i];
        int i3 = i2 - 1;
        if (i2 == 0) {
            throw null;
        }
        dyyb dyybVar = this.i;
        Context context = this.e;
        if (i3 == 0) {
            dyhiVar = new dyhi(viewGroup, context, dyybVar);
        } else if (i3 == 1) {
            dyhiVar = new dygg(viewGroup, context, dyybVar);
        } else if (i3 != 2) {
            if (i3 != 3) {
                throw new RuntimeException(null, null);
            }
            dyhiVar = new dyff(viewGroup, context, dyybVar);
        }
        int i4 = this.l;
        int[] iArr = ley.a;
        DynamicCardRootView dynamicCardRootView = dyhiVar.u;
        dynamicCardRootView.setPaddingRelative(dynamicCardRootView.getPaddingStart() + i4, dynamicCardRootView.getPaddingTop(), dynamicCardRootView.getPaddingEnd() + i4, dynamicCardRootView.getPaddingBottom());
        return dyhiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vo
    public final /* synthetic */ void g(wv wvVar, int i) {
        dyfr dyfrVar = (dyfr) wvVar;
        dyfrVar.H(this.m, (dyfk) this.n.get(((Integer) this.a.a(i)).intValue()));
        Integer num = (Integer) dyfrVar.a.getTag(R.id.og_card_highlight_id_tag);
        if (num != null) {
            num.intValue();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vo
    public final void gI(RecyclerView recyclerView) {
        recyclerView.v(this.j);
        this.m = fr.f(recyclerView);
        dyau dyauVar = this.f;
        dyay dyayVar = this.o;
        dyauVar.c(dyayVar);
        dyayVar.b(dyauVar.a());
        this.g.f(this.m, this.k);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vo
    public final void h(RecyclerView recyclerView) {
        this.f.d(this.o);
        recyclerView.ad(this.j);
        this.g.k(this.k);
        H(this.n);
        this.a.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vo
    public final /* bridge */ /* synthetic */ void k(wv wvVar) {
        ((dyfr) wvVar).E(this.m);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final ejwi l(int i) {
        dyfk dyfkVar = (dyfk) this.n.get(i);
        return dyfkVar instanceof dygn ? ((dygn) dyfkVar).x : ejud.a;
    }
}
