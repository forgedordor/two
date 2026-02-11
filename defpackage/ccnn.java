package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccnn extends IllegalStateException {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x001b: CONSTRUCTOR 
      (wrap:java.lang.String:STR_CONCAT ("Epoch record "), (r4v0 long), (" for group "), (r3v0 java.lang.String), (" was not found. Error: null") A[MD:():java.lang.String (c), SYNTHETIC, WRAPPED] (LINE:24))
     A[MD:(java.lang.String):void (c)] (LINE:28) call: java.lang.IllegalStateException.<init>(java.lang.String):void type: SUPER */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ ccnn(String str, long j) {
        super("Epoch record " + j + " for group " + str + " was not found. Error: null");
    }
}
