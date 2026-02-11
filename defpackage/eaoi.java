package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes4.dex */
abstract class eaoi extends easg {
    public final easf a;
    public final easl b;
    public final Instant c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eaoi(easf easfVar, easl easlVar, Instant instant) {
        if (easfVar == null) {
            throw new NullPointerException("Null type");
        }
        this.a = easfVar;
        if (easlVar == null) {
            throw new NullPointerException("Null price");
        }
        this.b = easlVar;
        if (instant == null) {
            throw new NullPointerException("Null updateTime");
        }
        this.c = instant;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.easg
    public final easf a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.easg
    public final easl b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.easg
    public final Instant c() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof easg) {
            easg easgVar = (easg) obj;
            if (this.a.equals(easgVar.a()) && this.b.equals(easgVar.b()) && this.c.equals(easgVar.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Instant instant = this.c;
        easl easlVar = this.b;
        return "FuelPrice{type=" + this.a.toString() + ", price=" + easlVar.toString() + ", updateTime=" + instant.toString() + "}";
    }
}
