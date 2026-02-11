package defpackage;

import android.content.Context;
import android.view.ViewTreeObserver;
import com.google.android.apps.messaging.R;
import com.google.android.libraries.onegoogle.account.disc.AccountParticleDisc;
import com.google.android.libraries.onegoogle.accountmenu.SelectedAccountDisc;
import com.google.android.libraries.onegoogle.accountmenu.features.education.db.EducationDatabase;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abzq implements abzm {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/gaia/autosignin/AutoSignInTooltipPresenterImpl");
    public final ea b;
    public final abzk c;
    public final fcsu d;
    public final fcsu e;
    private final fcsu f;
    private final fcsu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abzq(ea eaVar, abzk abzkVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4) {
        this.b = eaVar;
        this.c = abzkVar;
        this.f = fcsuVar;
        this.d = fcsuVar2;
        this.g = fcsuVar3;
        this.e = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abzm
    public final ViewTreeObserver.OnGlobalLayoutListener a() {
        return new abzp(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abzm
    public final void b() {
        ehbb ehbbVar = (ehbb) this.f.b();
        final fdap fdapVar = new fdap() { // from class: abzn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:127:0x0307  */
            /* JADX WARN: Type inference failed for: r8v11, types: [dymp] */
            @Override // defpackage.fdap
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj) {
                dymp dympVar;
                abyq abyqVar;
                dyyf dyyfVar;
                int i;
                ejxr ejxrVar;
                ejxr ejxrVar2;
                ekhx ekhxVar;
                Runnable runnable;
                abzf abzfVar = (abzf) obj;
                ekrw ekrwVarE = abzq.a.e();
                ekrwVarE.X(eksq.a, "BugleGaia");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/gaia/autosignin/AutoSignInTooltipPresenterImpl", "registerMixinCallbacks$lambda$1", 59, "AutoSignInTooltipPresenterImpl.kt")).t("[Auto sign-in] Auto sign-in state updated. New value: %s", abzfVar.name());
                if (abzfVar == abzf.b) {
                    abzq abzqVar = this.a;
                    ea eaVar = abzqVar.b;
                    ea eaVarH = eaVar.I().h("OgParticleDiscFragment");
                    boolean z = eaVarH instanceof abyf;
                    eg egVarG = eaVar.G();
                    if (z && egVarG != null && egVarG.P().a().a(lvb.e)) {
                        final abyr abyrVar = (abyr) abzqVar.d.b();
                        abys abysVar = new abys(egVarG.getString(R.string.auto_sign_in_education_detail), egVarG.getDrawable(R.drawable.product_logo_googleg_color_24));
                        abyf abyfVar = (abyf) eaVarH;
                        abyfVar.getClass();
                        if (!abyrVar.d) {
                            eg egVarFg = abyfVar.fg();
                            SelectedAccountDisc selectedAccountDisc = (SelectedAccountDisc) egVarFg.findViewById(R.id.selected_account_disc);
                            if (selectedAccountDisc != null) {
                                abyr.a.p("show OneGoogle Education tooltip");
                                dydh dydhVar = abyfVar.a().f;
                                dydhVar.getClass();
                                dymf dymfVar = new dymf();
                                dymfVar.e = 1;
                                byte b = dymfVar.o;
                                dymfVar.f = 1;
                                dymfVar.o = (byte) (b | 3);
                                dymfVar.h = new ejxr() { // from class: dymn
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejxr
                                    public final Object get() {
                                        return true;
                                    }
                                };
                                dymfVar.g = new ejxr() { // from class: dymo
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejxr
                                    public final Object get() {
                                        return true;
                                    }
                                };
                                ekon ekonVar = ekon.a;
                                if (ekonVar == null) {
                                    throw new NullPointerException("Null highlightIds");
                                }
                                dymfVar.j = ekonVar;
                                dymfVar.k = true;
                                dymfVar.o = (byte) (dymfVar.o | 8);
                                dymfVar.r = new Object() { // from class: dymp
                                };
                                dymfVar.a(false);
                                dymfVar.b();
                                dymfVar.n = new Runnable() { // from class: dymq
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                    }
                                };
                                dymfVar.t = 15;
                                dydm dydmVar = (dydm) dydhVar;
                                dymfVar.a = dydmVar.c;
                                dymfVar.b = dydmVar.b;
                                dymfVar.l = abyrVar.b;
                                dymfVar.p = 1;
                                dymfVar.b();
                                dymfVar.a(true);
                                dymfVar.g = new ejxr() { // from class: abyo
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejxr
                                    public final Object get() {
                                        return false;
                                    }
                                };
                                dymfVar.s = new abyq(abysVar);
                                dxxk dxxkVar = dymfVar.a;
                                if (dxxkVar == null) {
                                    throw new IllegalStateException("Property \"accountConverter\" has not been set");
                                }
                                dyau dyauVar = dymfVar.b;
                                if (dyauVar == null) {
                                    throw new IllegalStateException("Property \"accountsModel\" has not been set");
                                }
                                dtah dtahVar = dymfVar.l;
                                if (dtahVar == null) {
                                    throw new IllegalStateException("Property \"vePrimitives\" has not been set");
                                }
                                ejwi ejwiVar = dymfVar.m;
                                dymfVar.d = new dyxl(dtahVar, dxxkVar, dyauVar, ejwiVar);
                                if (dymfVar.o != 15 || (dympVar = dymfVar.r) == null || (abyqVar = dymfVar.s) == null || (dyyfVar = dymfVar.d) == null || (i = dymfVar.t) == 0 || (ejxrVar = dymfVar.g) == null || (ejxrVar2 = dymfVar.h) == null || (ekhxVar = dymfVar.j) == null || dymfVar.p == 0 || (runnable = dymfVar.n) == null || dymfVar.q == 0) {
                                    StringBuilder sb = new StringBuilder();
                                    if (dymfVar.a == null) {
                                        sb.append(" accountConverter");
                                    }
                                    if (dymfVar.b == null) {
                                        sb.append(" accountsModel");
                                    }
                                    if (dymfVar.r == null) {
                                        sb.append(" shouldShowEducationAndHighlightChecker");
                                    }
                                    if (dymfVar.s == null) {
                                        sb.append(" callbacks");
                                    }
                                    if (dymfVar.d == null) {
                                        sb.append(" simpleVeLogger");
                                    }
                                    if (dymfVar.t == 0) {
                                        sb.append(" id");
                                    }
                                    if ((dymfVar.o & 1) == 0) {
                                        sb.append(" impressionCap");
                                    }
                                    if ((dymfVar.o & 2) == 0) {
                                        sb.append(" highlightImpressionCap");
                                    }
                                    if (dymfVar.g == null) {
                                        sb.append(" shouldConsumeEducation");
                                    }
                                    if (dymfVar.h == null) {
                                        sb.append(" shouldConsumeHighlight");
                                    }
                                    if ((dymfVar.o & 4) == 0) {
                                        sb.append(" withScrim");
                                    }
                                    if (dymfVar.j == null) {
                                        sb.append(" highlightIds");
                                    }
                                    if ((dymfVar.o & 8) == 0) {
                                        sb.append(" shouldClickAnchorOnInteraction");
                                    }
                                    if (dymfVar.p == 0) {
                                        sb.append(" a11yLevel");
                                    }
                                    if (dymfVar.l == null) {
                                        sb.append(" vePrimitives");
                                    }
                                    if (dymfVar.n == null) {
                                        sb.append(" onEducationShown");
                                    }
                                    if (dymfVar.q == 0) {
                                        sb.append(" placement");
                                    }
                                    throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                                }
                                dymm dymmVar = new dymm(new dymg(dxxkVar, dyauVar, dymfVar.c, dympVar, abyqVar, dyyfVar, i, dymfVar.e, dymfVar.f, ejxrVar, ejxrVar2, dymfVar.i, ekhxVar, dymfVar.k, dtahVar, ejwiVar, runnable));
                                dyky dykyVar = (dyky) ((ejxr) abyrVar.c.b()).get();
                                dykyVar.c.h(dymmVar);
                                dykyVar.e = new dykx() { // from class: abyp
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.dykx
                                    public final void a() {
                                        abyrVar.d = false;
                                    }
                                };
                                EducationDatabase educationDatabase = dykyVar.d;
                                if (educationDatabase == null) {
                                    Context context = dykyVar.a;
                                    Executor executor = dykyVar.b;
                                    if (dylm.a == null) {
                                        synchronized (EducationDatabase.class) {
                                            if (dylm.a == null) {
                                                dylm.a = EducationDatabase.x(context, executor);
                                            }
                                        }
                                    }
                                    educationDatabase = dylm.a;
                                }
                                final dyll dyllVar = new dyll(dykyVar.a, educationDatabase, dykyVar.b, dykyVar.e, dykyVar.c.g());
                                final int iD = dymmVar.d();
                                dyllVar.f.execute(new Runnable() { // from class: dyla
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        final String strA = exbr.a(iD);
                                        ((Integer) phx.b(((dymd) dyllVar.e).a, false, true, new fdap() { // from class: dylw
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdap
                                            public final Object invoke(Object obj2) {
                                                pgz pgzVar = (pgz) obj2;
                                                phi phiVarA = pgzVar.a("UPDATE educationstate  SET enabled = ? WHERE name = ?");
                                                String str = strA;
                                                try {
                                                    phiVarA.e(1, 1L);
                                                    phiVarA.g(2, str);
                                                    phiVarA.j();
                                                    return Integer.valueOf(pic.a(pgzVar));
                                                } finally {
                                                    phiVarA.close();
                                                }
                                            }
                                        })).intValue();
                                    }
                                });
                                fr frVarJ = abyfVar.J();
                                AccountParticleDisc accountParticleDisc = selectedAccountDisc.c;
                                ejud ejudVar = ejud.a;
                                if (dzdg.a(selectedAccountDisc)) {
                                    dyllVar.b(egVarFg, frVarJ, selectedAccountDisc);
                                } else {
                                    accountParticleDisc.getViewTreeObserver().addOnGlobalLayoutListener(new dyli(dyllVar, selectedAccountDisc, accountParticleDisc, egVarFg, frVarJ, ejudVar));
                                }
                                abyrVar.d = true;
                                abzk abzkVar = abzqVar.c;
                                auvh.h(auvw.c(abzkVar.c, fcyi.a, fdjz.a, new abzi(abzkVar, null)));
                                ((ains) ((abzl) abzqVar.e.b()).a.b()).c("Bugle.UI.GAIA.AutoSignIn.NewUserTooltipShown");
                            } else {
                                abyr.a.r("trying to open Education when APD is null");
                                abzqVar.c.f = false;
                                ekrw ekrwVarE2 = abzq.a.e();
                                ekrwVarE2.X(eksq.a, "BugleGaia");
                                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/gaia/autosignin/AutoSignInTooltipPresenterImpl", "registerMixinCallbacks$lambda$1", 93, "AutoSignInTooltipPresenterImpl.kt")).q("[Auto sign-in] Tooltip not successfully shown. Notifying state change");
                                abzqVar.c();
                            }
                        }
                    } else {
                        abzqVar.c.f = false;
                        ekrw ekrwVarE22 = abzq.a.e();
                        ekrwVarE22.X(eksq.a, "BugleGaia");
                        ((ekrd) ekrwVarE22.h("com/google/android/apps/messaging/gaia/autosignin/AutoSignInTooltipPresenterImpl", "registerMixinCallbacks$lambda$1", 93, "AutoSignInTooltipPresenterImpl.kt")).q("[Auto sign-in] Tooltip not successfully shown. Notifying state change");
                        abzqVar.c();
                    }
                }
                return fctx.a;
            }
        };
        ehbbVar.g(R.id.auto_sign_in_local_subscription, this.c.g, new ehay() { // from class: abzo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ehay
            public final /* synthetic */ void a(Throwable th) {
                ehax.a(th);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ehay
            public final void b(Object obj) {
                fdapVar.invoke(obj);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        ((egzh) this.g.b()).a(eijx.e(null), abzk.b);
    }
}
