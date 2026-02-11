package defpackage;

import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ergq extends erhh {
    public final int a;
    public final int b;
    public final ergp c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ergq(int i, int i2, ergp ergpVar) {
        this.a = i;
        this.b = i2;
        this.c = ergpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqst
    public final boolean a() {
        return this.c != ergp.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        ergp ergpVar = this.c;
        if (ergpVar == ergp.d) {
            return this.b;
        }
        if (ergpVar == ergp.a || ergpVar == ergp.b || ergpVar == ergp.c) {
            return this.b + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof ergq)) {
            return false;
        }
        ergq ergqVar = (ergq) obj;
        return ergqVar.a == this.a && ergqVar.b() == b() && ergqVar.c == this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Objects.hash(ergq.class, Integer.valueOf(this.a), Integer.valueOf(this.b), this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AES-CMAC Parameters (variant: " + String.valueOf(this.c) + ", " + this.b + "-byte tags, and " + this.a + "-byte key)";
    }
}
