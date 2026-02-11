package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cblt extends RuntimeException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cblt(String str, cblu cbluVar) {
        super("A " + cbluVar + " runner is already running for queue " + str);
        str.getClass();
        cbluVar.getClass();
    }
}
