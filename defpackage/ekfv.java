package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekfv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ ekgb a(Collection collection) {
        collection.getClass();
        ekgb ekgbVarN = ekgb.n(collection);
        ekgbVarN.getClass();
        return ekgbVarN;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ ekgb b(fdev fdevVar) {
        ekgb ekgbVarO = ekgb.o(fdevVar.a());
        ekgbVarO.getClass();
        return ekgbVarO;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ ekgb c(Object[] objArr) {
        ekgb ekgbVarP = ekgb.p(objArr);
        ekgbVarP.getClass();
        return ekgbVarP;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ ekgp d(Iterable iterable) {
        ekgi ekgiVar = new ekgi();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            fcti fctiVar = (fcti) it.next();
            Object obj = fctiVar.a;
            Object obj2 = fctiVar.b;
            obj.getClass();
            obj2.getClass();
            ekgiVar.i(obj, obj2);
        }
        return ekgiVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ ekgp e(Map map) {
        map.getClass();
        ekgp ekgpVarJ = ekgp.j(map);
        ekgpVarJ.getClass();
        return ekgpVarJ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ ekhx f(Collection collection) {
        collection.getClass();
        ekhx ekhxVarO = ekhx.o(collection);
        ekhxVarO.getClass();
        return ekhxVarO;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object g(fdpl fdplVar, fcxy fcxyVar) throws Throwable {
        ekft ekftVar;
        ekfw ekfwVar;
        if (fcxyVar instanceof ekft) {
            ekftVar = (ekft) fcxyVar;
            int i = ekftVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ekftVar.b = i - Integer.MIN_VALUE;
            } else {
                ekftVar = new ekft(fcxyVar);
            }
        }
        Object obj = ekftVar.a;
        Object obj2 = fcyl.a;
        int i2 = ekftVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            int i3 = ekgb.d;
            ekfw ekfwVar2 = new ekfw();
            fdpm ekfuVar = new ekfu(ekfwVar2);
            ekftVar.c = ekfwVar2;
            ekftVar.b = 1;
            if (fdplVar.a(ekfuVar, ekftVar) == obj2) {
                return obj2;
            }
            ekfwVar = ekfwVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ekfwVar = ekftVar.c;
            fctl.b(obj);
        }
        ekgb ekgbVarG = ekfwVar.g();
        ekgbVarG.getClass();
        return ekgbVarG;
    }
}
