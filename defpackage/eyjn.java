package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class eyjn extends eyjh {
    private final ekgb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eyjn(ekgb ekgbVar) {
        this.b = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.eyjh
    public final void b(Throwable th) {
        ekgb ekgbVarA = this.b.a();
        int size = ekgbVarA.size();
        for (int i = 0; i < size; i++) {
            eyjh eyjhVar = (eyjh) ekgbVarA.get(i);
            try {
                eyjhVar.b(th);
            } catch (RuntimeException e) {
                eyjt.c(e, eyjhVar, "failed", th);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.eyjh
    public final void c() {
        ekgb ekgbVarA = this.b.a();
        int size = ekgbVarA.size();
        for (int i = 0; i < size; i++) {
            eyjh eyjhVar = (eyjh) ekgbVarA.get(i);
            try {
                eyjhVar.c();
            } catch (RuntimeException e) {
                eyjt.e(e, eyjhVar, "methodFinished");
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.eyjh
    public final void d() {
        int i = 0;
        while (true) {
            ekgb ekgbVar = this.b;
            if (i >= ((ekoe) ekgbVar).c) {
                return;
            }
            eyjh eyjhVar = (eyjh) ekgbVar.get(i);
            try {
                eyjhVar.d();
            } catch (RuntimeException e) {
                eyjt.e(e, eyjhVar, "methodStarting");
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.eyjh
    public final void e() {
        int i = 0;
        while (true) {
            ekgb ekgbVar = this.b;
            if (i >= ((ekoe) ekgbVar).c) {
                return;
            }
            eyjh eyjhVar = (eyjh) ekgbVar.get(i);
            try {
                eyjhVar.e();
            } catch (RuntimeException e) {
                eyjt.e(e, eyjhVar, "ready");
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.eyjh
    public final void f() {
        int i = 0;
        while (true) {
            ekgb ekgbVar = this.b;
            if (i >= ((ekoe) ekgbVar).c) {
                return;
            }
            eyjh eyjhVar = (eyjh) ekgbVar.get(i);
            try {
                eyjhVar.f();
            } catch (RuntimeException e) {
                eyjt.e(e, eyjhVar, "requested");
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.eyjh
    public final void g(Object obj) {
        ekgb ekgbVarA = this.b.a();
        int size = ekgbVarA.size();
        for (int i = 0; i < size; i++) {
            eyjh eyjhVar = (eyjh) ekgbVarA.get(i);
            try {
                eyjhVar.g(obj);
            } catch (RuntimeException e) {
                eyjt.c(e, eyjhVar, "succeeded", obj);
            }
        }
    }
}
