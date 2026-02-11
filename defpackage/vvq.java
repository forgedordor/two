package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vvq {
    public final vvl a;
    public final athh b;
    public final Uri c;
    public final ejxm d;
    public final fdkf e;
    private final boolean f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vvq(vvl vvlVar, athh athhVar, Uri uri, ejxm ejxmVar, fdkf fdkfVar) {
        this.a = vvlVar;
        this.b = athhVar;
        this.c = uri;
        this.d = ejxmVar;
        this.e = fdkfVar;
        this.f = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ vvq a(vvq vvqVar, athh athhVar, Uri uri, ejxm ejxmVar, fdkf fdkfVar, int i) {
        vvl vvlVar = (i & 1) != 0 ? vvqVar.a : null;
        if ((i & 2) != 0) {
            athhVar = vvqVar.b;
        }
        if ((i & 4) != 0) {
            uri = vvqVar.c;
        }
        if ((i & 8) != 0) {
            ejxmVar = vvqVar.d;
        }
        if ((i & 16) != 0) {
            fdkfVar = vvqVar.e;
        }
        fdkf fdkfVar2 = fdkfVar;
        vvlVar.getClass();
        ejxm ejxmVar2 = ejxmVar;
        return new vvq(vvlVar, athhVar, uri, ejxmVar2, fdkfVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vvq)) {
            return false;
        }
        vvq vvqVar = (vvq) obj;
        if (!fdbq.f(this.a, vvqVar.a) || !fdbq.f(this.b, vvqVar.b) || !fdbq.f(this.c, vvqVar.c) || !fdbq.f(this.d, vvqVar.d) || !fdbq.f(this.e, vvqVar.e)) {
            return false;
        }
        boolean z = vvqVar.f;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        athh athhVar = this.b;
        int iHashCode2 = (iHashCode + (athhVar == null ? 0 : athhVar.hashCode())) * 31;
        Uri uri = this.c;
        int iHashCode3 = (iHashCode2 + (uri == null ? 0 : uri.hashCode())) * 31;
        ejxm ejxmVar = this.d;
        int iHashCode4 = (iHashCode3 + (ejxmVar == null ? 0 : ejxmVar.hashCode())) * 31;
        fdkf fdkfVar = this.e;
        return ((iHashCode4 + (fdkfVar != null ? fdkfVar.hashCode() : 0)) * 31) + 1237;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Uri uri = this.c;
        String strD = uri != null ? cqcy.d(uri) : null;
        athh athhVar = this.b;
        return "Metadata(instanceId=" + this.a + ", processingId=" + athhVar + ", copy=" + strD + ", draftLatencyStopwatch=" + this.d + ", deferredSpatulaVerdict=" + this.e + ", userWarnedAboutSensitiveContent=false)";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0019: CONSTRUCTOR 
      (r9v0 vvl)
      (wrap:athh:?: CAST (athh) (null athh))
      (wrap:android.net.Uri:?: TERNARY null = ((wrap:int:0x0000: ARITH (r13v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null android.net.Uri) : (r10v0 android.net.Uri))
      (wrap:ejxm:?: TERNARY null = ((wrap:int:0x0008: ARITH (r13v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null ejxm) : (r11v0 ejxm))
      (wrap:fdkf:?: TERNARY null = ((wrap:int:0x000f: ARITH (r13v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null fdkf) : (r12v0 fdkf))
     A[MD:(vvl, athh, android.net.Uri, ejxm, fdkf):void (m)] (LINE:2) call: vvq.<init>(vvl, athh, android.net.Uri, ejxm, fdkf):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ vvq(vvl vvlVar, Uri uri, ejxm ejxmVar, fdkf fdkfVar, int i) {
        this(vvlVar, (athh) null, (i & 4) != 0 ? null : uri, (i & 8) != 0 ? null : ejxmVar, (i & 16) != 0 ? null : fdkfVar);
    }
}
