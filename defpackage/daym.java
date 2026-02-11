package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import j$.util.Optional;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class daym {
    private static final ekrg q = ekrg.c("com/google/android/apps/messaging/welcome/v1/ui/WelcomeScreenUiAdapter");
    public final Context a;
    public final dava b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final Optional i;
    public final fcsu j;
    public final fdjx k;
    public final fcsu l;
    public final fcsu m;
    public final AtomicBoolean n;
    public final AtomicBoolean o;
    public final fdue p;
    private final dazt r;
    private final fcsu s;
    private final fdjx t;
    private final fcsu u;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public daym(Context context, dava davaVar, dazt daztVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, Optional optional, fcsu fcsuVar8, fdjx fdjxVar, fdjx fdjxVar2, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11) {
        context.getClass();
        davaVar.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        this.a = context;
        this.b = davaVar;
        this.r = daztVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
        this.h = fcsuVar6;
        this.s = fcsuVar7;
        this.i = optional;
        this.j = fcsuVar8;
        this.k = fdjxVar;
        this.t = fdjxVar2;
        this.l = fcsuVar9;
        this.m = fcsuVar10;
        this.u = fcsuVar11;
        this.n = new AtomicBoolean();
        this.o = new AtomicBoolean();
        auvw.k(fdjxVar, null, null, new dayd(this, null), 3);
        this.p = fdun.e(1, 0, 2, 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dayp a(final ctcj ctcjVar) {
        dloh dlohVar;
        if (ctcjVar == ctcj.WELCOME_FLOW_SETTINGS) {
            Context context = this.a;
            String string = context.getString(R.string.welcome_settings_app_bar_title);
            string.getClass();
            dlnp dlnpVar = new dlnp(string, null, null, false, null, null, null, 254);
            String string2 = context.getString(R.string.welcome_back_content_description);
            string2.getClass();
            dlohVar = new dloh(dlnpVar, new dihq(string2, djrr.q, false, false, false, false, null, false, null, new fdae() { // from class: daxv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    daym daymVar = this.a;
                    auvw.k(daymVar.k, null, null, new dayi(daymVar, null), 3);
                    return fctx.a;
                }
            }, 1020), null, false, false, null, null, 124);
        } else {
            dlohVar = null;
        }
        dava davaVar = this.b;
        fdvc fdvcVarA = davaVar.a();
        fdvc fdvcVarB = auyk.b(davaVar.a(), "AccountSelection");
        fcsu fcsuVar = this.g;
        fdvc fdvcVarB2 = auyk.b(((daxj) fcsuVar.b()).b, "ProfileSharing");
        fdjx fdjxVar = this.k;
        fdvc fdvcVarB3 = fdtg.b(avac.i(fdvcVarB, fdvcVarB2, fdjxVar, new dayg(this, ctcjVar, null)), fdjxVar, fdur.a(0L, 3), null);
        dazt daztVar = this.r;
        return new dayp(dlohVar, fdvcVarA, fdvcVarB3, auyf.c(daztVar.c.a(), daztVar.d, new fdap() { // from class: dazs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dauz dauzVar = (dauz) obj;
                dazu dazuVar = dazt.a;
                dauzVar.getClass();
                if (dauzVar instanceof dauw) {
                    return null;
                }
                if (dauzVar instanceof daux) {
                    return dazt.a;
                }
                if (!(dauzVar instanceof dauy)) {
                    throw new fctg();
                }
                if (((dauy) dauzVar).c) {
                    return null;
                }
                return dazt.b;
            }
        }), fdtg.b(avac.i(auyk.b(davaVar.a(), "AccountSelection"), auyk.b(((daxj) fcsuVar.b()).b, "ProfileSharing"), fdjxVar, new dayh(this, ctcjVar, null)), fdjxVar, fdur.a(0L, 3), null), auyf.c(davaVar.a(), fdjxVar, new fdap() { // from class: dayb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dauz dauzVar = (dauz) obj;
                dauzVar.getClass();
                if (dauzVar instanceof dauw) {
                    return null;
                }
                daym daymVar = this.a;
                if (dauzVar instanceof daux) {
                    String string3 = daymVar.a.getString(R.string.welcome_notice_without_reachability);
                    string3.getClass();
                    return new daxr(string3, ecr.d, (diio) null, 12);
                }
                if (!(dauzVar instanceof dauy)) {
                    throw new fctg();
                }
                if (ctcjVar == ctcj.WELCOME_FLOW_SETTINGS) {
                    String string4 = daymVar.a.getString(R.string.welcome_settings_learn_more);
                    string4.getClass();
                    Object objB = daymVar.l.b();
                    objB.getClass();
                    return new daxr(string4, ecr.c, new diio((String) objB, 0, string4.length(), null, 56), true);
                }
                Context context2 = daymVar.a;
                String string5 = context2.getString(R.string.welcome_features_help_center);
                string5.getClass();
                String string6 = context2.getString(R.string.welcome_reachability_notice_v2, string5);
                string6.getClass();
                int iO = fdgn.O(string6, string5, 0, false, 6);
                Object objB2 = daymVar.l.b();
                objB2.getClass();
                return new daxr(string6, ecr.d, new diio((String) objB2, iO, iO + string5.length(), null, 56), 8);
            }
        }), this.p, new dayo(true, ((aske) this.u.b()).a()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009c, code lost:
    
        if (r10 != r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v6, types: [fcsu, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        dayk daykVar;
        if (fcxyVar instanceof dayk) {
            daykVar = (dayk) fcxyVar;
            int i = daykVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                daykVar.c = i - Integer.MIN_VALUE;
            } else {
                daykVar = new dayk(this, fcxyVar);
            }
        }
        Object objC = daykVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = daykVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (!this.n.getAndSet(true)) {
                eiju eijuVarB = ((aofc) this.s.b()).a().b();
                eijuVarB.getClass();
                daykVar.c = 1;
                objC = fdxs.c(eijuVarB, daykVar);
                if (objC != fcylVar) {
                }
                return fcylVar;
            }
            return fctx.a;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        fctl.b(objC);
        objC.getClass();
        aoer aoerVar = (aoer) fcva.P((List) objC);
        if (aoerVar != null) {
            ekrw ekrwVarH = q.h();
            ekrwVarH.X(eksq.a, "BugleProfiles");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/welcome/v1/ui/WelcomeScreenUiAdapter", "invalidateSelfToken", 365, "WelcomeScreenUiAdapter.kt")).q("User selected more restrictive sharing preference, invalidating self token");
            ajmu ajmuVar = (ajmu) this.i.get().b();
            daykVar.c = 2;
            objC = ajmuVar.c(aoerVar, true, daykVar);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String c(chnc chncVar) {
        int i;
        int iOrdinal = chncVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            i = R.string.welcome_settings_dialog_people_you_message;
        } else if (iOrdinal == 2) {
            i = R.string.welcome_settings_dialog_only_your_contacts;
        } else {
            if (iOrdinal != 3) {
                throw new fctg();
            }
            i = R.string.welcome_settings_dialog_no_one;
        }
        String string = this.a.getString(i);
        string.getClass();
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(chnc chncVar, ctcj ctcjVar) {
        auvw.k(this.t, null, null, new dayl(this, chncVar, ctcjVar, null), 3);
    }
}
