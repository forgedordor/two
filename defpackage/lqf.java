package defpackage;

import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lqf {
    public int a = 1;
    public lqm b;
    public lqm c;
    public int d;
    public int e;
    private final lqm f;
    private final boolean g;
    private final int[] h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lqf(lqm lqmVar, boolean z, int[] iArr) {
        this.f = lqmVar;
        this.b = lqmVar;
        this.g = z;
        this.h = iArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean c(int i) {
        return i == 65039;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final lqq a() {
        return this.b.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final lqq b() {
        return this.c.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        int[] iArr;
        lqv lqvVarF = this.b.a.f();
        int iB = lqvVarF.b(6);
        if ((iB == 0 || lqvVarF.b.get(iB + lqvVarF.a) == 0) && !c(this.d)) {
            return this.g && ((iArr = this.h) == null || Arrays.binarySearch(iArr, this.b.a.a(0)) < 0);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        this.a = 1;
        this.b = this.f;
        this.e = 0;
    }
}
