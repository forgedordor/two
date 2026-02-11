package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dwog extends dwiy {
    private volatile transient boolean d;
    private volatile transient boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwog(String str, ejwi ejwiVar, ejwi ejwiVar2, ejwi ejwiVar3, ejwi ejwiVar4) {
        super(str, ejwiVar, ejwiVar2, ejwiVar3, ejwiVar4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if (((defpackage.dwru) r0.c()).equals(defpackage.dwru.UNKNOWN) != false) goto L11;
     */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, java.util.List] */
    @Override // defpackage.dwrl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f() {
        if (!this.e) {
            synchronized (this) {
                if (!this.e) {
                    ejwi ejwiVar = this.a;
                    if (ejwiVar.g()) {
                    }
                    ejwi ejwiVar2 = this.b;
                    boolean z = false;
                    if (ejwiVar2.g()) {
                        ?? C = ejwiVar2.c();
                        int i = ((ekoe) C).c;
                        int i2 = 0;
                        while (i2 < i) {
                            boolean zEquals = ((dwrq) C.get(i2)).a().equals(dwrs.UNKNOWN);
                            i2++;
                            if (zEquals) {
                                break;
                            }
                        }
                    }
                    ejwi ejwiVar3 = this.c;
                    if (ejwiVar3.g()) {
                        ?? C2 = ejwiVar3.c();
                        int i3 = ((ekoe) C2).c;
                        int i4 = 0;
                        while (i4 < i3) {
                            boolean zD = ((dwrn) C2.get(i4)).d();
                            i4++;
                            if (zD) {
                                z = true;
                            }
                        }
                    }
                    this.d = z;
                    this.e = true;
                }
            }
        }
        return this.d;
    }
}
