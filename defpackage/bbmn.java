package defpackage;

import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bbmn extends dqpi implements cqto {
    private final cqtq a;
    private final cohg b;
    private final dqwl c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bbmn(cqtp cqtpVar, dqwl dqwlVar, Consumer consumer, String str) {
        super(consumer);
        this.c = dqwlVar;
        this.a = cqtpVar.a(this);
        this.b = new cohf(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cquc f(cqtk cqtkVar, String str, String str2, String str3) {
        return this.a.a(cqtkVar, str, str2, str3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fJ() {
        this.c.M(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fK() {
        this.c.Q(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpi
    public final void ga(dqwl dqwlVar) {
        eieu eieuVarA = this.b.a();
        try {
            this.a.b(null, eieuVarA);
            eieuVarA.close();
        } catch (Throwable th) {
            try {
                eieuVarA.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
