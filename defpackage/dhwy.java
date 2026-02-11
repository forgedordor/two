package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhwy implements dhwe {
    public dhwe a;
    public boolean b;
    private final dhwf c;
    private final dhwu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhwy(dhwe dhweVar, dhwf dhwfVar, int i) {
        dhweVar.getClass();
        this.a = dhweVar;
        this.c = dhwfVar;
        this.d = i + (-1) != 0 ? new dhww() : new dhwv();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhwe
    public final dhwj a(final dhuu dhuuVar) {
        dhuuVar.getClass();
        return (dhwj) this.d.a(new fdae() { // from class: dhwr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                dhwy dhwyVar = this.a;
                if (dhwyVar.b) {
                    throw new IllegalStateException("Classifier already closed");
                }
                return dhwyVar.a.a(dhuuVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dhvz dhvzVar, fcxy fcxyVar) throws Throwable {
        dhwx dhwxVar;
        if (fcxyVar instanceof dhwx) {
            dhwxVar = (dhwx) fcxyVar;
            int i = dhwxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhwxVar.c = i - Integer.MIN_VALUE;
            } else {
                dhwxVar = new dhwx(this, fcxyVar);
            }
        }
        Object objB = dhwxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dhwxVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            dhwf dhwfVar = this.c;
            dhwxVar.c = 1;
            objB = dhwfVar.b(dhvzVar, dhwxVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        final dhwe dhweVar = (dhwe) objB;
        this.d.b(new fdae() { // from class: dhwq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws Exception {
                dhwy dhwyVar = this.a;
                dhwe dhweVar2 = dhweVar;
                try {
                    if (dhwyVar.b) {
                        throw new IllegalStateException("Classifier already closed");
                    }
                    dhwo.a(dhwyVar.a);
                    dhwyVar.a = dhweVar2;
                    return fctx.a;
                } finally {
                    if (dhwyVar.a != dhweVar2) {
                        dhwo.a(dhweVar2);
                    }
                }
            }
        });
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.AutoCloseable
    public final void close() {
        this.d.b(new fdae() { // from class: dhwp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws Exception {
                dhwy dhwyVar = this.a;
                dhwo.a(dhwyVar.a);
                dhwyVar.b = true;
                return fctx.a;
            }
        });
    }
}
