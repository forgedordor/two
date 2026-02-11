package defpackage;

import java.util.HashSet;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bg {
    final bh a;
    bg b;
    public be f;
    final int g;
    public int c = 0;
    int d = -1;
    public int h = 1;
    public int i = 1;
    public int e = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bg(bh bhVar, int i) {
        this.a = bhVar;
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String f(HashSet hashSet) {
        if (!hashSet.add(this)) {
            return "<-";
        }
        StringBuilder sb = new StringBuilder("null:");
        sb.append(bf.a(this.g));
        bg bgVar = this.b;
        sb.append(bgVar != null ? " connected to ".concat(bgVar.f(hashSet)) : "");
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        bg bgVar;
        if (this.a.K == 8) {
            return 0;
        }
        int i = this.d;
        return (i < 0 || (bgVar = this.b) == null || bgVar.a.K != 8) ? this.c : i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.b = null;
        this.c = 0;
        this.d = -1;
        this.h = 2;
        this.e = 0;
        this.i = 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        return this.b != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(bg bgVar, int i, int i2, int i3, int i4, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4 = true;
        if (bgVar == null) {
            this.b = null;
            this.c = 0;
            this.d = -1;
            this.h = 1;
            this.e = 2;
            return;
        }
        if (!z) {
            int i5 = bgVar.g;
            int i6 = this.g;
            if (i5 != i6) {
                int i7 = i6 - 1;
                if (i7 == 1) {
                    if (i5 != 2) {
                        z2 = true;
                    } else if (i5 == 4) {
                        z2 = true;
                        i5 = 4;
                    } else {
                        z2 = false;
                    }
                    if (bgVar.a instanceof bj) {
                        z4 = z2;
                    } else if (!z2 && i5 != 8) {
                        z4 = false;
                    }
                    if (!z4) {
                        return;
                    }
                } else {
                    if (i7 != 2) {
                        if (i7 != 3) {
                            if (i7 != 4) {
                                if (i7 != 6 || i5 == 6 || i5 == 8 || i5 == 9) {
                                    return;
                                }
                            }
                        }
                        if (i5 != 2) {
                        }
                        if (bgVar.a instanceof bj) {
                        }
                        if (!z4) {
                        }
                    }
                    if (i5 == 3) {
                        z3 = true;
                        if (!(bgVar.a instanceof bj)) {
                            z4 = z3;
                        } else if (!z3 && i5 != 9) {
                        }
                        if (!z4) {
                        }
                    } else if (i5 == 5) {
                        i5 = 5;
                        z3 = true;
                        if (!(bgVar.a instanceof bj)) {
                        }
                        if (!z4) {
                        }
                    } else {
                        z3 = false;
                        if (!(bgVar.a instanceof bj)) {
                        }
                        if (!z4) {
                        }
                    }
                }
            } else {
                if (i6 == 7) {
                    return;
                }
                if (i6 == 6 && (!bgVar.a.s() || !this.a.s())) {
                    return;
                }
            }
        }
        this.b = bgVar;
        if (i > 0) {
            this.c = i;
        } else {
            this.c = 0;
        }
        this.d = i2;
        this.h = i3;
        this.e = i4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        be beVar = this.f;
        if (beVar == null) {
            this.f = new be(1);
        } else {
            beVar.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder("null:");
        sb.append(bf.a(this.g));
        bg bgVar = this.b;
        sb.append(bgVar != null ? " connected to ".concat(bgVar.f(hashSet)) : "");
        return sb.toString();
    }
}
