package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzde extends cpyr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzde(String str, String str2, int i) {
        super(i, cpyz.SKIP, str + " row " + str2 + " intentionally skipped during CMS backup");
        str2.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        bzde bzdeVar = obj instanceof bzde ? (bzde) obj : null;
        if (bzdeVar == null) {
            return false;
        }
        return fdbq.f(getMessage(), bzdeVar.getMessage());
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0003: CONSTRUCTOR ("Participant"), (r3v0 java.lang.String), (7 int) A[MD:(java.lang.String, java.lang.String, int):void (m)] (LINE:4) call: bzde.<init>(java.lang.String, java.lang.String, int):void type: THIS */
    public /* synthetic */ bzde(String str) {
        this("Participant", str, 7);
    }
}
