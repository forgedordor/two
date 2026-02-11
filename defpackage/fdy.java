package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fdy {
    public fdx a;
    public fdx b;
    public int c;
    public Long d;
    public boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.e = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(kew kewVar) {
        fdx fdxVar;
        kew kewVar2;
        this.e = false;
        fdx fdxVar2 = this.a;
        if (fdbq.f(kewVar, fdxVar2 != null ? fdxVar2.b : null)) {
            return;
        }
        String strA = kewVar.a();
        fdx fdxVar3 = this.a;
        if (fdbq.f(strA, (fdxVar3 == null || (kewVar2 = fdxVar3.b) == null) ? null : kewVar2.a())) {
            fdx fdxVar4 = this.a;
            if (fdxVar4 != null) {
                fdxVar4.b = kewVar;
                return;
            }
            return;
        }
        this.a = new fdx(this.a, kewVar);
        this.b = null;
        int length = this.c + kewVar.a().length();
        this.c = length;
        if (length > 100000) {
            fdx fdxVar5 = this.a;
            if ((fdxVar5 != null ? fdxVar5.a : null) != null) {
                while (true) {
                    if (fdxVar5 == null) {
                        fdxVar = null;
                    } else {
                        fdx fdxVar6 = fdxVar5.a;
                        if (fdxVar6 != null) {
                            fdxVar = fdxVar6.a;
                        }
                    }
                    if (fdxVar == null) {
                        break;
                    } else {
                        fdxVar5 = fdxVar5.a;
                    }
                }
                if (fdxVar5 != null) {
                    fdxVar5.a = null;
                }
            }
        }
    }
}
