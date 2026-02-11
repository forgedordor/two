package defpackage;

import android.content.res.Resources;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.view.View;
import android.widget.ImageView;
import com.google.android.apps.messaging.R;
import com.google.android.libraries.compose.ui.views.recycler.reactive.ReactiveGridLayoutManager;
import com.google.android.material.tabs.TabLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpao extends dozd {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/sticker/ui/screen/StickerScreen");
    public fdjx aB;
    public fdjx aC;
    public dqav aD;
    public dpaw aE;
    public doyo aF;
    public doam aG;
    public volatile int aH;
    public doco ag;
    public GridLayoutManager b;
    private final dpxe bb;
    private GridLayoutManager bc;
    private docn bd;
    private final AtomicBoolean be;
    private final AtomicBoolean bf;
    private fdkf bg;
    private fdkf bh;
    private final fdap bi;
    private final dozp bj;
    public dpaz c;
    public GridLayoutManager d;
    public dpav e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpao() {
        super(new docs(dozm.a), new doze(false, false, 2047));
        this.bb = dpxe.f;
        this.be = new AtomicBoolean();
        this.bf = new AtomicBoolean();
        this.aH = 1;
        this.bi = new fdap() { // from class: dozg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dpgl dpglVar;
                View view = (View) obj;
                view.getClass();
                dpao dpaoVar = this.a;
                if (dpaoVar.aX != null && (dpglVar = dpaoVar.bM().k) != null) {
                    dpao.bl(dpglVar, view);
                }
                return fctx.a;
            }
        };
        this.bj = new dozp(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final Object bV(boolean z, fcxy fcxyVar) {
        fdkf fdkfVar;
        fdkf fdkfVar2 = null;
        if (z || (fdkfVar = this.bh) == null || fdkfVar.x()) {
            fdkf fdkfVar3 = this.bh;
            if (fdkfVar3 != null && fdkfVar3.v()) {
                fdkf fdkfVar4 = this.bh;
                if (fdkfVar4 == null) {
                    fdbq.c("_favoritePacksDeferred");
                    fdkfVar4 = null;
                }
                fdkfVar4.t(null);
            }
            this.bh = fdil.c(bs(), null, new dozq(this, null), 3);
        }
        fdkf fdkfVar5 = this.bh;
        if (fdkfVar5 == null) {
            fdbq.c("_favoritePacksDeferred");
        } else {
            fdkfVar2 = fdkfVar5;
        }
        return fdkfVar2.c(fcxyVar);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0004: CHECK_CAST (doze) (wrap:dpim:0x0000: INVOKE (r0v0 dpao) VIRTUAL call: dpil.bC():dpim A[MD:():dpim (m), WRAPPED] (LINE:1)) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ doze bo(dpao dpaoVar) {
        return (doze) dpaoVar.bC();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ Object bw(dpao dpaoVar, fcxy fcxyVar) {
        return dpaoVar.bV(false, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ Object by(dpao dpaoVar, fcxy fcxyVar) {
        fdkf fdkfVar = dpaoVar.bg;
        fdkf fdkfVar2 = null;
        if (fdkfVar == null || fdkfVar.x()) {
            fdkf fdkfVar3 = dpaoVar.bg;
            if (fdkfVar3 != null && fdkfVar3.v()) {
                fdkf fdkfVar4 = dpaoVar.bg;
                if (fdkfVar4 == null) {
                    fdbq.c("_stickerPacksDeferred");
                    fdkfVar4 = null;
                }
                fdkfVar4.t(null);
            }
            dpaoVar.bg = fdil.c(dpaoVar.bs(), null, new dpan(dpaoVar, null), 3);
        }
        fdkf fdkfVar5 = dpaoVar.bg;
        if (fdkfVar5 == null) {
            fdbq.c("_stickerPacksDeferred");
        } else {
            fdkfVar2 = fdkfVar5;
        }
        return fdkfVar2.c(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void bz(TabLayout tabLayout, dozn doznVar) {
        tabLayout.getClass();
        doznVar.getClass();
        int iB = tabLayout.b();
        if (iB < 0) {
            return;
        }
        int i = 0;
        while (true) {
            eeve eeveVarD = tabLayout.d(i);
            if ((eeveVarD != null ? eeveVarD.a : null) == doznVar) {
                tabLayout.l(tabLayout.d(i));
                return;
            } else if (i == iB) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.docj, defpackage.ea
    public final void ap(View view, Bundle bundle) throws Resources.NotFoundException {
        view.getClass();
        super.ap(view, bundle);
        int dimensionPixelSize = A().getResources().getDimensionPixelSize(((doze) bC()).c);
        dqav dqavVarBp = bp();
        this.bc = dqavVarBp.a(new dqay(new dqbf(dimensionPixelSize)));
        doco docoVar = this.ag;
        if (docoVar == null) {
            fdbq.c("recentStickersAdapterFactory");
            docoVar = null;
        }
        fctc fctcVar = dofn.a;
        this.bd = docoVar.a(new dons(dofm.a(), ImageView.ScaleType.FIT_CENTER, ((doze) bC()).e), new doik(dpaa.a), new dpab(this), new dpac(this));
        dpaw dpawVar = this.aE;
        if (dpawVar == null) {
            fdbq.c("stickerPackAdapterFactory");
            dpawVar = null;
        }
        this.e = new dpav((dobl) dpawVar.a.b(), new fdap() { // from class: dozh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dpao dpaoVar = this.a;
                fdil.d(dpaoVar.bH(), null, null, new dpad(dpaoVar, (doyt) obj, null), 3);
                return fctx.a;
            }
        }, new dpae(this), new fdap() { // from class: dozi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                this.a.bx();
                return fctx.a;
            }
        }, new fdat() { // from class: dozj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj, Object obj2) {
                dpao dpaoVar = this.a;
                fdil.d(dpaoVar.bH(), null, null, new dpaf(dpaoVar, (doyu) obj, (Boolean) obj2, null), 3);
                return fctx.a;
            }
        });
        dqav dqavVarBp2 = bp();
        final ReactiveGridLayoutManager reactiveGridLayoutManagerA = dqavVarBp2.a(new dqay(new dqbf(dimensionPixelSize)));
        dpav dpavVar = this.e;
        if (dpavVar == null) {
            fdbq.c("stickerPackAdapter");
            dpavVar = null;
        }
        reactiveGridLayoutManagerA.g = new dozo(dpavVar, new fdae() { // from class: dozk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return Integer.valueOf(((GridLayoutManager) reactiveGridLayoutManagerA).b);
            }
        });
        this.d = reactiveGridLayoutManagerA;
        this.b = bp().a(new dqay(new dqbg(A().getResources().getDimensionPixelSize(R.dimen.gifsticker_category_min_width), ((doze) bC()).a)));
        dpaz dpazVar = new dpaz(new fdap() { // from class: dozl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                doyu doyuVar = (doyu) obj;
                doyuVar.getClass();
                dpao dpaoVar = this.a;
                fdil.d(dpaoVar.bH(), null, null, new dozt(dpaoVar, doyuVar, null), 3);
                return fctx.a;
            }
        });
        this.c = dpazVar;
        dpazVar.F(this.bi);
        ((doyn) bn()).a.j(new dozw(this));
        if (((doze) bC()).d) {
            TabLayout tabLayout = this.ao;
            tabLayout.getClass();
            tabLayout.w();
            eeve eeveVarE = tabLayout.e();
            eeveVarE.h(R.string.sticker_tab_recents);
            eeveVarE.g(R.drawable.quantum_gm_ic_schedule_vd_theme_24);
            eeveVarE.a = dozn.a;
            tabLayout.g(eeveVarE);
            eeve eeveVarE2 = tabLayout.e();
            eeveVarE2.h(R.string.sticker_tab_favorites);
            eeveVarE2.g(R.drawable.quantum_gm_ic_favorite_vd_theme_24);
            eeveVarE2.a = dozn.b;
            tabLayout.g(eeveVarE2);
            eeve eeveVarE3 = tabLayout.e();
            eeveVarE3.h(R.string.sticker_tab_all_packs);
            eeveVarE3.g(R.drawable.quantum_gm_ic_sticker_vd_theme_24);
            eeveVarE3.a = dozn.c;
            tabLayout.g(eeveVarE3);
            tabLayout.f(this.bj);
            if (bJ()) {
                tabLayout.y();
            }
        }
        fdil.d(lvk.a(Q()), null, null, new dozz(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method dozd.bm()V */
    public final doam bm() {
        doam doamVar = this.aG;
        if (doamVar != null) {
            return doamVar;
        }
        fdbq.c("tenorApi");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final doyo bn() {
        doyo doyoVar = this.aF;
        if (doyoVar != null) {
            return doyoVar;
        }
        fdbq.c("stickerPacksApi");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dqav bp() {
        dqav dqavVar = this.aD;
        if (dqavVar != null) {
            return dqavVar;
        }
        fdbq.c("gridLayoutManagerFactory");
        return null;
    }

    /* JADX DEBUG: Class process forced to load method for inline: dndw.a(java.util.List, java.util.List, int, fdat, fdat, int):java.util.List */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object bq(List list, fcxy fcxyVar) throws Throwable {
        dozr dozrVar;
        Object next;
        if (fcxyVar instanceof dozr) {
            dozrVar = (dozr) fcxyVar;
            int i = dozrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dozrVar.c = i - Integer.MIN_VALUE;
            } else {
                dozrVar = new dozr(this, fcxyVar);
            }
        }
        Object obj = dozrVar.a;
        Object obj2 = fcyl.a;
        int i2 = dozrVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            docn docnVar = this.bd;
            GridLayoutManager gridLayoutManager = null;
            if (docnVar == null) {
                fdbq.c("recentStickersAdapter");
                docnVar = null;
            }
            List list2 = docnVar.f;
            ArrayList arrayList = new ArrayList(fcva.p(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                dobg dobgVar = (dobg) it.next();
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    if (fdbq.f((dobg) next, dobgVar)) {
                        break;
                    }
                }
                dobg dobgVar2 = (dobg) next;
                if (dobgVar2 == null) {
                    dobgVar.d = dngp.a(new dobh(new dohu(new dozs(this, dobgVar, null))));
                } else {
                    dobgVar = dobgVar2;
                }
                arrayList.add(dobgVar);
            }
            List listA = dndw.a(list2, arrayList, 0, null, null, 60);
            docnVar.f = arrayList;
            GridLayoutManager gridLayoutManager2 = this.bc;
            if (gridLayoutManager2 == null) {
                fdbq.c("recentStickersLayoutManager");
            } else {
                gridLayoutManager = gridLayoutManager2;
            }
            dndw.b(listA, gridLayoutManager.b * 6, docnVar);
            if (this.aH == 2) {
                if (((doze) bC()).d) {
                    dozrVar.c = 1;
                    if (br(dozrVar) == obj2) {
                        return obj2;
                    }
                }
            }
            this.aH = 3;
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        bx();
        this.aH = 3;
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c A[Catch: Exception -> 0x002b, TryCatch #1 {Exception -> 0x002b, blocks: (B:12:0x0027, B:28:0x0064, B:30:0x006c, B:32:0x0075), top: B:49:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075 A[Catch: Exception -> 0x002b, TRY_LEAVE, TryCatch #1 {Exception -> 0x002b, blocks: (B:12:0x0027, B:28:0x0064, B:30:0x006c, B:32:0x0075), top: B:49:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object br(fcxy fcxyVar) throws Exception {
        dpah dpahVar;
        Object obj;
        Exception e;
        Object obj2;
        if (fcxyVar instanceof dpah) {
            dpahVar = (dpah) fcxyVar;
            int i = dpahVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dpahVar.e = i - Integer.MIN_VALUE;
            } else {
                dpahVar = new dpah(this, fcxyVar);
            }
        }
        Object obj3 = dpahVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = dpahVar.e;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = dpahVar.b;
            obj2 = dpahVar.a;
            try {
                fctl.b(obj3);
                if (((Collection) obj3).isEmpty()) {
                    bz((TabLayout) obj, dozn.b);
                    return obj2;
                }
                bz((TabLayout) obj, dozn.c);
                return obj2;
            } catch (Exception e2) {
                e = e2;
                if (e instanceof RuntimeException) {
                }
                ((ekrd) ((ekrd) a.i()).g(e).h("com/google/android/libraries/compose/sticker/ui/screen/StickerScreen", "selectInitialCategory", 295, "StickerScreen.kt")).q("Unable to fetch favorite packs for initial tab.");
                bz((TabLayout) obj, dozn.c);
                return obj2;
            }
        }
        fctl.b(obj3);
        TabLayout tabLayout = this.ao;
        tabLayout.getClass();
        docn docnVar = this.bd;
        if (docnVar == null) {
            fdbq.c("recentStickersAdapter");
            docnVar = null;
        }
        if (!docnVar.f.isEmpty()) {
            bz(tabLayout, dozn.a);
            return tabLayout;
        }
        try {
            dpahVar.a = tabLayout;
            dpahVar.b = tabLayout;
            dpahVar.e = 1;
            Object objBw = bw(this, dpahVar);
            if (objBw == fcylVar) {
                return fcylVar;
            }
            obj = tabLayout;
            obj3 = objBw;
            obj2 = obj;
            if (((Collection) obj3).isEmpty()) {
            }
        } catch (Exception e3) {
            obj = tabLayout;
            e = e3;
            obj2 = obj;
            if ((e instanceof RuntimeException) && (!(e instanceof IOException) || !((doze) bC()).b)) {
                throw e;
            }
            ((ekrd) ((ekrd) a.i()).g(e).h("com/google/android/libraries/compose/sticker/ui/screen/StickerScreen", "selectInitialCategory", 295, "StickerScreen.kt")).q("Unable to fetch favorite packs for initial tab.");
            bz((TabLayout) obj, dozn.c);
            return obj2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdjx bs() {
        fdjx fdjxVar = this.aB;
        if (fdjxVar != null) {
            return fdjxVar;
        }
        fdbq.c("cpuBoundScope");
        return null;
    }

    /* JADX DEBUG: Class process forced to load method for inline: docj.bk(docj, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, android.view.View$OnClickListener, int):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bt(dozn doznVar) {
        int iOrdinal = doznVar.ordinal();
        docn docnVar = null;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                fdil.d(bH(), null, null, new dpak(this, null), 3);
                return;
            } else {
                if (iOrdinal != 2) {
                    throw new fctg();
                }
                fdil.d(bH(), null, null, new dpai(this, null), 3);
                return;
            }
        }
        docn docnVar2 = this.bd;
        if (docnVar2 == null) {
            fdbq.c("recentStickersAdapter");
            docnVar2 = null;
        }
        if (docnVar2.f.isEmpty()) {
            docj.bk(this, null, Integer.valueOf(R.string.sticker_empty_recents_message), null, Integer.valueOf(R.string.sticker_empty_state_show_all_packs_button), new View.OnClickListener() { // from class: dozf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TabLayout tabLayout = this.a.ao;
                    tabLayout.getClass();
                    dpao.bz(tabLayout, dozn.c);
                }
            }, 5);
            return;
        }
        GridLayoutManager gridLayoutManager = this.bc;
        if (gridLayoutManager == null) {
            fdbq.c("recentStickersLayoutManager");
            gridLayoutManager = null;
        }
        docn docnVar3 = this.bd;
        if (docnVar3 == null) {
            fdbq.c("recentStickersAdapter");
        } else {
            docnVar = docnVar3;
        }
        bi(gridLayoutManager, docnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bu() {
        docj.bk(this, null, null, this.bf.compareAndSet(false, true) ? Integer.valueOf(R.string.sticker_unable_to_show_packs_message) : null, null, null, 27);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bx() {
        fdil.d(bH(), null, null, new dpam(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.docj
    public final /* bridge */ /* synthetic */ void e(doav doavVar, String str) {
        doyt doytVar = (doyt) doavVar;
        bh(new dobg(doytVar.a, doytVar.b), str);
        fdjx fdjxVar = this.aC;
        if (fdjxVar == null) {
            fdbq.c("remoteIoScope");
            fdjxVar = null;
        }
        fdil.d(fdjxVar, null, null, new dpag(doytVar, this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.docj
    public final void f() {
        bn();
        if (ebve.e(A())) {
            fdil.d(bH(), null, null, new dpal(this, null), 3);
            return;
        }
        if (this.be.compareAndSet(false, true)) {
            docj.bk(this, null, null, Integer.valueOf(R.string.sticker_no_connection_message), null, null, 27);
        }
        if (((doze) bC()).d) {
            bc();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpil
    public final boolean gD() {
        dpav dpavVar = this.e;
        if (dpavVar == null) {
            fdbq.c("stickerPackAdapter");
            dpavVar = null;
        }
        dpavVar.getClass();
        vo voVar = this.aj;
        if (voVar == null || !fdbq.f(voVar, dpavVar)) {
            return false;
        }
        f();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpxo
    public final dpxe t() {
        return this.bb;
    }
}
