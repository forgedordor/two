package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import j$.util.DesugarCollections;
import j$.util.Map;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cjzf implements cjyi {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/rcsdata/carriertos/CarrierTosDataServiceImpl");
    public static final egyj b = new egyb("explicit_carrier_tos_data_source_key");
    public final cmfo c;
    public final fdjx d;
    public final fcyh e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    private final Context i;
    private final fcsu j;
    private final fcsu k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cjzf(Context context, cmfo cmfoVar, fdjx fdjxVar, fcyh fcyhVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        context.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        this.i = context;
        this.c = cmfoVar;
        this.d = fdjxVar;
        this.e = fcyhVar;
        this.f = fcsuVar;
        this.j = fcsuVar2;
        this.g = fcsuVar3;
        this.k = fcsuVar4;
        this.h = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjyi
    public final ehaw a(String str) {
        str.getClass();
        return new cjyu(this, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjyi
    public final eiju b() {
        return auvw.c(this.d, fcyi.a, fdjz.a, new cjyq(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjyi
    public final eiju c() {
        return auvw.c(this.d, fcyi.a, fdjz.a, new cjyr(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjyi
    public final eiju d() {
        return auvw.c(this.d, fcyi.a, fdjz.a, new cjyz(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjyi
    public final eiju e(dggn dggnVar) {
        return auvw.c(this.d, fcyi.a, fdjz.a, new cjza(dggnVar, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjyi
    public final void f(dggn dggnVar) {
        auvw.k(this.d, null, null, new cjzc(this, dggnVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjyi
    public final void g(dggn dggnVar, dfir dfirVar) {
        dfirVar.getClass();
        auvw.k(this.d, null, null, new cjze(this, dggnVar, dfirVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjyi
    public final void h(final dggn dggnVar, final dfir dfirVar) {
        dfirVar.getClass();
        final fdap fdapVar = new fdap() { // from class: cjyl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                cjzi cjziVar = (cjzi) ((cjzm) obj).toBuilder();
                cjziVar.a(dggo.a(dggnVar).a, dfirVar);
                return (cjzm) cjziVar.build();
            }
        };
        this.c.m(new ejvr() { // from class: cjym
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return fdapVar.invoke(obj);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjyi
    public final void i(final dggn dggnVar, final boolean z) {
        final fdap fdapVar = new fdap() { // from class: cjyj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                cjzi cjziVar = (cjzi) ((cjzm) obj).toBuilder();
                cjziVar.b(dggo.a(dggnVar).a, z);
                return (cjzm) cjziVar.build();
            }
        };
        this.c.m(new ejvr() { // from class: cjyk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return fdapVar.invoke(obj);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjyi
    public final boolean j(dggn dggnVar) {
        return p((cjzm) this.c.l()).containsKey(dggnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjyi
    public final int k(dggn dggnVar) {
        dggnVar.getClass();
        int i = ((cjxl) Map.EL.getOrDefault(DesugarCollections.unmodifiableMap(((cjuu) ((cjxi) this.k.b()).d.l()).n), dggo.a(dggnVar).a, cjxl.a)).b;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : 4 : 3 : 2;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v22, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(dggn dggnVar, String str, fcxy fcxyVar) {
        cjys cjysVar;
        dggn dggnVar2;
        if (fcxyVar instanceof cjys) {
            cjysVar = (cjys) fcxyVar;
            int i = cjysVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cjysVar.d = i - Integer.MIN_VALUE;
            } else {
                cjysVar = new cjys(this, fcxyVar);
            }
        }
        Object objW = cjysVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cjysVar.d;
        if (i2 == 0) {
            fctl.b(objW);
            cmlb cmlbVar = (cmlb) this.f.b();
            cjysVar.a = dggnVar;
            cjysVar.e = str;
            cjysVar.d = 1;
            objW = cmlbVar.w(dggnVar);
            dggnVar2 = dggnVar;
            if (objW == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = cjysVar.e;
            Object obj = cjysVar.a;
            fctl.b(objW);
            dggnVar2 = obj;
        }
        cmmh cmmhVar = (cmmh) objW;
        if (cmmhVar == null) {
            ((ekrd) a.j().h("com/google/android/apps/messaging/shared/rcsdata/carriertos/CarrierTosDataServiceImpl", "getMultiSimWelcomeMessageTitle", 213, "CarrierTosDataServiceImpl.kt")).t("getMultiSimWelcomeMessageTitle: No sim subscription info for simId: %s", cjyp.a(dggnVar2));
            return str;
        }
        String str2 = cmmhVar.u;
        str2.getClass();
        int i3 = cmmhVar.e + 1;
        Optional optionalB = ((cefq) this.j.b()).b(dggnVar2);
        final fdap fdapVar = new fdap() { // from class: cjyn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                return ((alqm) obj2).F().toString();
            }
        };
        Optional map = optionalB.map(new Function() { // from class: cjyo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                return fdapVar.invoke(obj2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        map.getClass();
        String str3 = (String) fdct.a(map, "");
        if (!fdgn.H(str2)) {
            str3.getClass();
            if (!fdgn.H(str3)) {
                String string = this.i.getString(R.string.welcome_message_title_multi_sim, str3, new Integer(i3), str2);
                string.getClass();
                return string;
            }
        }
        if (!fdgn.H(str2)) {
            ((ekrd) a.e().h("com/google/android/apps/messaging/shared/rcsdata/carriertos/CarrierTosDataServiceImpl", "getMultiSimWelcomeMessageTitle", 236, "CarrierTosDataServiceImpl.kt")).q("getMultiSimWelcomeMessageTitle: rcsMsisdn is blank");
            String string2 = this.i.getString(R.string.welcome_message_title_multi_sim_carrier_name, new Integer(i3), str2);
            string2.getClass();
            return string2;
        }
        str3.getClass();
        if (fdgn.H(str3)) {
            ((ekrd) a.e().h("com/google/android/apps/messaging/shared/rcsdata/carriertos/CarrierTosDataServiceImpl", "getMultiSimWelcomeMessageTitle", 249, "CarrierTosDataServiceImpl.kt")).q("getMultiSimWelcomeMessageTitle: both rcsMsisdn and carrierName are blank. Returning title from server message");
            return str;
        }
        ((ekrd) a.e().h("com/google/android/apps/messaging/shared/rcsdata/carriertos/CarrierTosDataServiceImpl", "getMultiSimWelcomeMessageTitle", 244, "CarrierTosDataServiceImpl.kt")).q("getMultiSimWelcomeMessageTitle: carrierName is blank");
        String string3 = this.i.getString(R.string.welcome_message_title_multi_sim_msisdn, str3, new Integer(i3));
        string3.getClass();
        return string3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object m(fcxy fcxyVar) {
        return this.c.c(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object n(dggn dggnVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.e), new cjyx(null, this, dggnVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object o(dggn dggnVar, fcxy fcxyVar) {
        Object objC = fdxs.c(((cjxi) this.k.b()).k(dggo.a(dggnVar).a, 2), fcxyVar);
        return objC == fcyl.a ? objC : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final java.util.Map p(cjzm cjzmVar) {
        java.util.Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(cjzmVar.d);
        mapUnmodifiableMap.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(fcwa.a(mapUnmodifiableMap.size()));
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            Object key = entry.getKey();
            key.getClass();
            linkedHashMap.put(new dggp((String) key), entry.getValue());
        }
        return linkedHashMap;
    }
}
