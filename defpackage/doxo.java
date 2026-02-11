package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.apps.messaging.R;
import j$.util.Optional;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class doxo extends doxb {
    public static final /* synthetic */ int ag = 0;
    public doyi a;
    private final dpxe ah;
    private final fctc ai;
    private final fctc aj;
    private final fctc ak;
    private final fctc al;
    private doxp am;
    public Optional b;
    public Optional c;
    public View d;
    public doxi e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public doxo() {
        super(Integer.valueOf(R.layout.shortcuts_screen));
        this.ah = dpxe.e;
        this.ai = fctd.a(new fdae() { // from class: doxe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                Optional optional = this.a.b;
                if (optional == null) {
                    fdbq.c("useUpdatedShortcutConfigurationOverride");
                    optional = null;
                }
                Boolean bool = (Boolean) fdct.a(optional, false);
                bool.booleanValue();
                return bool;
            }
        });
        this.aj = fctd.a(new fdae() { // from class: doxf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                Optional optional = this.a.c;
                if (optional == null) {
                    fdbq.c("useShortcutConfigurationFlow");
                    optional = null;
                }
                Boolean bool = (Boolean) fdct.a(optional, false);
                bool.booleanValue();
                return bool;
            }
        });
        this.ak = fctd.a(new fdae() { // from class: doxg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                doxo doxoVar = this.a;
                return fdvf.a(doxoVar.r().a((doxc) doxoVar.bC(), doxoVar.bj()));
            }
        });
        this.al = fctd.a(new fdae() { // from class: doxh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                doxo doxoVar = this.a;
                return doxoVar.r().a((doxc) doxoVar.bC(), doxoVar.bj());
            }
        });
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0004: CHECK_CAST (doxc) (wrap:dpim:0x0000: INVOKE (r0v0 doxo) VIRTUAL call: dpil.bC():dpim A[MD:():dpim (m), WRAPPED] (LINE:1)) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ doxc e(doxo doxoVar) {
        return (doxc) doxoVar.bC();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fduf aW() {
        return (fduf) this.ak.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpxo
    protected final void aZ(final dpgl dpglVar) {
        if (bJ()) {
            doyh doyhVarF = f();
            doyhVarF.l = new fdap() { // from class: doxd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    ImageView imageView = (ImageView) obj;
                    int i = doxo.ag;
                    imageView.getClass();
                    Drawable drawable = imageView.getDrawable();
                    gda gdaVar = dpglVar.a;
                    drawable.setTint(ijg.b(gdaVar.q));
                    imageView.getBackground().setTint(ijg.b(gdaVar.p));
                    return fctx.a;
                }
            };
            doyhVarF.p();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // defpackage.ea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ap(View view, Bundle bundle) {
        doxp doxpVar;
        Integer num;
        Object next;
        view.getClass();
        this.d = view;
        Bundle bundle2 = this.m;
        if (bundle2 != null) {
            Integer numValueOf = Integer.valueOf(bundle2.getInt("auto_launch_shortcut", -1));
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            doxpVar = numValueOf != null ? new doxp(numValueOf) : null;
        }
        this.am = doxpVar;
        if (doxpVar != null && (num = doxpVar.a) != null) {
            int iIntValue = num.intValue();
            Iterator it = ((doxc) bC()).a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((doxa) next).a == iIntValue) {
                        break;
                    }
                }
            }
            doxa doxaVar = (doxa) next;
            if (doxaVar == null) {
                throw new IllegalStateException(a.e(iIntValue, "Couldn't find a shortcut with label ", "."));
            }
            fdil.d(bH(), null, null, new doxn(this, doxaVar, null), 3);
        }
        this.e = new doxi((ViewGroup) view);
        Integer num2 = ((doxc) bC()).b;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            doxi doxiVar = this.e;
            if (doxiVar == null) {
                fdbq.c("views");
                doxiVar = null;
            }
            doxi doxiVar2 = this.e;
            if (doxiVar2 == null) {
                fdbq.c("views");
                doxiVar2 = null;
            }
            doxiVar.a.setBackground(ku.a(doxiVar2.a.getContext(), iIntValue2));
        }
        fdil.d(bH(), null, null, new doxm(this, null), 3);
        if (bJ()) {
            bS();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bh(RecyclerView recyclerView, Size size, doxc doxcVar) {
        doyh doyhVarF = f();
        size.getClass();
        if (doyhVarF.h) {
            doyhVarF.n = doxcVar;
            doyhVarF.i = fddu.f(fddu.g(size.getWidth() / doyhVarF.l(), fddu.g(doyhVarF.n.a.size(), 7)), 1);
        } else {
            doyhVarF.i = fddu.f(fddu.g(size.getWidth() / doyhVarF.l(), doyhVarF.m), 1);
        }
        int iMax = Math.max(1, size.getWidth() / doyhVarF.i);
        fdcz fdczVar = doyhVarF.j;
        fdeh[] fdehVarArr = doyh.a;
        fdczVar.d(fdehVarArr[0], Integer.valueOf(iMax));
        Math.ceil(doyhVarF.a() / doyhVarF.i);
        doyhVarF.k.d(fdehVarArr[1], Integer.valueOf(((Number) doyhVarF.q.a()).intValue()));
        int i = f().i;
        wb wbVar = recyclerView.o;
        GridLayoutManager gridLayoutManager = wbVar instanceof GridLayoutManager ? (GridLayoutManager) wbVar : null;
        if (gridLayoutManager == null || gridLayoutManager.b != i) {
            recyclerView.getContext();
            recyclerView.ao(new GridLayoutManager(i));
        }
        if (bj() || !fdbq.f(recyclerView.n, f())) {
            recyclerView.al(f());
        }
        bL();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean bj() {
        return ((Boolean) this.aj.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final doyh f() {
        if (!gC() || bj()) {
            doyh doyhVar = (doyh) this.al.a();
            doyhVar.getClass();
            return doyhVar;
        }
        Object objC = aW().c();
        objC.getClass();
        return (doyh) objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpil
    public final /* bridge */ /* synthetic */ void gB(dpim dpimVar) {
        super.gB((doxc) dpimVar);
        if (bj()) {
            return;
        }
        aW().f(r().a((doxc) bC(), bj()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpil
    public final boolean gC() {
        return ((Boolean) this.ai.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final doyi r() {
        doyi doyiVar = this.a;
        if (doyiVar != null) {
            return doyiVar;
        }
        fdbq.c("shortcutsAdapterFactory");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpvx
    public final dpvw s() {
        doxi doxiVar = this.e;
        if (doxiVar != null) {
            return dpvu.a(doxiVar.b);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpxo
    public final dpxe t() {
        return this.ah;
    }
}
