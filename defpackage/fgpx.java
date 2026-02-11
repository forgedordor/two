package defpackage;

import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fgpx implements Comparable {
    fgms a;
    int b;
    String c;
    Locale d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: compareTo(Ljava/lang/Object;)I */
    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(fgpx fgpxVar) {
        fgms fgmsVar = fgpxVar.a;
        int iA = fgpz.a(this.a.s(), fgmsVar.s());
        return iA != 0 ? iA : fgpz.a(this.a.q(), fgmsVar.q());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final long b(long j, boolean z) {
        String str = this.c;
        long j2 = str == null ? this.a.j(j, this.b) : this.a.i(j, str, this.d);
        return z ? this.a.g(j2) : j2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void c(fgms fgmsVar, int i) {
        this.a = fgmsVar;
        this.b = i;
        this.c = null;
        this.d = null;
    }
}
