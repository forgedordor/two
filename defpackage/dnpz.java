package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.apps.messaging.R;
import com.google.android.material.tabs.TabLayout;
import defpackage.dnpz;
import defpackage.ws;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnpz extends dnqb {
    public static final /* synthetic */ int ar = 0;
    private static final ekrg as = ekrg.c("com/google/android/libraries/compose/emoji/ui/screen/EmojiScreen");
    public dnkh a;
    public dnqr ag;
    public ejwi ah;
    public dnsk ai;
    public dner aj;
    public dneq ak;
    public dnky al;
    public fdkf am;
    public GridLayoutManager an;
    public int ao;
    public final fdap ap;
    public dnph aq;
    private final dpxe at;
    private dpyb au;
    private final fctc av;
    private final fctc aw;
    private final dnpk ax;
    private final dnpo ay;
    public fdjx b;
    public dnth c;
    public dnqy d;
    public dnqz e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnpz() {
        super(new dnov(null, null, 255));
        this.at = dpxe.b;
        this.av = fctd.a(new fdae() { // from class: dnpe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return Integer.valueOf(this.a.B().getDimensionPixelSize(R.dimen.emoji_tab_height));
            }
        });
        this.aw = fctd.a(new fdae() { // from class: dnpf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return new dnpn(this.a);
            }
        });
        this.ap = new fdap() { // from class: dnpg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Iterable iterable = (Iterable) obj;
                iterable.getClass();
                dnqy dnqyVarP = this.a.p();
                ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(new dnqs((dnmj) it.next(), 0));
                }
                dnqyVarP.r.d(dnqy.n[0], arrayList);
                return fctx.a;
            }
        };
        this.ax = new dnpk(this);
        this.ay = new dnpo(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ boolean bh(final dnpz dnpzVar) {
        return dnpzVar.bm(new fdae() { // from class: dnoz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return this.a.bP().a();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bk(boolean z) {
        dnph dnphVar = this.aq;
        dnph dnphVar2 = null;
        if (dnphVar == null) {
            fdbq.c("views");
            dnphVar = null;
        }
        RecyclerView recyclerView = dnphVar.a;
        int i = 0;
        if (z) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), ((Number) this.av.a()).intValue());
            recyclerView.y(this.ay);
        } else {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), 0);
            recyclerView.ah(this.ay);
            i = 8;
        }
        dnph dnphVar3 = this.aq;
        if (dnphVar3 == null) {
            fdbq.c("views");
        } else {
            dnphVar2 = dnphVar3;
        }
        dnphVar2.b.setVisibility(i);
        dnphVar2.c.setVisibility(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bl() {
        p().g = f();
        q().g = f();
        final int iF = fddu.f(p().h, 1);
        final Context contextZ = z();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(iF, this, contextZ) { // from class: com.google.android.libraries.compose.emoji.ui.screen.EmojiScreen$initGridLayoutManager$gridManager$1
            final /* synthetic */ dnpz J;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.support.v7.widget.LinearLayoutManager
            protected final int N(ws wsVar) {
                wsVar.getClass();
                return 1000;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.support.v7.widget.LinearLayoutManager, defpackage.wb
            public final boolean af() {
                return !this.J.r().isShowing();
            }
        };
        gridLayoutManager.g = new dnpp(this);
        this.an = gridLayoutManager;
        dnph dnphVar = this.aq;
        if (dnphVar == null) {
            fdbq.c("views");
            dnphVar = null;
        }
        GridLayoutManager gridLayoutManager2 = this.an;
        if (gridLayoutManager2 == null) {
            fdbq.c("layoutManager");
            gridLayoutManager2 = null;
        }
        dnphVar.a.ao(gridLayoutManager2);
        dnph dnphVar2 = this.aq;
        if (dnphVar2 == null) {
            fdbq.c("views");
            dnphVar2 = null;
        }
        dphw.f(dnphVar2.a, R.id.proxy_screen_header);
        fdil.d(bH(), null, null, new dnpw(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean bm(fdae fdaeVar) {
        dnqr dnqrVar;
        return (this.aZ == null || fdaeVar.invoke() == dpuv.b || (dnqrVar = this.ag) == null || !fdbq.f(dnqrVar, p())) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void bn(TabLayout tabLayout, String str, Drawable drawable) {
        eeve eeveVarE = tabLayout.e();
        eeveVarE.d(str);
        eeveVarE.e(drawable);
        View childAt = eeveVarE.i.getChildAt(0);
        childAt.getClass();
        ImageView imageView = (ImageView) childAt;
        imageView.setImageTintList(kxj.d(imageView.getContext(), R.color.selectable_action_selector));
        tabLayout.g(eeveVarE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bo(TabLayout tabLayout) {
        fdil.d(bH(), null, null, new dnpy(this, tabLayout, null), 3);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0004: CHECK_CAST (dnov) (wrap:dpim:0x0000: INVOKE (r0v0 dnpz) VIRTUAL call: dpil.bC():dpim A[MD:():dpim (m), WRAPPED] (LINE:1)) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ dnov e(dnpz dnpzVar) {
        return (dnov) dnpzVar.bC();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method dnqb.a()V */
    public final dneq a() {
        dneq dneqVar = this.ak;
        if (dneqVar != null) {
            return dneqVar;
        }
        fdbq.c("emojiUsageProcessor");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpxs
    public final dpyb aV() {
        dpyb dpybVar = this.au;
        if (dpybVar != null) {
            return dpybVar;
        }
        ejwi ejwiVar = this.ah;
        if (ejwiVar != null) {
            final dnpj dnpjVar = new dnpj(this);
            this.au = (dpyb) ((ejwt) ejwiVar.b(new ejvr() { // from class: dnpc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    int i = dnpz.ar;
                    return dnpjVar.invoke(obj);
                }
            })).a;
        }
        return this.au;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object aW(fcxy fcxyVar) throws Throwable {
        dnpi dnpiVar;
        List<dnkg> list;
        dnph dnphVar;
        dnph dnphVar2;
        dnph dnphVar3;
        dnph dnphVar4;
        dnph dnphVar5;
        dnph dnphVar6;
        if (fcxyVar instanceof dnpi) {
            dnpiVar = (dnpi) fcxyVar;
            int i = dnpiVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnpiVar.d = i - Integer.MIN_VALUE;
            } else {
                dnpiVar = new dnpi(this, fcxyVar);
            }
        }
        Object objC = dnpiVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dnpiVar.d;
        dnph dnphVar7 = null;
        if (i2 == 0) {
            fctl.b(objC);
            fdkf fdkfVar = this.am;
            if (fdkfVar == null) {
                fdbq.c("emojiCategories");
                fdkfVar = null;
            }
            dnpiVar.d = 1;
            objC = fdkfVar.c(dnpiVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = dnpiVar.a;
            fctl.b(objC);
            list = obj;
            Context contextA = A();
            dnphVar = this.aq;
            if (dnphVar == null) {
                fdbq.c("views");
                dnphVar = null;
            }
            dnphVar.c.f(this.ax);
            dnphVar2 = this.aq;
            if (dnphVar2 == null) {
                fdbq.c("views");
                dnphVar2 = null;
            }
            dphw.f(dnphVar2.c, R.id.proxy_screen_tabs);
            dnphVar3 = this.aq;
            if (dnphVar3 == null) {
                fdbq.c("views");
                dnphVar3 = null;
            }
            String strY = Y(R.string.emoji_standard_category_recent);
            strY.getClass();
            bn(dnphVar3.c, strY, ku.a(contextA, R.drawable.ic_emoji_standard_category_recent));
            for (dnkg dnkgVar : list) {
                dnph dnphVar8 = this.aq;
                if (dnphVar8 == null) {
                    fdbq.c("views");
                    dnphVar8 = null;
                }
                String strY2 = Y(dnot.a(dnkgVar).a);
                strY2.getClass();
                bn(dnphVar8.c, strY2, ku.a(contextA, dnot.a(dnkgVar).b));
            }
            dnphVar4 = this.aq;
            if (dnphVar4 == null) {
                fdbq.c("views");
                dnphVar4 = null;
            }
            bo(dnphVar4.c);
            bc(p().I(0).a());
            dnphVar5 = this.aq;
            if (dnphVar5 == null) {
                fdbq.c("views");
                dnphVar5 = null;
            }
            dnphVar5.a.aK();
            dnphVar6 = this.aq;
            if (dnphVar6 != null) {
                fdbq.c("views");
            } else {
                dnphVar7 = dnphVar6;
            }
            dnphVar7.a.y(this.ay);
            bd(p());
            return fctx.a;
        }
        fctl.b(objC);
        List list2 = (List) objC;
        dnqy dnqyVarP = p();
        dnpiVar.a = list2;
        dnpiVar.d = 2;
        if (dnqyVarP.Q(list2, dnpiVar) != fcylVar) {
            list = list2;
            Context contextA2 = A();
            dnphVar = this.aq;
            if (dnphVar == null) {
            }
            dnphVar.c.f(this.ax);
            dnphVar2 = this.aq;
            if (dnphVar2 == null) {
            }
            dphw.f(dnphVar2.c, R.id.proxy_screen_tabs);
            dnphVar3 = this.aq;
            if (dnphVar3 == null) {
            }
            String strY3 = Y(R.string.emoji_standard_category_recent);
            strY3.getClass();
            bn(dnphVar3.c, strY3, ku.a(contextA2, R.drawable.ic_emoji_standard_category_recent));
            while (r0.hasNext()) {
            }
            dnphVar4 = this.aq;
            if (dnphVar4 == null) {
            }
            bo(dnphVar4.c);
            bc(p().I(0).a());
            dnphVar5 = this.aq;
            if (dnphVar5 == null) {
            }
            dnphVar5.a.aK();
            dnphVar6 = this.aq;
            if (dnphVar6 != null) {
            }
            dnphVar7.a.y(this.ay);
            bd(p());
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aY(int i) {
        int iO = p().O(i);
        GridLayoutManager gridLayoutManager = this.an;
        if (gridLayoutManager == null) {
            fdbq.c("layoutManager");
            gridLayoutManager = null;
        }
        gridLayoutManager.ab(iO, 0);
        if (i > 0) {
            bP().b(false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpxo
    protected final void aZ(dpgl dpglVar) {
        ((ekrd) as.e().h("com/google/android/libraries/compose/emoji/ui/screen/EmojiScreen", "applyHugoColors", 121, "EmojiScreen.kt")).t("Applying HugoColors: %s", dpglVar);
        dnph dnphVar = this.aq;
        if (dnphVar == null) {
            fdbq.c("views");
            dnphVar = null;
        }
        ColorStateList colorStateList = dpglVar.i;
        TabLayout tabLayout = dnphVar.c;
        tabLayout.r(colorStateList);
        tabLayout.setBackgroundColor(dpglVar.d);
        dnphVar.d.setImageTintList(dpglVar.o);
        dnphVar.e.setBackgroundColor(dpglVar.n);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final void ap(View view, Bundle bundle) {
        view.getClass();
        p().K((dnov) bC());
        q().K((dnov) bC());
        this.aq = new dnph((ViewGroup) view);
        bS();
        bl();
        dnph dnphVar = this.aq;
        dnph dnphVar2 = null;
        if (dnphVar == null) {
            fdbq.c("views");
            dnphVar = null;
        }
        dnphVar.a.al(p());
        dnph dnphVar3 = this.aq;
        if (dnphVar3 == null) {
            fdbq.c("views");
            dnphVar3 = null;
        }
        dnphVar3.d.setVisibility(true != ((dnov) bC()).f ? 8 : 0);
        dnph dnphVar4 = this.aq;
        if (dnphVar4 == null) {
            fdbq.c("views");
        } else {
            dnphVar2 = dnphVar4;
        }
        dnphVar2.d.setOnClickListener(bA().a("EmojiScreen.backspace#onClick", new View.OnClickListener() { // from class: dnpb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                new dnpl(((dnhl) this.a.f().a.bG().invoke()).a).invoke();
            }
        }));
        bA().d("EmojiScreen#onViewCreated", new fdae() { // from class: dnpa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                dnpz dnpzVar = this.a;
                return fdil.d(dnpzVar.bH(), null, null, new dnpu(dnpzVar, null), 3);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dnky b() {
        dnky dnkyVar = this.al;
        if (dnkyVar != null) {
            return dnkyVar;
        }
        fdbq.c("emojiPreferencesService");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bc(int i) {
        dnph dnphVar = this.aq;
        if (dnphVar == null) {
            fdbq.c("views");
            dnphVar = null;
        }
        eeve eeveVarD = dnphVar.c.d(i);
        if (eeveVarD != null) {
            this.ao = i;
            eeveVarD.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bd(dnqr dnqrVar) {
        dnph dnphVar = this.aq;
        if (dnphVar == null) {
            fdbq.c("views");
            dnphVar = null;
        }
        dnqr dnqrVar2 = this.ag;
        if (dnqrVar2 == null || !fdbq.f(dnqrVar, dnqrVar2)) {
            if (this.ag != null) {
                b().d(dnqrVar);
            }
            b().c(dnqrVar);
            this.ag = dnqrVar;
            if (dnqrVar == null) {
                fdbq.c("currentAdapter");
                dnqrVar = null;
            }
            dnphVar.a.al(dnqrVar);
            bk(bh(this));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpxo
    public final void bg() {
        if (this.aq != null) {
            bk(bh(this));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dnpn f() {
        return (dnpn) this.aw.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnqb, defpackage.dpil, defpackage.ea
    public final void g(Context context) {
        super.g(context);
        dner dnerVar = this.aj;
        if (dnerVar == null) {
            fdbq.c("emojiUsageProcessorFactory");
            dnerVar = null;
        }
        this.ak = dnerVar.a(new dnfv(29));
        bA().d("EmojiScreen#onAttach", new fdae() { // from class: dnox
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                dnpz dnpzVar = this.a;
                fdjx fdjxVar = dnpzVar.b;
                if (fdjxVar == null) {
                    fdbq.c("cpuBoundScope");
                    fdjxVar = null;
                }
                dnpzVar.am = fdil.c(fdjxVar, null, new dnpq(dnpzVar, null), 3);
                return Boolean.valueOf(dnpzVar.a().d());
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpil
    public final boolean gD() {
        boolean zIsShowing = r().isShowing();
        if (zIsShowing) {
            r().a();
        }
        return zIsShowing;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpxo
    public final void gx(final dpuv dpuvVar) {
        dpuvVar.getClass();
        if (this.aq != null) {
            bk(bm(new fdae() { // from class: dnpd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    int i = dnpz.ar;
                    return dpuvVar;
                }
            }));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final void i() {
        super.i();
        dnph dnphVar = this.aq;
        dnqr dnqrVar = null;
        if (dnphVar != null) {
            dnphVar.a.C();
            dnph dnphVar2 = this.aq;
            if (dnphVar2 == null) {
                fdbq.c("views");
                dnphVar2 = null;
            }
            dnphVar2.c.E.clear();
        }
        if (this.ag != null) {
            dnky dnkyVarB = b();
            dnqr dnqrVar2 = this.ag;
            if (dnqrVar2 == null) {
                fdbq.c("currentAdapter");
            } else {
                dnqrVar = dnqrVar2;
            }
            dnkyVarB.d(dnqrVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        dnph dnphVar = this.aq;
        if (dnphVar != null) {
            bo(dnphVar.c);
            bl();
        }
        if (this.c == null || !r().isShowing()) {
            return;
        }
        r().a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dnqy p() {
        dnqy dnqyVar = this.d;
        if (dnqyVar != null) {
            return dnqyVar;
        }
        fdbq.c("galleryAdapter");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dnqz q() {
        dnqz dnqzVar = this.e;
        if (dnqzVar != null) {
            return dnqzVar;
        }
        fdbq.c("searchAdapter");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dnth r() {
        dnth dnthVar = this.c;
        if (dnthVar != null) {
            return dnthVar;
        }
        fdbq.c("variantMenu");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpvx
    public final dpvw s() {
        dnph dnphVar = this.aq;
        if (dnphVar != null) {
            return dpvu.a(dnphVar.a);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpxo
    public final dpxe t() {
        return this.at;
    }
}
