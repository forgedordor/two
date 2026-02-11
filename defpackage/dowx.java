package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dowx {
    public static final List b = fcva.g(dowu.a, dowp.a);
    public static final ekrg c = ekrg.c("com/google/android/libraries/compose/proxy/ui/search/SearchSuggestionsSource");
    private final fdap a = new fdap() { // from class: dowj
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            List list = dowx.b;
            ((String) obj).getClass();
            return true;
        }
    };

    public abstract fdap a();

    public abstract fdap b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected fdap c() {
        return this.a;
    }

    public abstract fdap d();

    public abstract fdav e();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(dovr dovrVar, dpyb dpybVar, String str, int i, fcxy fcxyVar) throws Throwable {
        dowv dowvVar;
        if (fcxyVar instanceof dowv) {
            dowvVar = (dowv) fcxyVar;
            int i2 = dowvVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dowvVar.c = i2 - Integer.MIN_VALUE;
            } else {
                dowvVar = new dowv(this, fcxyVar);
            }
        }
        Object objA = dowvVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = dowvVar.c;
        if (i3 == 0) {
            fctl.b(objA);
            Object objInvoke = b().invoke(dpybVar);
            if (objInvoke != null) {
                if (true != ((Boolean) c().invoke(str)).booleanValue()) {
                    objInvoke = null;
                }
                Object obj = objInvoke;
                if (obj != null) {
                    fcyh fcyhVarHE = ((fdjx) a().invoke(dovrVar)).hE();
                    doww dowwVar = new doww(this, obj, str, i, null);
                    dowvVar.c = 1;
                    objA = fdin.a(fcyhVarHE, dowwVar, dowvVar);
                    if (objA == fcylVar) {
                        return fcylVar;
                    }
                }
            }
            return fcvo.a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objA);
        List list = (List) objA;
        if (list != null) {
            return list;
        }
        return fcvo.a;
    }
}
