package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ixv implements ixm {
    private final ixu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ixv(ixu ixuVar) {
        this.a = ixuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixm
    public final int a(ivu ivuVar, List list, int i) {
        return this.a.a(ivuVar, jdx.a(ivuVar), i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixm
    public final int b(ivu ivuVar, List list, int i) {
        return this.a.b(ivuVar, jdx.a(ivuVar), i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixm
    public final int c(ivu ivuVar, List list, int i) {
        return this.a.c(ivuVar, jdx.a(ivuVar), i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixm
    public final int d(ivu ivuVar, List list, int i) {
        return this.a.d(ivuVar, jdx.a(ivuVar), i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixm
    public final ixn e(ixp ixpVar, List list, long j) {
        return this.a.e(ixpVar, jdx.a(ixpVar), j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ixv) && fdbq.f(this.a, ((ixv) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.a + ')';
    }
}
