package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.penpal.PenpalBotConversationId;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xfi implements xeg, vwg, dpyu {
    private final Optional A;
    private final xlm B;
    private final xfx C;
    private final fcsu D;
    private final fcsu E;
    private final fcsu F;
    private final fcsu G;
    private final ccyf H;
    private final boolean I;
    private final aisp J;
    private final fcsu K;
    private final fcsu L;
    private final fcsu M;
    private final fcsu N;
    private final fcsu O;
    private final fcsu P;
    private final fdpl Q;
    private final fduj R;
    private final fduf S;
    private dpzj T;
    private final fdvc U;
    private final fdap V;
    private dpyt W;
    private final fdpl X;
    private final fdvc Y;
    private final fdvc Z;
    private final fdpl aa;
    private final ahnz ab;
    public final fdjx c;
    public final fdjx d;
    public final fcsu e;
    public final Context f;
    public final ConversationId g;
    public final aqbh h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    public final cogw l;
    public final vuq m;
    public final aqkd n;
    public final arjw o;
    public final dnuy p;
    public final dnhl q;
    public fduf r;
    public fdkf s;
    public fdkf t;
    public AtomicBoolean u;
    public final aaft v;
    private final dnih x;
    private final fcsu y;
    private final fcsu z;
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl");
    private static final fdap w = new fdap() { // from class: xej
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            ekrg ekrgVar = xfi.a;
            ((Context) obj).getClass();
            return 0;
        }
    };
    public static final fctc b = fctd.a(new fdae() { // from class: xek
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            ekrg ekrgVar = xfi.a;
            return fcwm.d(dpxe.h, dpxe.g);
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xfi(fdjx fdjxVar, fdjx fdjxVar2, dnih dnihVar, dnhq dnhqVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, Optional optional, xlm xlmVar, xfx xfxVar, fcsu fcsuVar4, lwn lwnVar, @apnu fcsu fcsuVar5, @aoow fcsu fcsuVar6, fcsu fcsuVar7, Optional optional2, ccyf ccyfVar, boolean z, aisp aispVar, fcsu fcsuVar8, fcsu fcsuVar9, Context context, aaft aaftVar, ConversationId conversationId, aqbh aqbhVar, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, ahnz ahnzVar, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, fcsu fcsuVar16, fdpl fdplVar, fcsu fcsuVar17, fduj fdujVar, cogw cogwVar, vuq vuqVar, aqkd aqkdVar, arjw arjwVar, asgk asgkVar) {
        dpzj dpzbVar;
        dpzj dpzfVar;
        fdjxVar.getClass();
        fdjxVar2.getClass();
        dnihVar.getClass();
        dnhqVar.getClass();
        optional.getClass();
        xlmVar.getClass();
        xfxVar.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        aispVar.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        context.getClass();
        aaftVar.getClass();
        conversationId.getClass();
        aqbhVar.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        ahnzVar.getClass();
        fcsuVar13.getClass();
        fcsuVar14.getClass();
        fcsuVar15.getClass();
        fcsuVar16.getClass();
        cogwVar.getClass();
        asgkVar.getClass();
        this.c = fdjxVar;
        this.d = fdjxVar2;
        this.x = dnihVar;
        this.e = fcsuVar;
        this.y = fcsuVar2;
        this.z = fcsuVar3;
        this.A = optional;
        this.B = xlmVar;
        this.C = xfxVar;
        this.D = fcsuVar4;
        this.E = fcsuVar5;
        this.F = fcsuVar6;
        this.G = fcsuVar7;
        this.H = ccyfVar;
        this.I = z;
        this.J = aispVar;
        this.K = fcsuVar8;
        this.f = context;
        this.v = aaftVar;
        this.g = conversationId;
        this.h = aqbhVar;
        this.L = fcsuVar10;
        this.M = fcsuVar11;
        this.N = fcsuVar12;
        this.ab = ahnzVar;
        this.i = fcsuVar13;
        this.j = fcsuVar14;
        this.O = fcsuVar15;
        this.P = fcsuVar16;
        this.Q = fdplVar;
        this.k = fcsuVar17;
        this.R = fdujVar;
        this.l = cogwVar;
        this.m = vuqVar;
        this.n = aqkdVar;
        this.o = arjwVar;
        this.p = (dnuy) fdct.b(optional2);
        this.S = fdvf.a(null);
        this.q = new dnhl(dnihVar, dnhqVar);
        fdvc fdvcVarA = ((uvn) fcsuVar3.b()).a();
        this.U = fdvcVarA;
        fdap fdapVar = new fdap() { // from class: xeh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ekrg ekrgVar = xfi.a;
                ((Context) obj).getClass();
                return Integer.valueOf((int) (dpgx.c(r5).y * 0.75d));
            }
        };
        this.V = fdapVar;
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        this.s = fdin.b(fdjxVar2, eicg.a(fcyiVar), fdjzVar, new xfe(null, asgkVar, this));
        this.t = fdin.b(fdjxVar2, eicg.a(fcyiVar), fdjzVar, new xff(null, this));
        this.u = new AtomicBoolean(false);
        fduf fdufVarA = fdvf.a(Boolean.valueOf(conversationId instanceof PenpalBotConversationId));
        this.X = fdufVarA;
        fdvc fdvcVarH = ((cliy) fcsuVar9.b()).h();
        this.Y = fdvcVarH;
        fdpl fdplVarB = fdud.b(fdvcVarH, fdvcVarA, fdplVar, fdujVar, new xfc(this, null));
        fdus fdusVar = fdur.a;
        xhv xhvVar = (xhv) fcsuVar.b();
        fdvc fdvcVarB = fdtg.b(fdplVarB, fdjxVar2, fdusVar, xhvVar.a(xhvVar.b()));
        this.Z = fdvcVarB;
        new AtomicBoolean(false);
        fdpl fdplVarA = ((aqtu) fcsuVar17.b()).a() ? fdud.a(fdujVar, fdufVarA, fdplVar, new xew(null)) : fdud.a(fdufVarA, fdvcVarH, fdplVar, new xex(null));
        if (((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue()) {
            auvw.k(fdjxVar2, null, null, new xen(fdplVarA, this, asgkVar, null), 3);
        }
        Bundle bundle = (Bundle) lwnVar.b("inputs_bundle");
        if (bundle == null) {
            dpzbVar = dpyw.a;
        } else {
            dpzj dpzjVarA = (dpzj) ih.a(bundle, "input_display_key", dpzj.class);
            if (dpzjVarA == null) {
                dpzbVar = null;
            } else if (fdbq.f(dpzjVarA, dpyw.a)) {
                dpzbVar = dpzjVarA;
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "<init>", 336, "InputsUiAdapterImpl.kt")).t("Restoring input display %s", dpzbVar);
            } else {
                if (dpzjVarA instanceof dpzd) {
                    dpzfVar = new dpzd(dnii.a(dnihVar));
                } else if (dpzjVarA instanceof dpzf) {
                    dpzf dpzfVar2 = (dpzf) dpzjVarA;
                    int iOrdinal = dpzfVar2.a.a.ordinal();
                    dpzfVar = new dpzf(iOrdinal != 4 ? iOrdinal != 6 ? iOrdinal != 7 ? dpyz.a(dpzfVar2.a, null, fdapVar, 3) : dpyz.a(dpzfVar2.a, new dodm(((dofb) optional.get()).a, 2), w, 1) : dpyz.a(dpzfVar2.a, ((xmd) fcsuVar2.b()).b(), fdapVar, 1) : dpyz.a(dpzfVar2.a, (dpxp) fdvcVarB.c(), fdapVar, 1));
                } else if (dpzjVarA instanceof dpzh) {
                    dpzh dpzhVar = (dpzh) dpzjVarA;
                    List list = dpzhVar.a;
                    ArrayList arrayList = new ArrayList(fcva.p(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(dpyz.a((dpyz) it.next(), null, this.V, 3));
                    }
                    dpzjVarA = dpzh.a(dpzhVar, arrayList, null, 14);
                    dpzbVar = dpzjVarA;
                    ekrw ekrwVarH2 = a.h();
                    ekrwVarH2.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "<init>", 336, "InputsUiAdapterImpl.kt")).t("Restoring input display %s", dpzbVar);
                } else {
                    if (!(dpzjVarA instanceof dpzb)) {
                        throw new fctg();
                    }
                    dpzbVar = new dpzb(((dpzb) dpzjVarA).a, (doxc) fdvcVarB.c());
                    ekrw ekrwVarH22 = a.h();
                    ekrwVarH22.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "<init>", 336, "InputsUiAdapterImpl.kt")).t("Restoring input display %s", dpzbVar);
                }
                dpzbVar = dpzfVar;
                ekrw ekrwVarH222 = a.h();
                ekrwVarH222.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarH222.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "<init>", 336, "InputsUiAdapterImpl.kt")).t("Restoring input display %s", dpzbVar);
            }
            if (dpzbVar == null) {
            }
        }
        this.T = dpzbVar;
        this.r = fdvf.a(dpzbVar);
        lwnVar.e("inputs_bundle", new xeo(this));
        this.aa = this.r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final djdi k(dpxe dpxeVar) {
        switch (dpxeVar.ordinal()) {
            case 0:
                return djdi.c;
            case 1:
            case 2:
            case 5:
            case 8:
                return djdi.d;
            case 3:
            default:
                return null;
            case 4:
                return djdi.e;
            case 6:
                return djdi.f;
            case 7:
                return ((dofj) ((dofb) this.A.get()).a.c()).p + (-1) != 0 ? djdi.a : djdi.b;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final djdk l(dpzi dpziVar) {
        if (dpziVar instanceof dpzd) {
            return djdj.a;
        }
        if (dpziVar instanceof dpzb) {
            return djdi.e;
        }
        if (dpziVar instanceof dpzf) {
            return k(((dpzf) dpziVar).a.a);
        }
        if (dpziVar instanceof dpzh) {
            return k(((dpzh) dpziVar).b);
        }
        throw new fctg();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vwg
    public final dpzj a() {
        return (dpzj) this.r.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vwg
    public final fdpl b() {
        return this.aa;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vwg
    public final void c(vwf vwfVar) {
        if (this.u.get()) {
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "selectInput", 603, "InputsUiAdapterImpl.kt")).q("Ignoring selectInput as we are still processing a prior input change.");
            return;
        }
        this.u.set(true);
        if (fdbq.f(vwfVar, vvz.a)) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "selectInput", 609, "InputsUiAdapterImpl.kt")).q("AI input selected");
        } else if (fdbq.f(vwfVar, vwa.a)) {
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "selectInput", 610, "InputsUiAdapterImpl.kt")).q("Audio input selected");
        } else if (vwfVar instanceof vwb) {
            vvy vvyVar = ((vwb) vwfVar).a;
            dpxe dpxeVar = dpxe.a;
            int iOrdinal = vvyVar.ordinal();
            if (iOrdinal == 0) {
                ekrw ekrwVarE2 = a.e();
                ekrwVarE2.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "selectInput", 614, "InputsUiAdapterImpl.kt")).q("Emotive input selected with emoji screen");
            } else if (iOrdinal == 1) {
                ekrw ekrwVarE3 = a.e();
                ekrwVarE3.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "selectInput", 616, "InputsUiAdapterImpl.kt")).q("Emotive input selected with GIF screen");
            } else if (iOrdinal == 2) {
                ekrw ekrwVarE4 = a.e();
                ekrwVarE4.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE4.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "selectInput", 618, "InputsUiAdapterImpl.kt")).q("Emotive input selected with Stickers screen");
            } else {
                if (iOrdinal != 3) {
                    throw new fctg();
                }
                ekrw ekrwVarE5 = a.e();
                ekrwVarE5.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE5.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "selectInput", 620, "InputsUiAdapterImpl.kt")).q("Emotive input selected with custom sticker screen");
            }
        } else if (fdbq.f(vwfVar, vwc.a)) {
            ekrw ekrwVarE6 = a.e();
            ekrwVarE6.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE6.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "selectInput", 622, "InputsUiAdapterImpl.kt")).q("Gallery input selected");
        } else if (vwfVar instanceof vwe) {
            xhh xhhVar = ((vwe) vwfVar).a;
            if (xhhVar != null) {
                ekrw ekrwVarE7 = a.e();
                ekrwVarE7.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE7.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "selectInput", 627, "InputsUiAdapterImpl.kt")).t("Shortcut %s selected.", xhhVar);
            } else {
                ekrw ekrwVarE8 = a.e();
                ekrwVarE8.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE8.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "selectInput", 630, "InputsUiAdapterImpl.kt")).q("Shortcuts input selected");
            }
        } else if (fdbq.f(vwfVar, vwd.a)) {
            ekrw ekrwVarE9 = a.e();
            ekrwVarE9.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE9.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "selectInput", 634, "InputsUiAdapterImpl.kt")).q("Opening keyboard programmatically");
        } else {
            if (vwfVar != null) {
                throw new fctg();
            }
            ekrw ekrwVarE10 = a.e();
            ekrwVarE10.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE10.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "selectInput", 635, "InputsUiAdapterImpl.kt")).q("Closing all inputs");
        }
        auvw.k(this.d, null, null, new xfb(this, vwfVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xeg
    public final fdvc d() {
        xlm xlmVar = this.B;
        dqgm dqgmVarB = ((xmd) xlmVar.e.a.b()).b();
        xkv xkvVar = new xkv(dqgmVarB.d, (Duration) dqgmVarB.b.invoke());
        fdvc fdvcVar = ((xmd) xlmVar.d.b()).b().f;
        fdvc fdvcVarH = ((cliy) xlmVar.k.b()).h();
        xli xliVar = new xli(xlmVar, null);
        xfx xfxVar = this.C;
        fdvc fdvcVar2 = (fdvc) xfxVar.k.a();
        xfo xfoVar = new xfo(null, xfxVar);
        int i = fdsn.a;
        xer xerVar = new xer(new fdpl[]{this.S, this.r, fdud.c(xkvVar, fdvcVar, fdvcVarH, xlmVar.l, xlmVar.n, xliVar), fdtg.b(new fdwg(xfoVar, fdvcVar2), xfxVar.c, fdur.a(0L, 3), null), this.U, this.X, this.Y, this.Q, this.R, this.Z}, this);
        fdus fdusVar = fdur.b;
        dpzj dpzjVar = this.T;
        return fdtg.b(xerVar, this.d, fdusVar, new xef(new dpdy(dpzjVar, this.q, this, ((aqhd) this.j.b()).a(), 72), new djdm(null, null, null, null, false, null, null, new xeu(this), 252)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dpyz e(dpxe dpxeVar) {
        return new dpyz(dpxeVar, i(dpxeVar), 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        if (r6 == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) {
        xev xevVar;
        dnuy dnuyVar;
        if (fcxyVar instanceof xev) {
            xevVar = (xev) fcxyVar;
            int i = xevVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xevVar.c = i - Integer.MIN_VALUE;
            } else {
                xevVar = new xev(this, fcxyVar);
            }
        }
        Object objA = xevVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xevVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (crbf.e() && this.I && (dnuyVar = this.p) != null) {
                xevVar.c = 1;
                objA = dnuyVar.a(xevVar);
                if (objA != fcylVar) {
                }
                return fcylVar;
            }
            return vwh.a;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            if (!((Boolean) objA).booleanValue()) {
                return vvy.d;
            }
            return vwh.a;
        }
        fctl.b(objA);
        if (((Boolean) objA).booleanValue()) {
            ccyf ccyfVar = this.H;
            xevVar.c = 2;
            objA = ccyfVar.a(xevVar);
        }
        return vwh.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(vwf vwfVar, fcxy fcxyVar) {
        xfh xfhVar;
        Object obj;
        dpxe dpxeVar;
        if (fcxyVar instanceof xfh) {
            xfhVar = (xfh) fcxyVar;
            int i = xfhVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                xfhVar.d = i - Integer.MIN_VALUE;
            } else {
                xfhVar = new xfh(this, fcxyVar);
            }
        }
        Object objC = xfhVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = xfhVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            if (fdbq.f(vwfVar, vvz.a)) {
                Optional optional = this.A;
                dpxe dpxeVar2 = dpxe.h;
                return new dpzf(new dpyz(dpxeVar2, new dodm(((dofb) optional.get()).a, ((apuf) this.G.b()).a()), i(dpxeVar2)));
            }
            if (fdbq.f(vwfVar, vwa.a)) {
                fcsu fcsuVar = this.y;
                dpxe dpxeVar3 = dpxe.g;
                return new dpzf(new dpyz(dpxeVar3, ((xmd) fcsuVar.b()).b(), i(dpxeVar3)));
            }
            if (!(vwfVar instanceof vwb)) {
                if (fdbq.f(vwfVar, vwc.a)) {
                    dpxe dpxeVar4 = dpxe.a;
                    return new dpzf(new dpyz(dpxeVar4, i(dpxeVar4), 2));
                }
                if (!(vwfVar instanceof vwe)) {
                    if (fdbq.f(vwfVar, vwd.a)) {
                        return new dpzd(dnii.a(this.x));
                    }
                    if (vwfVar == null) {
                        return dpyw.a;
                    }
                    throw new fctg();
                }
                xhh xhhVar = ((vwe) vwfVar).a;
                if (xhhVar == null) {
                    fdvc fdvcVar = this.Z;
                    dpxe dpxeVar5 = dpxe.e;
                    return new dpzf(new dpyz(dpxeVar5, (dpxp) fdvcVar.c(), i(dpxeVar5)));
                }
                Object obj2 = ((Map) this.D.b()).get(xhhVar.getClass());
                if (obj2 != null) {
                    return new dpzb(((xhr) obj2).a(), (doxc) this.Z.c());
                }
                Objects.toString(xhhVar);
                throw new IllegalStateException("Unable to resolve handler for shortcut Location");
            }
            fdkf fdkfVar = this.s;
            xfhVar.a = vwfVar;
            xfhVar.d = 1;
            objC = fdkfVar.c(xfhVar);
            obj = vwfVar;
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = xfhVar.a;
            fctl.b(objC);
            obj = obj3;
        }
        List list = (List) objC;
        vwb vwbVar = (vwb) obj;
        vvy vvyVar = vwbVar.a;
        dpxe dpxeVar6 = dpxe.a;
        int iOrdinal = vvyVar.ordinal();
        if (iOrdinal == 0) {
            dpxeVar = dpxe.b;
        } else if (iOrdinal == 1) {
            dpxeVar = dpxe.c;
        } else if (iOrdinal == 2) {
            dpxeVar = dpxe.f;
        } else {
            if (iOrdinal != 3) {
                throw new fctg();
            }
            dpxeVar = dpxe.i;
        }
        return new dpzh(list, dpxeVar, vwbVar.b, 8);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(djdk djdkVar, fcxy fcxyVar) {
        xfg xfgVar;
        xfi xfiVar;
        Object objG;
        if (fcxyVar instanceof xfg) {
            xfgVar = (xfg) fcxyVar;
            int i = xfgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xfgVar.c = i - Integer.MIN_VALUE;
            } else {
                xfgVar = new xfg(this, fcxyVar);
            }
        }
        Object objC = xfgVar.a;
        fcyl fcylVar = fcyl.a;
        switch (xfgVar.c) {
            case 0:
                fctl.b(objC);
                if (!(djdkVar instanceof djdi)) {
                    if (fdbq.f(djdkVar, djdj.a)) {
                        return new dpzd(dnii.a(this.x));
                    }
                    throw new fctg();
                }
                dpxe dpxeVar = dpxe.a;
                int iOrdinal = ((djdi) djdkVar).ordinal();
                if (iOrdinal == 0) {
                    ((uvn) this.z.b()).b();
                    vvz vvzVar = vvz.a;
                    xfgVar.c = 1;
                    Object objG2 = g(vvzVar, xfgVar);
                    if (objG2 != fcylVar) {
                        return objG2;
                    }
                } else if (iOrdinal == 1) {
                    ((uvn) this.z.b()).c();
                    vvz vvzVar2 = vvz.a;
                    xfgVar.c = 2;
                    Object objG3 = g(vvzVar2, xfgVar);
                    if (objG3 != fcylVar) {
                        return objG3;
                    }
                } else if (iOrdinal == 2) {
                    vwc vwcVar = vwc.a;
                    xfgVar.c = 4;
                    Object objG4 = g(vwcVar, xfgVar);
                    if (objG4 != fcylVar) {
                        return objG4;
                    }
                } else if (iOrdinal == 3) {
                    fdkf fdkfVar = this.t;
                    xfgVar.d = this;
                    xfgVar.c = 5;
                    objC = fdkfVar.c(xfgVar);
                    if (objC != fcylVar) {
                        xfiVar = this;
                        vwb vwbVar = new vwb((vvy) objC, 2);
                        xfgVar.d = null;
                        xfgVar.c = 6;
                        objG = xfiVar.g(vwbVar, xfgVar);
                        if (objG != fcylVar) {
                            return objG;
                        }
                    }
                } else if (iOrdinal == 4) {
                    vwe vweVar = new vwe((byte[]) null);
                    xfgVar.c = 3;
                    Object objG5 = g(vweVar, xfgVar);
                    if (objG5 != fcylVar) {
                        return objG5;
                    }
                } else {
                    if (iOrdinal != 5) {
                        throw new fctg();
                    }
                    ((xmd) this.y.b()).k = 7;
                    vwa vwaVar = vwa.a;
                    xfgVar.c = 7;
                    Object objG6 = g(vwaVar, xfgVar);
                    if (objG6 != fcylVar) {
                        return objG6;
                    }
                }
                return fcylVar;
            case 1:
                fctl.b(objC);
                return objC;
            case 2:
                fctl.b(objC);
                return objC;
            case 3:
                fctl.b(objC);
                return objC;
            case 4:
                fctl.b(objC);
                return objC;
            case 5:
                xfiVar = xfgVar.d;
                fctl.b(objC);
                vwb vwbVar2 = new vwb((vvy) objC, 2);
                xfgVar.d = null;
                xfgVar.c = 6;
                objG = xfiVar.g(vwbVar2, xfgVar);
                if (objG != fcylVar) {
                    return fcylVar;
                }
                break;
            case 6:
                fctl.b(objC);
                return objC;
            case 7:
                fctl.b(objC);
                return objC;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdap i(dpxe dpxeVar) {
        dpxeVar.getClass();
        return ((Set) b.a()).contains(dpxeVar) ? w : this.V;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(final djdi djdiVar) {
        if (this.u.get()) {
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "onClick", 463, "InputsUiAdapterImpl.kt")).q("Ignoring onClick as we are still processing a prior input change.");
            return;
        }
        cogw cogwVar = this.l;
        fdvc fdvcVar = this.Y;
        final Instant instantF = cogwVar.f();
        if (((cljh) fdvcVar.c()).b() && !((aqts) this.O.b()).a() && !((aqtr) this.P.b()).a()) {
            dpxe dpxeVar = dpxe.a;
            int iOrdinal = djdiVar.ordinal();
            if (iOrdinal == 2 || iOrdinal == 5) {
                auvw.k(this.d, null, null, new xey(null), 3);
                return;
            }
        }
        this.u.set(true);
        djdk djdkVar = this.S.c() != djdiVar ? djdiVar : djdj.a;
        if (fdbq.f(djdkVar, djdj.a)) {
            ekrw ekrwVarE2 = a.e();
            ekrwVarE2.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "onClick", 486, "InputsUiAdapterImpl.kt")).q("Closing input in Compose Row and opening keyboard.");
        } else {
            ekrw ekrwVarE3 = a.e();
            ekrwVarE3.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "onClick", 488, "InputsUiAdapterImpl.kt")).t("%s input clicked", djdkVar);
        }
        if (((Boolean) this.E.b()).booleanValue() && djdkVar == djdi.c) {
            ((acgu) this.K.b()).a(33);
        }
        if (!((aqgu) this.L.b()).a() || !((aqgw) this.M.b()).a() || djdkVar != djdi.c) {
            if (((Boolean) this.F.b()).booleanValue() || djdkVar != djdi.f) {
                auvw.k(this.d, null, null, new xez(this, djdkVar, djdiVar, null), 3);
                return;
            } else {
                this.u.set(false);
                return;
            }
        }
        wdq wdqVarA = this.ab.a(emsj.CAMERA_GALLERY_BUTTON, new fdae() { // from class: xei
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                xfi xfiVar = this.a;
                xfiVar.u.set(false);
                Instant instantF2 = xfiVar.l.f();
                instantF2.getClass();
                Instant instant = instantF;
                instant.getClass();
                auvw.k(xfiVar.c, null, null, new xfa(xfiVar, djdiVar, eooc.a(instantF2, instant), null), 3);
                return fctx.a;
            }
        });
        if (wdqVarA.h()) {
            ((dpnt) this.N.b()).b(wdqVarA);
        } else {
            wdqVarA.g();
            this.u.set(false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpyu
    public final Object m(dpyt dpytVar) {
        if (fdbq.f(dpytVar, dpyk.a)) {
            if (!fdbq.f(dpytVar, this.W)) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "onStateChanged", 658, "InputsUiAdapterImpl.kt")).q("Compose Row input state is now closed");
            }
            this.S.f(null);
            this.r.f(dpyw.a);
        } else if (dpytVar instanceof dpyl) {
            dpzi dpziVar = ((dpyl) dpytVar).a;
            djdk djdkVarL = l(dpziVar);
            dpyt dpytVar2 = this.W;
            dpyl dpylVar = dpytVar2 instanceof dpyl ? (dpyl) dpytVar2 : null;
            if (!fdbq.f(dpylVar != null ? l(dpylVar.a) : null, djdkVarL)) {
                ekrw ekrwVarE2 = a.e();
                ekrwVarE2.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "onStateChanged", 669, "InputsUiAdapterImpl.kt")).t("Compose Row now showing input %s without keyboard", djdkVarL);
            }
            this.S.f(djdkVarL);
            this.r.f(dpziVar);
        } else if (dpytVar instanceof dpym) {
            dpzi dpziVar2 = ((dpym) dpytVar).a;
            djdk djdkVarL2 = l(dpziVar2);
            dpyt dpytVar3 = this.W;
            dpym dpymVar = dpytVar3 instanceof dpym ? (dpym) dpytVar3 : null;
            if (!fdbq.f(dpymVar != null ? l(dpymVar.a) : null, djdkVarL2)) {
                ekrw ekrwVarE3 = a.e();
                ekrwVarE3.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "onStateChanged", 680, "InputsUiAdapterImpl.kt")).t("Compose Row now showing input %s over keyboard", djdkVarL2);
            }
            this.S.f(djdkVarL2);
            this.r.f(dpziVar2);
        } else {
            if (!(dpytVar instanceof dpys)) {
                throw new fctg();
            }
            dpyt dpytVar4 = this.W;
            dpys dpysVar = dpytVar4 instanceof dpys ? (dpys) dpytVar4 : null;
            dplj dpljVar = dpysVar != null ? dpysVar.a : null;
            if (((dpys) dpytVar).a instanceof dplg) {
                if (dpljVar == null || !(dpljVar instanceof dplg)) {
                    ekrw ekrwVarE4 = a.e();
                    ekrwVarE4.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarE4.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "onStateChanged", 690, "InputsUiAdapterImpl.kt")).q("Compose Row keyboard is closing");
                }
                this.S.f(null);
                this.r.f(dpyw.a);
            } else {
                if (dpljVar == null || (dpljVar instanceof dplg)) {
                    this.J.a(197874, null);
                    ekrw ekrwVarE5 = a.e();
                    ekrwVarE5.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarE5.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl", "onStateChanged", 698, "InputsUiAdapterImpl.kt")).q("Compose Row now showing keyboard without input");
                }
                this.S.f(djdj.a);
                this.r.f(new dpzd(dnii.a(this.x)));
            }
        }
        this.W = dpytVar;
        this.u.set(false);
        return fctx.a;
    }
}
