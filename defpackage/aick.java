package defpackage;

import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aick {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/restore/service/StalledExecutionDetectorStarter");
    private final ahzu b;
    private final feav c = new feaz();
    private UUID d;
    private fdlr e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aick(ahzv ahzvVar) {
        this.b = ahzvVar.a(a, null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v4, types: [fdlr, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(UUID uuid, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        aici aiciVar;
        feav feavVar;
        if (fcxyVar instanceof aici) {
            aiciVar = (aici) fcxyVar;
            int i = aiciVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aiciVar.c = i - Integer.MIN_VALUE;
            } else {
                aiciVar = new aici(this, fcxyVar);
            }
        }
        Object obj = aiciVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aiciVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            feavVar = this.c;
            aiciVar.d = uuid;
            aiciVar.e = (aibn) fdapVar;
            aiciVar.f = (feaz) feavVar;
            aiciVar.c = 1;
            if (feavVar.b(aiciVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feaz feazVar = aiciVar.f;
            fdapVar = aiciVar.e;
            UUID uuid2 = aiciVar.d;
            fctl.b(obj);
            feavVar = feazVar;
            uuid = uuid2;
        }
        try {
            if (!fdbq.f(this.d, uuid)) {
                fdlr fdlrVar = this.e;
                if (fdlrVar != null) {
                    fdlrVar.t(null);
                }
                this.d = uuid;
                this.e = fdapVar.invoke(uuid);
            }
            feavVar.d();
            return fctx.a;
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(UUID uuid, fcxy fcxyVar) throws Throwable {
        aicj aicjVar;
        feav feavVar;
        boolean z;
        if (fcxyVar instanceof aicj) {
            aicjVar = (aicj) fcxyVar;
            int i = aicjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aicjVar.c = i - Integer.MIN_VALUE;
            } else {
                aicjVar = new aicj(this, fcxyVar);
            }
        }
        Object obj = aicjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aicjVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            feavVar = this.c;
            aicjVar.d = uuid;
            aicjVar.e = (feaz) feavVar;
            aicjVar.c = 1;
            if (feavVar.b(aicjVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feaz feazVar = aicjVar.e;
            UUID uuid2 = aicjVar.d;
            fctl.b(obj);
            feavVar = feazVar;
            uuid = uuid2;
        }
        try {
            if (fdbq.f(uuid, this.d)) {
                fdlr fdlrVar = this.e;
                if (fdlrVar == null || !fdlrVar.v()) {
                    this.b.d("DetectorJob for sessionId [%s] is not active", uuid);
                    z = false;
                } else {
                    this.b.d("Cancelling detector job for sessionId [%s]", uuid);
                    fdlr fdlrVar2 = this.e;
                    if (fdlrVar2 != null) {
                        fdlrVar2.t(null);
                    }
                    z = true;
                }
            } else {
                this.b.m("SessionId mismatch: [%s] != [%s]", uuid, this.d);
                z = false;
            }
            return z;
        } finally {
            feavVar.d();
        }
    }
}
