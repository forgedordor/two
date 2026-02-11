package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dffi extends dfgr {
    private final int a;
    private final Optional b;
    private final ekgp c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dffi(int i, Optional optional, ekgp ekgpVar) {
        this.a = i;
        this.b = optional;
        if (ekgpVar == null) {
            throw new NullPointerException("Null responseHeaders");
        }
        this.c = ekgpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfgr
    public final int a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfgr
    public final ekgp b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfgr
    public final Optional c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dfgr) {
            dfgr dfgrVar = (dfgr) obj;
            if (this.a == dfgrVar.a() && this.b.equals(dfgrVar.c()) && this.c.equals(dfgrVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ekgp ekgpVar = this.c;
        return "HttpDownloadResponse{responseCode=" + this.a + ", inputStream=" + this.b.toString() + ", responseHeaders=" + ekgpVar.toString() + "}";
    }
}
