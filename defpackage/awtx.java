package defpackage;

import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awtx implements cmiv {
    private final fcsu a;
    private final axfu b;
    private final crnt c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awtx(fcsu fcsuVar, axfu axfuVar, crnt crntVar) {
        fcsuVar.getClass();
        axfuVar.getClass();
        crntVar.getClass();
        this.a = fcsuVar;
        this.b = axfuVar;
        this.c = crntVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    @Override // defpackage.cmiv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Set set) {
        set.getClass();
        ArrayList arrayList = new ArrayList(fcva.p(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            cmmh cmmhVar = (cmmh) it.next();
            crnt crntVar = this.c;
            String str = cmmhVar.g;
            str.getClass();
            alqm alqmVarA = crntVar.a(str, cmmhVar.d);
            String strO = alqmVarA != null ? alqmVarA.o() : "";
            String str2 = cmmhVar.c;
            str2.getClass();
            if (str2.length() == 0) {
                ekrw ekrwVarJ = awuo.a.j();
                ekrwVarJ.X(eksq.a, "BugleCME");
                ekrd ekrdVar = (ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/core/myidentity/BaseMyIdentityManager$MyIdentitySimChangeHandler", "logDifference", BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, "BaseMyIdentityManager.kt");
                String str3 = cmmhVar.c;
                str3.getClass();
                boolean z = str3.length() == 0;
                String str4 = cmmhVar.n;
                str4.getClass();
                ekrdVar.H("SimSubscriptionInfo has empty simId or iccid on SimLoaded: %s, %s", z, str4.length() == 0);
            } else {
                String str5 = cmmhVar.n;
                str5.getClass();
                if (str5.length() == 0) {
                }
            }
            if (strO.length() > 0 && !fdbq.f(strO, cmmhVar.q)) {
                ekrw ekrwVarJ2 = awuo.a.j();
                ekrwVarJ2.X(eksq.a, "BugleCME");
                ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/core/myidentity/BaseMyIdentityManager$MyIdentitySimChangeHandler", "logDifference", 214, "BaseMyIdentityManager.kt")).q("Different formatted MSISDNs detected on SimLoaded");
            }
            cmmg cmmgVar = (cmmg) cmmhVar.toBuilder();
            cmmgVar.copyOnWrite();
            cmmh cmmhVar2 = (cmmh) cmmgVar.instance;
            cmmhVar2.b |= 16;
            cmmhVar2.g = strO;
            arrayList.add((cmmh) cmmgVar.build());
        }
        Set<cmmh> setAv = fcva.av(arrayList);
        final axfu axfuVar = this.b;
        Stream map = Collection.EL.stream(setAv).map(new Function() { // from class: axfp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                cmmh cmmhVar3 = (cmmh) obj;
                axfu axfuVar2 = axfuVar;
                return new axda(((crny) axfuVar2.c.b()).h(cmmhVar3.d), cmmhVar3, ((ahky) axfuVar2.h.b()).a.a.a.qi);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i = ekgb.d;
        axfuVar.p((ekgb) map.collect(ekcv.a));
        awuo awuoVar = (awuo) this.a.b();
        awvj awvjVar = (awvj) awuoVar.b.b();
        ArrayList arrayList2 = new ArrayList(fcva.p(setAv, 10));
        for (cmmh cmmhVar3 : setAv) {
            alrj alrjVar = awuoVar.d;
            cmmhVar3.getClass();
            int i2 = cmmhVar3.d;
            String str6 = cmmhVar3.n;
            str6.getClass();
            alqm alqmVarU = alrjVar.u(cmmhVar3.g, i2);
            String str7 = cmmhVar3.u;
            str7.getClass();
            String str8 = cmmhVar3.c;
            str8.getClass();
            arrayList2.add(new axfv(i2, str6, alqmVarU, str7, str8));
        }
        auvw.k(awuoVar.e, null, null, new awui(awuoVar, awvjVar.a(arrayList2).a, null), 3);
    }

    @Override // defpackage.cmiv
    public final /* synthetic */ void b(Set set) {
    }
}
