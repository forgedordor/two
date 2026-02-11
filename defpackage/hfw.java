package defpackage;

import androidx.compose.material3.internal.DraggableAnchorsElement;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hfw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ics a(ics icsVar, hgn hgnVar, dwm dwmVar, fdat fdatVar) {
        return icsVar.a(new DraggableAnchorsElement(hgnVar, fdatVar, dwmVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object b(hgn hgnVar, Object obj, float f, fcxy fcxyVar) {
        Object objF = hgnVar.f(obj, dod.a, new hfq(hgnVar, f, null), fcxyVar);
        return objF == fcyl.a ? objF : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(fdae fdaeVar, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        hfr hfrVar;
        if (fcxyVar instanceof hfr) {
            hfrVar = (hfr) fcxyVar;
            int i = hfrVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                hfrVar.b = i - Integer.MIN_VALUE;
            } else {
                hfrVar = new hfr(fcxyVar);
            }
        }
        Object obj = hfrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = hfrVar.b;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                hfv hfvVar = new hfv(fdaeVar, fdatVar, null);
                hfrVar.b = 1;
                if (fdjy.a(hfvVar, hfrVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
        } catch (hfk unused) {
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final hjj d(fdap fdapVar) {
        hif hifVar = new hif();
        fdapVar.invoke(hifVar);
        return new hjj(hifVar.a);
    }
}
