package defpackage;

import android.text.SpannableString;
import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cthb {
    public static final Set a = fcur.O(le.b);
    public static final Set b = fcur.O(le.a);
    public static final List c = fcva.g("address", "datetime", "email", "phone", "url");
    public static final List d = fcva.g("flight", "other", "");
    private static final Map e = fcwa.g(new fcti("datetime", ctht.a), new fcti("url", ctht.b), new fcti("phone", ctht.c), new fcti("email", ctht.d), new fcti("address", ctht.e));
    private final fdjx f;
    private final cugg g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cthb(fdjx fdjxVar, fcsu fcsuVar, cugg cuggVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        cuggVar.getClass();
        this.f = fdjxVar;
        this.g = cuggVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fcxy fcxyVar) throws Throwable {
        ctgz ctgzVar;
        if (fcxyVar instanceof ctgz) {
            ctgzVar = (ctgz) fcxyVar;
            int i = ctgzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctgzVar.c = i - Integer.MIN_VALUE;
            } else {
                ctgzVar = new ctgz(this, fcxyVar);
            }
        }
        Object objC = ctgzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctgzVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            fdjx fdjxVar = this.f;
            fcyi fcyiVar = fcyi.a;
            fdkf fdkfVarB = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new ctgy(null, this, str));
            ctgzVar.d = str;
            ctgzVar.c = 1;
            objC = fdkfVarB.c(ctgzVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = ctgzVar.d;
            fctl.b(objC);
        }
        Optional optional = (Optional) objC;
        if (optional.isEmpty()) {
            return fcva.b(ctht.i);
        }
        fcww fcwwVar = new fcww((byte[]) null);
        for (Object obj : ((eult) optional.get()).d) {
            obj.getClass();
            eulq eulqVar = (eulq) obj;
            if (eulqVar.a() > 0) {
                Map map = e;
                if (map.containsKey(eulqVar.b(0))) {
                    String strB = eulqVar.b(0);
                    strB.getClass();
                    if (fdbq.f(strB, "url") && csss.c(str.subSequence(eulqVar.b, eulqVar.c).toString())) {
                        fcwwVar.add(ctht.f);
                    } else {
                        Object obj2 = map.get(strB);
                        obj2.getClass();
                        fcwwVar.add(obj2);
                    }
                }
            }
        }
        if (fcwwVar.isEmpty()) {
            fcwwVar.add(ctht.i);
        }
        return fcva.a(fcwwVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(final String str, fcxy fcxyVar) throws Throwable {
        ctha cthaVar;
        if (fcxyVar instanceof ctha) {
            cthaVar = (ctha) fcxyVar;
            int i = cthaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cthaVar.c = i - Integer.MIN_VALUE;
            } else {
                cthaVar = new ctha(this, fcxyVar);
            }
        }
        Object objC = cthaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cthaVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = this.g.a();
            cthaVar.d = str;
            cthaVar.c = 1;
            objC = fdxs.c(eijuVarA, cthaVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = cthaVar.d;
            fctl.b(objC);
        }
        final fdap fdapVar = new fdap() { // from class: ctgw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Set set = cthb.a;
                eulo euloVar = new eulo(SpannableString.valueOf(str));
                euke eukeVar = new euke();
                eukeVar.b = cthb.c;
                eukeVar.a = cthb.d;
                euloVar.a = eukeVar.a();
                return ((TextClassifierLib) obj).b(euloVar.a());
            }
        };
        Optional map = ((Optional) objC).map(new Function() { // from class: ctgx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Set set = cthb.a;
                return fdapVar.invoke(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        map.getClass();
        return map;
    }
}
