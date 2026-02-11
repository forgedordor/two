package defpackage;

import j$.time.Duration;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atib implements athk {
    private final atha a;
    private final Queue b;
    private final boolean c;
    private final AtomicBoolean d = new AtomicBoolean(false);
    private final AtomicBoolean e = new AtomicBoolean(false);
    private final feav f = new feaz();
    private final atjr g = atjr.l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atib(atha athaVar, Queue queue, boolean z) {
        this.a = athaVar;
        this.b = queue;
        this.c = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c(athk athkVar, int i, Duration duration) {
        if (this.c) {
            atha athaVar = this.a;
            athaVar.e.j.add(new atjq(athkVar.a(), i, duration));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d(int i) {
        if (this.c) {
            this.a.e.m = i;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final atjr a() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x0020 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063 A[Catch: all -> 0x002e, TRY_LEAVE, TryCatch #0 {all -> 0x002e, blocks: (B:13:0x002a, B:24:0x005d, B:26:0x0063, B:23:0x0057), top: B:34:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [feav] */
    /* JADX WARN: Type inference failed for: r4v4, types: [feav] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // defpackage.athk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        athy athyVar;
        feav feavVar;
        Iterator it;
        if (fcxyVar instanceof athy) {
            athyVar = (athy) fcxyVar;
            int i = athyVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                athyVar.d = i - Integer.MIN_VALUE;
            } else {
                athyVar = new athy(this, fcxyVar);
            }
        }
        Object obj = athyVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = athyVar.d;
        feaz feazVar = 1;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                this.e.set(true);
                feav feavVar2 = this.f;
                athyVar.e = (feaz) feavVar2;
                athyVar.d = 1;
                if (feavVar2.b(athyVar) != fcylVar) {
                    feavVar = feavVar2;
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ?? r2 = athyVar.a;
                feaz feazVar2 = athyVar.e;
                fctl.b(obj);
                it = r2;
                feazVar = feazVar2;
                while (it.hasNext()) {
                    athk athkVar = (athk) it.next();
                    athyVar.e = feazVar;
                    athyVar.a = it;
                    athyVar.d = 2;
                    if (athkVar.b(athyVar) == fcylVar) {
                        return fcylVar;
                    }
                }
                feazVar.d();
                return fctx.a;
            }
            feaz feazVar3 = athyVar.e;
            fctl.b(obj);
            feavVar = feazVar3;
            it = this.b.iterator();
            feazVar = feavVar;
            while (it.hasNext()) {
            }
            feazVar.d();
            return fctx.a;
        } catch (Throwable th) {
            feazVar.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.athk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        athz athzVar;
        Iterator it;
        if (fcxyVar instanceof athz) {
            athzVar = (athz) fcxyVar;
            int i = athzVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                athzVar.d = i - Integer.MIN_VALUE;
            } else {
                athzVar = new athz(this, fcxyVar);
            }
        }
        Object obj = athzVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = athzVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            this.d.set(true);
            it = this.b.iterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = athzVar.a;
            fctl.b(obj);
            it = obj2;
        }
        while (it.hasNext()) {
            athk athkVar = (athk) it.next();
            athzVar.a = it;
            athzVar.d = 1;
            if (athkVar.g(athzVar) == fcylVar) {
                return fcylVar;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00db, code lost:
    
        if (r11.b(r0) != r1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0109, code lost:
    
        if (r11.b(r0) != r1) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00e5 -> B:40:0x00e8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0109 -> B:65:0x010b). Please report as a decompilation issue!!! */
    @Override // defpackage.athk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(atha athaVar, atii atiiVar, fcxy fcxyVar) throws Throwable {
        atia atiaVar;
        fdci fdciVar;
        atha athaVar2;
        athk athkVar;
        ejxm ejxmVar;
        Object objH;
        Object obj;
        feav feavVar;
        Queue queue;
        if (fcxyVar instanceof atia) {
            atiaVar = (atia) fcxyVar;
            int i = atiaVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                atiaVar.d = i - Integer.MIN_VALUE;
            } else {
                atiaVar = new atia(this, fcxyVar);
            }
        }
        Object obj2 = atiaVar.b;
        Object obj3 = fcyl.a;
        int i2 = atiaVar.d;
        if (i2 == 0) {
            fctl.b(obj2);
            fdciVar = new fdci();
            fdciVar.a = atiiVar;
            if (this.c) {
                athaVar.e.g = atiiVar.b;
            }
            queue = this.b;
            if (queue.isEmpty()) {
            }
            d(1);
            return fdciVar.a;
        }
        if (i2 == 1) {
            ejxmVar = atiaVar.g;
            athkVar = (athk) atiaVar.a;
            fdci fdciVar2 = atiaVar.f;
            atha athaVar3 = atiaVar.e;
            fctl.b(obj2);
            objH = obj2;
            fdciVar = fdciVar2;
            athaVar2 = athaVar3;
            eood eoodVar = new eood((atim) objH, ejxmVar.d());
            Duration duration = eoodVar.b;
            obj = eoodVar.a;
            if (obj instanceof atii) {
            }
            return obj3;
        }
        if (i2 == 2) {
            feavVar = (feav) atiaVar.a;
            fdci fdciVar3 = atiaVar.f;
            athaVar2 = atiaVar.e;
            fctl.b(obj2);
            fdciVar = fdciVar3;
            try {
                athaVar = athaVar2;
                queue = this.b;
                if (queue.isEmpty()) {
                }
                d(1);
                return fdciVar.a;
            } finally {
            }
        }
        if (i2 != 3) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        feav feavVar2 = (feav) atiaVar.a;
        fdci fdciVar4 = atiaVar.f;
        athaVar2 = atiaVar.e;
        fctl.b(obj2);
        fdciVar = fdciVar4;
        try {
            athaVar = athaVar2;
            queue = this.b;
            if (!queue.isEmpty() || this.d.get() || this.e.get() || (athkVar = (athk) queue.peek()) == null) {
                d(1);
                return fdciVar.a;
            }
            ejxm ejxmVarB = ejxm.b();
            atii atiiVar2 = (atii) fdciVar.a;
            atiaVar.e = athaVar;
            atiaVar.f = fdciVar;
            atiaVar.a = athkVar;
            atiaVar.g = ejxmVarB;
            atiaVar.d = 1;
            objH = athkVar.h(athaVar, atiiVar2, atiaVar);
            if (objH != obj3) {
                athaVar2 = athaVar;
                ejxmVar = ejxmVarB;
                eood eoodVar2 = new eood((atim) objH, ejxmVar.d());
                Duration duration2 = eoodVar2.b;
                obj = eoodVar2.a;
                if (obj instanceof atii) {
                    c(athkVar, 1, duration2);
                    fdciVar.a = obj;
                    feavVar = this.f;
                    atiaVar.e = athaVar2;
                    atiaVar.f = fdciVar;
                    atiaVar.a = feavVar;
                    atiaVar.g = null;
                    atiaVar.d = 2;
                } else {
                    if (!athkVar.j()) {
                        if (this.e.get() || this.d.get()) {
                            c(athkVar, 3, duration2);
                            d(3);
                            return obj;
                        }
                        c(athkVar, 4, duration2);
                        d(4);
                        return obj;
                    }
                    c(athkVar, 6, duration2);
                    feavVar2 = this.f;
                    atiaVar.e = athaVar2;
                    atiaVar.f = fdciVar;
                    atiaVar.a = feavVar2;
                    atiaVar.g = null;
                    atiaVar.d = 3;
                }
            }
            return obj3;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final /* synthetic */ boolean j() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final boolean k() {
        return this.e.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final boolean l() {
        return this.d.get();
    }
}
