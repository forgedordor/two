package defpackage;

import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class drkf extends qya {
    public final String a;
    public final long b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drkf(String str, long j) {
        this.a = str;
        this.b = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof drkf)) {
            return false;
        }
        drkf drkfVar = (drkf) obj;
        return this.b == drkfVar.b && Objects.equals(this.a, drkfVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        long j = this.b;
        return (((int) (j ^ (j >>> 32))) * 31) + Objects.hashCode(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ejwf ejwfVarB = ejwg.b(this);
        ejwfVarB.b("OS", this.a);
        ejwfVarB.b("versionCode", this.b + (true != drxm.a ? "" : " (.apk's timestamp is used as versionCode for DEV flavor)"));
        return ejwfVarB.toString();
    }
}
