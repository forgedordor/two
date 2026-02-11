package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class aipq {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [fdat] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(aipo aipoVar, String str, fdat fdatVar, fcxy fcxyVar) throws Exception {
        aipp aippVar;
        ?? r7;
        ainv ainvVar;
        if (fcxyVar instanceof aipp) {
            aippVar = (aipp) fcxyVar;
            int i = aippVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aippVar.d = i - Integer.MIN_VALUE;
            } else {
                aippVar = new aipp(fcxyVar);
            }
        }
        Object obj = aippVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = aippVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            ainv ainvVarB = aipoVar.b(str);
            try {
                aippVar.a = aipoVar;
                aippVar.e = str;
                aippVar.b = ainvVarB;
                aippVar.d = 1;
                Object objA = fdatVar.a(ainvVarB, aippVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                r7 = aipoVar;
                ainvVar = ainvVarB;
                obj = objA;
            } catch (Exception e) {
                e = e;
                aipoVar.e(str);
                throw e;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r5 = aippVar.b;
            str = aippVar.e;
            r7 = aippVar.a;
            try {
                fctl.b(obj);
                ainvVar = r5;
                r7 = r7;
            } catch (Exception e2) {
                aipo aipoVar2 = r7;
                e = e2;
                aipoVar = aipoVar2;
                aipoVar.e(str);
                throw e;
            }
        }
        ainvVar.c();
        return obj;
    }
}
