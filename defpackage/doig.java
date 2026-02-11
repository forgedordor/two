package defpackage;

import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class doig {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/media/MediaType");
    public final doif b;
    public final String c;
    public final dohy d;
    private final fctc e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public doig(doif doifVar, String str, dohy dohyVar) {
        str.getClass();
        this.b = doifVar;
        this.c = str;
        this.d = dohyVar;
        this.e = fctd.a(new fdae() { // from class: dohw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                StringBuilder sb = new StringBuilder();
                doig doigVar = this.a;
                sb.append(doigVar.b.b() + "/" + doigVar.c);
                dohy dohyVar2 = doigVar.d;
                if (dohyVar2 != null) {
                    Objects.toString(dohyVar2);
                    sb.append(";".concat(dohyVar2.toString()));
                }
                return sb.toString();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a() {
        return (String) this.e.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof doig)) {
            return false;
        }
        doig doigVar = (doig) obj;
        return fdbq.f(this.b, doigVar.b) && fdbq.f(this.c, doigVar.c) && fdbq.f(this.d, doigVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.b.hashCode() * 31) + this.c.hashCode();
        dohy dohyVar = this.d;
        return (iHashCode * 31) + (dohyVar == null ? 0 : dohyVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return a();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 doif), (r3v0 java.lang.String), (null dohy) A[MD:(doif, java.lang.String, dohy):void (m)] (LINE:3) call: doig.<init>(doif, java.lang.String, dohy):void type: THIS */
    public /* synthetic */ doig(doif doifVar, String str) {
        this(doifVar, str, null);
    }
}
