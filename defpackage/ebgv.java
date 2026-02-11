package defpackage;

import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebgv extends ebhz {
    public final ebhy a;
    public final ewmk b;
    public final List c;
    public final Optional d;
    public final Optional e;
    public final long f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebgv(ebhy ebhyVar, ewmk ewmkVar, List list, Optional optional, Optional optional2, long j) {
        this.a = ebhyVar;
        if (ewmkVar == null) {
            throw new NullPointerException("Null result");
        }
        this.b = ewmkVar;
        if (list == null) {
            throw new NullPointerException("Null resolvedTargets");
        }
        this.c = list;
        this.d = optional;
        this.e = optional2;
        this.f = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebhz
    public final long a() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebhz
    public final ebhy b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebhz
    public final ewmk c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebhz
    public final Optional d() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebhz
    public final Optional e() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ebhz) {
            ebhz ebhzVar = (ebhz) obj;
            if (this.a.equals(ebhzVar.b()) && this.b.equals(ebhzVar.c()) && this.c.equals(ebhzVar.f()) && this.d.equals(ebhzVar.e()) && this.e.equals(ebhzVar.d()) && this.f == ebhzVar.a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebhz
    public final List f() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
        long j = this.f;
        return (iHashCode * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Optional optional = this.e;
        Optional optional2 = this.d;
        List list = this.c;
        ewmk ewmkVar = this.b;
        return "LoggableResponse{query=" + this.a.toString() + ", result=" + ewmkVar.toString() + ", resolvedTargets=" + list.toString() + ", failureType=" + optional2.toString() + ", clientExceptionType=" + optional.toString() + ", responseTimeMillis=" + this.f + "}";
    }
}
