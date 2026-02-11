package defpackage;

import java.lang.ref.ReferenceQueue;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekac extends ekad {
    volatile long a;
    ekal b;
    ekal c;
    volatile long d;
    ekal e;
    ekal f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekac(ReferenceQueue referenceQueue, Object obj, int i, ekal ekalVar) {
        super(referenceQueue, obj, i, ekalVar);
        this.a = Long.MAX_VALUE;
        int i2 = ekak.x;
        ejzp ejzpVar = ejzp.a;
        this.b = ejzpVar;
        this.c = ejzpVar;
        this.d = Long.MAX_VALUE;
        this.e = ejzpVar;
        this.f = ejzpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekad, defpackage.ekal
    public final long b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekad, defpackage.ekal
    public final long c() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekad, defpackage.ekal
    public final ekal f() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekad, defpackage.ekal
    public final ekal g() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekad, defpackage.ekal
    public final ekal h() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekad, defpackage.ekal
    public final ekal i() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekad, defpackage.ekal
    public final void k(long j) {
        this.a = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekad, defpackage.ekal
    public final void l(ekal ekalVar) {
        this.b = ekalVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekad, defpackage.ekal
    public final void m(ekal ekalVar) {
        this.e = ekalVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekad, defpackage.ekal
    public final void n(ekal ekalVar) {
        this.c = ekalVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekad, defpackage.ekal
    public final void o(ekal ekalVar) {
        this.f = ekalVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekad, defpackage.ekal
    public final void q(long j) {
        this.d = j;
    }
}
