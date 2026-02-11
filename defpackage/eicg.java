package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eicg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fcyh a(fcyh fcyhVar) {
        fcyhVar.getClass();
        eiiu eiiuVar = eiiv.a;
        fcyh fcyhVarMinusKey = fcyhVar.minusKey(eiiuVar);
        eiiv eiivVar = (eiiv) fcyhVar.get(eiiuVar);
        return fcyhVarMinusKey.plus(eiiw.a(eiivVar != null ? eiivVar.b : new eifk(), true));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(fcyh fcyhVar) {
        return fcyhVar.get(eiiv.a) != null;
    }
}
